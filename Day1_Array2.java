package placement;

import java.util.Arrays;

public class Day1_Array2 {
    public static void main(String[] args) {
        int[] a = {10,20,30};
        int[] b = a;
        a[0] = 100;
        System.out.println(Arrays.toString(a));
        System.out.println(Arrays.toString(b));

        int[] num = {4,7,2,9,6};
        int sum = 0;
        for(int n : num){
            sum += n;
        }
        
    }
}
