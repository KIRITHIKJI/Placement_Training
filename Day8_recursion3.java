package placement;

public class Day8_recursion3 {
    static int count(int[] a, int i, int target){
        if(i==a.length) return 0;
        int found = 0;
        if(a[i]==target) found=1;
        return found+count(a,i+1,target);
    }
    public static void main(String[] args) {
        int[] a = {2,5,2,2};
        System.out.println(count(a,0,2));

    }
}
