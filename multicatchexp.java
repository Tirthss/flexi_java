public class multicatchexp{
    public static void main(String[] args) {
        try {
            String str = null;
            System.err.println(str.length());
        } catch ( NullPointerException e) {
            System.err.println("error null pointer exception");
        }
        catch (Exception e){
            System.err.println("someother error occured");
        }
    }
}
