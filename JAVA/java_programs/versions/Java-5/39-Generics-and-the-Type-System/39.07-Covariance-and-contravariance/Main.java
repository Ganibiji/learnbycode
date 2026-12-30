import java.util.*;
import java.util.function.*;

public class Main {
    static class Animal { String sound() { return "..."; } }
    static class Dog extends Animal { @Override String sound() { return "woof"; } }

    static class Shelter { Animal adopt() { return new Animal(); } }
    static class DogShelter extends Shelter { @Override Dog adopt() { return new Dog(); } }   // covariant return

    public static void main(String[] args) {
        // Arrays are covariant and checked at run time
        Animal[] animals = new Dog[1];
        try {
            // Fails at run time: the array is really a Dog[]
            animals[0] = new Animal();
        } catch (ArrayStoreException e) {
            System.out.println("ArrayStoreException");
        }

        // Generics are invariant; wildcards add variance
        List<Dog> dogs = List.of(new Dog());
        // List<Animal> bad = dogs;                          // compile error
        List<? extends Animal> readable = dogs;              // covariant
        System.out.println(readable.get(0).sound());

        Consumer<Animal> vet = a -> System.out.println("checking " + a.sound());
        Consumer<? super Dog> forDogs = vet;                 // contravariant
        forDogs.accept(new Dog());

        System.out.println(new DogShelter().adopt().sound());
    }
}
