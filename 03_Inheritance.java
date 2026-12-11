// Experiment 3: Single-level and multilevel inheritance
class Animal {
    void eat() {
        System.out.println("Animal eats");
    }
}

// Single-level inheritance: Dog inherits Animal
class Dog extends Animal {
    void bark() {
        System.out.println("Dog barks");
    }
}

// Multilevel inheritance: Puppy inherits Dog, which inherits Animal
class Puppy extends Dog {
    void weep() {
        System.out.println("Puppy weeps");
    }
}

class Inheritance {
    public static void main(String[] args) {
        System.out.println("Single-level inheritance:");
        Dog d = new Dog();
        d.eat();
        d.bark();

        System.out.println("\nMultilevel inheritance:");
        Puppy p = new Puppy();
        p.eat();
        p.bark();
        p.weep();
    }
}
