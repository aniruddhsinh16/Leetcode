class Solution {
    public int[] getConcatenation(int[] nums) {

        ArrayList<Integer> list= new ArrayList<>();

        for(int j=0;j<2;j++){
            for(int i=0;i<nums.length;i++){
                list.add(nums[i]);
            }
        }

        int[] ans = new int[list.size()];

        for(int i=0;i<list.size();i++){
            ans[i]= list.get(i);
        }
        return ans;
        
    }
}