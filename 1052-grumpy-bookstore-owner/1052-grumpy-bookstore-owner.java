class Solution {
    public int maxSatisfied(int[] customers, int[] grumpy, int minutes) {
        int satisfied = 0;

        for(int i=0;i<customers.length;i++)
        {
            if(grumpy[i]==0)
            {
                satisfied = satisfied + customers[i];
            }
        }

        int sum = 0;

        for(int i=0;i<minutes;i++)
        {
            if(grumpy[i] == 1)
            {
                sum = sum + customers[i];
            }
        }

        int max = sum;

        for(int i=minutes;i<customers.length;i++)
        {
            if(grumpy[i - minutes] == 1)
            {
                sum = sum - customers[i-minutes];
            }

            if(grumpy[i] == 1)
            {
                sum = sum + customers[i];
            }

            if(sum > max)
            {
                max = sum;
            }
        }
        return satisfied + max;
    }
}