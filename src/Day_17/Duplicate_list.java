package Day_17;

import java.util.ArrayList;

class removeduplicates {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5, 1, 2, 3, 4, 4, 4, 6, 7, 8};

        ArrayList<Integer> a = new ArrayList<>();
        ArrayList<Integer> b = new ArrayList<>();


        for (int num : arr) {
            a.add(num);
        }


        for (int i = 0; i < a.size(); i++) {
            if (!b.contains(a.get(i))) {
                b.add(a.get(i));
            }
        }

        System.out.println("Original List : " + a);
        System.out.println("Unique List   : " + b);
    }
}