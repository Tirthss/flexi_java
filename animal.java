class mammal{
    void showg(){
        System.out.println("grandfather class ");
    }
}
class dog extends mammal{
    void showf(){
        System.out.println("father class ");
    }
}
class dhruvrathee extends Dog {
    void shows(){
        System.out.println("son class");
    }
}
public class animal {
    public static void main(String[] args){
      //  dhruvrathee s = new dhruvrathee();
       // s.showg();
       // s.showf();
       // s.shows();
    }
}
