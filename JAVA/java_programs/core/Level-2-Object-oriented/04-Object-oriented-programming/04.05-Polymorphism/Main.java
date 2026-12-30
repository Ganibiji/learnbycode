public class Main {
    public static void main(String[] args) {
        Animal[] pets = {new Dog(), new Cat()};
        // The same call gives a different result for each object
        for (Animal pet : pets) {
            System.out.println(pet.sound());
            if (pet instanceof Dog dog) System.out.println(dog.fetch());
        }
    }
}

class Animal { String sound() { return "..."; } }
class Dog extends Animal {
    @Override String sound() { return "Woof"; }
    String fetch() { return "fetching"; }
}
class Cat extends Animal { @Override String sound() { return "Meow"; } }
