import java.util.*;

public class Main {
    // Turns simple Java values into JSON text
    static String toJson(Object value) {
        if (value == null) return "null";
        if (value instanceof String s) return "\"" + s + "\"";
        if (value instanceof Number || value instanceof Boolean) return value.toString();
        if (value instanceof List<?> list) {
            return "[" + String.join(",", list.stream().map(Main::toJson).toList()) + "]";
        }
        if (value instanceof Map<?, ?> map) {
            List<String> fields = new ArrayList<>();
            map.forEach((k, v) -> fields.add(toJson(String.valueOf(k)) + ":" + toJson(v)));
            return "{" + String.join(",", fields) + "}";
        }
        throw new IllegalArgumentException("unsupported " + value.getClass());
    }

    public static void main(String[] args) {
        Map<String, Object> order = new LinkedHashMap<>();
        order.put("id", 7);
        order.put("tags", Arrays.asList("new", null));
        order.put("paid", true);
        System.out.println(toJson(order));
    }
}
