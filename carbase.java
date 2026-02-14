class Car {
    void start() {
        System.out.println("Car is starting");
    }

    void speed() {
        System.out.println("Car has normal speed");
    }
}

class BMW extends Car {
    @Override
    void start() {
        System.out.println("BMW starts with push button");
    }

    @Override
    void speed() {
        System.out.println("BMW has high speed");
    }
}

class Audi extends Car {
    @Override
    void start() {
        System.out.println("Audi starts with smart key");
    }

    @Override
    void speed() {
        System.out.println("Audi has medium-high speed");
    }
}

class Tesla extends Car {
    @Override
    void start() {
        System.out.println("Tesla starts silently");
    }

    @Override
    void speed() {
        System.out.println("Tesla has instant acceleration");
    }
}

public class carbase {
    public static void main(String[] args) {

        Car c1 = new BMW();
        Car c2 = new Audi();
        Car c3 = new Tesla();

        c1.start();
        c1.speed();

        c2.start();
        c2.speed();

        c3.start();
        c3.speed();
    }
}
