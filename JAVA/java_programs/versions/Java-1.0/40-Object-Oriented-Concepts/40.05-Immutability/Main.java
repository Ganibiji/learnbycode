import java.util.*;

public class Main {
    static final class Schedule {                           // final: no mutable subclass
        private final String owner;
        private final List<String> slots;

        Schedule(String owner, List<String> slots) {
            this.owner = owner;
            this.slots = List.copyOf(slots);                // defensive copy
        }
        String owner() { return owner; }
        List<String> slots() { return slots; }              // already unmodifiable
        // Never change this object, return a new one
        Schedule add(String slot) {                         // change = new object
            List<String> next = new ArrayList<>(slots);
            next.add(slot);
            return new Schedule(owner, next);
        }
    }

    public static void main(String[] args) {
        List<String> input = new ArrayList<>(List.of("9am"));
        Schedule first = new Schedule("Asha", input);
        input.add("hacked");
        Schedule second = first.add("2pm");
        System.out.println(first.slots());
        System.out.println(second.slots());
    }
}
