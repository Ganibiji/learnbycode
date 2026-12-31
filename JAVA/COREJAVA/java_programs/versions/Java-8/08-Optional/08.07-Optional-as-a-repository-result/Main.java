import java.util.*;

public class Main {
    record Product(long id, String name, double price) {}

    // The repository returns Optional when a row may be missing
    static class ProductRepository {
        private final Map<Long, Product> rows = new HashMap<>();
        void save(Product p) { rows.put(p.id(), p); }
        Optional<Product> findById(long id) { return Optional.ofNullable(rows.get(id)); }
        List<Product> findAll() { return List.copyOf(rows.values()); }   // empty list, never Optional<List>
    }

    static class ProductService {
        private final ProductRepository repo;
        ProductService(ProductRepository repo) { this.repo = repo; }

        // The service decides that a missing product is an error
        double priceOf(long id) {
            return repo.findById(id)
                    .map(Product::price)
                    .orElseThrow(() -> new IllegalArgumentException("no product " + id));
        }
    }

    public static void main(String[] args) {
        ProductRepository repo = new ProductRepository();
        repo.save(new Product(1, "Keyboard", 1499));
        ProductService service = new ProductService(repo);

        System.out.println(service.priceOf(1));
        try {
            service.priceOf(2);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
