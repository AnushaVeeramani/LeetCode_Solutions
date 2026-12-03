class Solution {
    public int[] leftRightDifference(int[] nums) {
        int total = 0;

        for(int i=0;i<nums.length;i++)
        {
            total = total + nums[i];
        }

        int leftsum=0;
        int res[] = new int[nums.length];

        for(int i=0;i<nums.length;i++)
        {
            int rightsum = total - leftsum - nums[i];

           res[i] = Math.abs(leftsum - rightsum);

           leftsum = leftsum + nums[i];
        }
        return res;

    }
}