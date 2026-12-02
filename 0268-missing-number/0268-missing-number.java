class Solution {
    public int missingNumber(int[] nums) {
        long sum=0;
        int n=nums.length;
        long expected_sum=(long)(n*(n+1))/2;
        for(int i=0;i<nums.length;i++)
        {
            sum=sum+nums[i];
        }
        long missingnum=expected_sum-sum;
        return (int) missingnum;
    }
}