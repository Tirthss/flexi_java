interface Car{
    void sound();
}

interface Bike{
    void color();
}
class BMW implements Car, Bike{
    public void sound(){
        System.out.println("engine is powerful");
    }
    public void color(){
        System.out.println("color is black");
    }
}

public class interfce_example {
    public static void main(String[] args){
        Car c = new BMW();
        Bike b = new BMW();
        c.sound();
        b.color();
    }
}
