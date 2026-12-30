import java.util.*;

public class Main {
    static class Item {
        String name;
        Item(String name) { this.name = name; }
        Item(Item other) { this(other.name); }               // copy constructor
    }

    public static void main(String[] args) {
        List<Item> original = new ArrayList<>(List.of(new Item("pen")));

        // Three kinds of copy
        List<Item> reference = original;                     // no copy
        List<Item> shallow = new ArrayList<>(original);      // new list, same items
        List<Item> deep = original.stream().map(Item::new).toList();   // new items

        original.get(0).name = "ink";
        original.add(new Item("bag"));

        System.out.println("reference " + reference.size() + " " + reference.get(0).name);
        System.out.println("shallow   " + shallow.size() + " " + shallow.get(0).name);
        System.out.println("deep      " + deep.size() + " " + deep.get(0).name);
    }
}
