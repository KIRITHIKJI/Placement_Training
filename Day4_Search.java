package placement;

import java.util.*;
import java.util.ArrayList;

public class Day4_Search {
    public static void main(String[] args) {
        int target = 2;
        ArrayList<Integer> h = new ArrayList<>();
        h.addAll(Arrays.asList(1,2,2,2,3,5));
        System.out.println(h.indexOf(target));
        System.out.println(h.lastIndexOf(target));

        for(int i = 0; i < 26; i++){
            System.out.println((char)(i+97) + " ");
        }

        for(int j = 1; j <= 9; j++){
            for (int k = 0; k <= 9; k++){
                System.out.println(j +" " + j);
            }
        }

    }
}
