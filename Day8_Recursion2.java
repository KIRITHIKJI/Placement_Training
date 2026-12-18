package placement;

public class Day8_Recursion2 {
    static void print(int[] a, int i){
        if(i<0) return;
        System.out.println(a[i] + " ");
        print(a,i-1);
    }
    public static void main(String[] args) {
        int[] a= {4,8,2,9};
        print(a,a.length - 1);

    }
}
