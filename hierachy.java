class ANIMAL{
    void showa(){

    }
}
class DOG extends ANIMAL{
    void showd(){

    }
}
class cat extends DOG{
    void showc(){

    }
}
public class hierachy {
    public static void main(String[] args){
        DOG D = new DOG();
        D.showd();
        D.showa();

        cat c = new cat();
        c.showc();
        c.showa();
    }
}
