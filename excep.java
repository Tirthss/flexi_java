class excep{
    static void fun(){
try {
    throw new NullPointerException("demo");
} catch (NullPointerException e) {
System.out.print("caught indise fun");
throw  e;
    }
}
public static void main(String[] args) {
    try {
        fun();
    } catch (NullPointerException e) {
System.err.println("caught inside main");
    }
}
}
