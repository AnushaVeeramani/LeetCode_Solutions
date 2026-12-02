class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i=0;i<arr.length;i++)
        {
            int num = arr[i];
            if(map.containsKey(num))
            {
                map.put(num, map.get(num) + 1);
            }
            else
            {
                map.put(num, 1);
            }
        }
        
        HashSet<Integer> set = new HashSet<>();
        for( int freq : map.values())
        {
            if(set.contains(freq))
            {
                return false;
            }
            else
            {
                set.add(freq);
            }
        }
        return true;
    }

}