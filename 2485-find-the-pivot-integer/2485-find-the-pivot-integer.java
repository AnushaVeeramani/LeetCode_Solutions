class Solution {
    public int pivotInteger(int n) {
        int expectedSum = ( n * (n + 1) ) / 2;

        int leftsum = 0;
        
        for(int i=1;i<=n;i++)
        {
            leftsum = leftsum + i;

            int rightsum = expectedSum - leftsum + i;

            if(leftsum == rightsum)
            {
                return i;
            }
        }
        return -1;
    }
}