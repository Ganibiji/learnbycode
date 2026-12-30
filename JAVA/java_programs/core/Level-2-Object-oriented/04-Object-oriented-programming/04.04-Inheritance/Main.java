public class Main {
    public static void main(String[] args) {
        // A Manager is also an Employee
        Manager m = new Manager("Meena", 4);
        System.out.println(m.describe());
    }
}

class Employee {
    protected final String name;
    Employee(String name) { this.name = name; }
    String describe() { return name + " works here"; }
}

class Manager extends Employee {
    private final int teamSize;
    Manager(String name, int teamSize) {
        super(name);
        this.teamSize = teamSize;
    }
    @Override
    String describe() { return super.describe() + " and leads " + teamSize; }
}
