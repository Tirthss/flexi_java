public class arrays{
    public static void main(String[] args) {
        int[] numbers = {10,20,30,40,50};
         int[] numbers2 = {100,200,300,400,500};
          int[] numbers3 = {1,2,3,4,5};

        for(int i = 0;i < numbers.length; i++){
         System.out.println(numbers[i]);
        }
         for(int i = 0;i < numbers2.length; i++){
         System.out.println(numbers2[i]);
        }
        for(int i = 0;i < numbers3.length; i++){
         System.out.println(numbers3[i]);
        }
        for(int num : numbers){
            System.err.println(num);
        }
        for(int num2 : numbers2){
            System.err.println(num2);
        }
        for(int num3 : numbers3){
            System.err.println(num3);
        }

    }
}
    
