package array;

import javax.swing.plaf.synth.SynthOptionPaneUI;

public class  demo2 {
    public static void main(String[] args) {
        int[] array = {5,15,20,10,3,4};
        int sum=0;

        for (int i=0;i<array.length;i++){
            if (array[i] % 2 == 0) {
                sum=sum+array[i];

            }
            //  sum=sum+array[i];
            // System.out.print(sum);


        }

        System.out.println(sum);


    }
}