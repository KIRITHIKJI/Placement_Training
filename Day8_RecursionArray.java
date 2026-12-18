package placement;

import java.util.ArrayList;
import java.util.List;

public class Day8_RecursionArray {
    static List<String> build(int n){
        List<String> ans = new ArrayList<>();
        ans.add("");
        System.out.println("Before Entering into loop:");
        System.out.println("ans = " + ans);
        for(int i = 0;i < n; i++){
            List<String> next = new ArrayList<>();
            for (String s : ans)
                for (char c : "01".toCharArray())
                    next.add(s+c);
            ans = next;
            System.out.println((i+1) + " iteration: ");
            System.out.println("ans = " + ans);
        }
        return ans;
    }
    public static void main(String[] args) {
        build(3);

    }
}
