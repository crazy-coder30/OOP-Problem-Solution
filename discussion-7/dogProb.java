class Dog {
    private String name;
    private int age;
    private String breed;

    Dog(String name, int age, String breed) {
        this.name = name;
        this.age = age;
        this.breed = breed;

    }

    void bark() {
        System.out.println(name + " says: Woof!");
    }
    void spin() {
        System.out.println(name + " spins around.");
    }
    void run()  {
        System.out.println(name + " is running.");
    }

    void display(){
        System.out.println("Name: " + name);
        System.out.println("Breed: " + breed);
        System.out.println("Age: " + age);
    }
}

public class dogProb {
    public static void main(String[] args) {

        Dog dog = new Dog("Bruno", 3, "Labrador");

        dog.display();
        System.out.println();
        dog.bark();
        dog.spin();
        dog.run();
    }
}