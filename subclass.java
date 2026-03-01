
class SuperClass{
void method(){
    System.out.println("superclass method");
}
}
class subclass extends SuperClass{
    @Override 
    void method() throws ArithmeticException{
        System.err.println("subclass method");
        throw new ArithmeticException("excetion in subclass");
 
    }
    public static void main(String[] args) {
        SuperClass s = new subclass();
        try {
            s.method();
        } catch (Exception e) {
 System.out.println("caught exception"+ e.getMessage());
        }
    }
}