abstract class Car1{
     abstract void sound();
}

abstract class Bike2{
     abstract void color();
}
class BMWX5 extends Car1{
    public void sound(){
        System.out.println("engine is powerful");
    }
    public void color(){
        System.out.println("color is black");
    }
}

public class abstract_example {
    public static void main(String[] args){
        Car1 c = new BMWX5();

        c.sound();
    }
}
