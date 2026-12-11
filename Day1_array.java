package placement;

import java.util.Arrays;

public class Day1_array {
    public static void main(String[] args) {
        int [] num = {10,20,30,40,50};
        int sum = 0;
        int largest = num[0];
        for (int n : num){
            System.out.println(n);
            sum += n;                  //Sum of the Array
        }
        for (int i=1; i<num.length;i++){
            if (largest<num[i]){       //Largest of the Array
                largest = num[i];
            }
        }
        for (int n : num){
            int sq = n * n;
            System.out.println("The square of the number" + n + " is: " + sq);
        }
        System.out.println(Arrays.toString(num));
        System.out.println(sum);
        System.out.println("The largest number is: " + largest);

    }
}
