package module1;

public class InheritanceDemo {
    public static void main(String[] args) {

        // Single inheritance: Dog gets eat() and sleep() from Animal
        Dog d = new Dog();
        d.name = "Bruno";
        d.eat();          // from Animal
        d.sleep();        // from Animal
        d.bark();         // its own

        System.out.println("---");

        // Multilevel: Puppy gets things from BOTH Dog and Animal
        Puppy p = new Puppy();
        p.name = "Tommy";
        p.eat();          // from Animal (grandparent)
        p.bark();         // from Dog (parent)
        p.play();         // its own
    }
}