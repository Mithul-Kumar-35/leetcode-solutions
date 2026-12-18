class Solution {
    public int thirdMax(int[] nums) {
        
        TreeSet<Integer> set = new TreeSet<>();
        for (int num : nums) {
            set.add(num);
        }
        if(set.size() < 3) return set.last();
        int first = set.last();
        int second = set.lower(first);
        return set.lower(second);

    }
}