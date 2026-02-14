class car {
    void price() {
        System.out.println("car is expensive");
    }
}
class bmw extends car{
    void power(){
        System.out.println("bmw is powerful");
    }
}
public class inheritance {
    public static void main(String[] args){
        bmw b = new bmw();
        b.power();
        b.price();
    }
}
