class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for (int num : nums) {

            // if already present in hashset
            if (set.contains(num)) {
                return true;
            }
            // add to hashset
            set.add(num);
        }
        return false;  // no duplicate
    }
}