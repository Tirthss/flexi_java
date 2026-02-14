class demo{
    demo(){
        this("default constructor");
    }
    demo(String message){
        System.out.println(message);
    }
}

public class callingconstructor {
    public static void main(String[] args){
        new demo();
        new demo("new obj");
    }

}
