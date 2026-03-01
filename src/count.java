class counter{
    static int cnt = 0;

    counter(){
        cnt++;
        System.out.println("obj created current obj " + cnt);
    }
}
public class count {
    public static void main(String[] args){
        counter obj1 = new counter();
        counter obj2 = new counter();
        counter obj3 = new counter();

        System.out.println("final count " + counter.cnt);
    }
}
