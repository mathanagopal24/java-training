package Day_17;
import java.util.Arrays;
import java.util.HashSet;

 class dup_removal {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 4, 3, 1};
        HashSet<Integer> hs = new HashSet<Integer>();

        for (int i : arr) {
            hs.add(i);
        }
        int[] nums = new int[hs.size()];
        int index = 0;
        for (int i : hs) {
            nums[index]= i;
            index++;
        }

        System.out.println(Arrays.toString(nums));
    }
}