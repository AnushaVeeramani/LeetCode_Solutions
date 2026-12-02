class Solution {
    public String[] findRestaurant(String[] list1, String[] list2) {
        HashMap<String, Integer> map = new HashMap<>();

        for(int i=0;i<list1.length;i++)
        {
            map.put(list1[i], i);
        }

        ArrayList<String> result = new ArrayList<>();
        int minIndexSum = Integer.MAX_VALUE;

        for(int i=0;i<list2.length;i++)
        {
            String word = list2[i];
            
            if(map.containsKey(word))
            {
                int sum = map.get(word) + i;

                if(sum < minIndexSum)
                {
                    result.clear();
                    result.add(word);
                    minIndexSum = sum;
                }
                else if(sum == minIndexSum)
                {
                    result.add(word);
                }
            }
        }
        return result.toArray(new String[0]);

    }
}
