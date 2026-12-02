class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i=0;i<nums1.length;i++)
        {
            int num = nums1[i];

            if(map.containsKey(num))
            {
                map.put(num, map.get(num) + 1);
            }
            else
            {
                map.put(num, 1);
            }
        }

        ArrayList<Integer> list = new ArrayList<>();

        for(int i=0;i<nums2.length;i++)
        {
            int num = nums2[i];

            if(map.containsKey(num) && map.get(num) > 0)
            {
                list.add(num);
                map.put(num, map.get(num) - 1);
            }
        }

        int res[] = new int[list.size()];
        for(int i=0;i<list.size();i++)
        {
            res[i] = list.get(i);
        }
        return res;
    }
}