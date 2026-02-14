class Animal {


    Animal() {
        System.out.println("Animal constructor called");
    }


    void display() {
        System.out.println("this is parent class");
    }
}

class Cat extends Animal {


    Cat() {
        System.out.println("Cat constructor called");
    }

    void show() {
        System.out.println("this is child class");
    }
}

public class Dog {
    public static void main(String[] args) {

        Cat c = new Cat();
        c.display();
        c.show();
    }
}
