package placement;

public class Day8_RecursionFirstSecond {
    public static void main(String[] args) {
        fabanocci(10);
    }
    static void fabanocci(int n){
         int first = 0;
         int second = 1;
        for(int i = 0;i<n;i++){
            int temp = first+second;
            System.out.print(first+" ");
            first=second;
            second=temp;
        }
    }
}
