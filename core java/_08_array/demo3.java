//find sum of all elemnt
package _08_array;

public class demo3 {
   public static void main(String[] args){
        int[] arr={5,10,20,40,80};

        int sum = 0;
        for (int i = 0; i < arr.length;i++) {
            sum = sum + arr[i];

            System.out.println("sum = " +sum);
            
        }
        System.out.println(sum);
        
    }

}
