import java.util.ArrayList;

class Solution {
    public int[] runningSum(int[] nums) {

        ArrayList<Integer> list = new ArrayList<>();

        int sum = 0;

        for (int i = 0; i < nums.length; i++) {

            sum = sum + nums[i];

            list.add(sum);
        }
        int[] ans = new int[list.size()];
        for (int i = 0; i < list.size(); i++) {
            ans[i] = list.get(i);
        }

        return ans;
    }
}