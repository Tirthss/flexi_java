class grandfath{
    void showg(){
        System.out.println("grandfather class ");
    }
}
class father extends grandfath{
    void showf(){
        System.out.println("father class ");
    }
}
class son extends father{
    void shows(){
        System.out.println("son class");
    }
}
public class grandfather {
    public static void main(String[] args){
        son s = new son();
        s.showg();
        s.showf();
        s.shows();
    }
}
