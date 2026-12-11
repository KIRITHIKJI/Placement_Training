package placement;

import java.util.Arrays;

public class Day2_Array {
    public static void main(String[] args) {

    int[] arr = {10,20,30,40,50};
    int left = 0, right = arr.length;
    while(left < right){
        int temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;
        left++;
        right--;
    }
        System.out.println(Arrays.toString(arr));
    }
} 

//int[] a1 = {40,50,10,20,30};
//Arrays.sort(a1);
//Arrays.sort(a1,1,4)

//int[] a = {10,20,30,40,50};
//int index = Arrays.binarySearch(a,30);

//int[] a = new int[4];
//Arrays.fill(a,7);

//int[] a = {10,20,30,40,50};
//Arrays.fill(a,1,4,0);

//int[] a = new int[5];
//Arrays.setAll(a,i -> (i + 1) * 10);

//int[] a = {10,20,30};
//int[] b = Arrays.copyOf(a,5);

//int[] a = {10,20,30,40,50};
//int[] b = {0,0,0,0};
//System.arraycopy(a,1,b,0,2);

// int[] a = {10,20,30};
// int[] b = {10,99,30};
// System.out.println(Arrays.mismatch(a,b));

//int[][] a = {{1,2},{3,4}};
//int[][] b = {{1,2},{3,4}};
//System.out.println(Arrays.deepToString(a));

//int[] a = {10,20,30,40};
//int sum = Arrays.stream(a).sum();
//System.out.println(sum);

//int[] a = {40,10,30,20};
//int min = Arrays.stream(a).min().orElse(0);
//System.out.println(min);

//int[] a = {40,10,30,20};
//int max = Arrays.stream(a).max().orElse(0);
//System.out.println(max);

//int[] a = {40,10,30,20};
//double avg = Arrays.stream(a).average().orElse(0);
//System.out.println(avg);

//int[] a = {5,10,15,20,25};
//long count= Arrays.stream(a).filter(x -> x > 15).count();
//System.out.println(count);

//int[] b = {1,2,3,4,5,6};
//long even = Arrays.stream(b).filter(x -> x % 2 ==0).count();
//System.out.println(even);

//int[] c = {1,2,3,4,5,6};
//long odd = Arrays.stream(c).filter(x -> x % 2 != 0).count();
//System.out.println(odd);

