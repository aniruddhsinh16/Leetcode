
import java.util.ArrayList;

class Solution {
    public int[] shuffle(int[] nums, int n) {

        // Create an ArrayList
        ArrayList<Integer> list = new ArrayList<>();

        // Add elements alternatively
        for (int i = 0; i < n; i++) {

            list.add(nums[i]);

            list.add(nums[i + n]);
        }

        // Convert ArrayList into int array
        int[] result = new int[list.size()];

        for (int i = 0; i < list.size(); i++) {
            result[i] = list.get(i);
        }

        return result;
    }
}
