class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Set<Integer> set=new HashSet<>();

        // iterate over the values in array
        for (int i=0;i<nums.length;i++){
            if(set.contains(nums[i])){

                // if already present
                return true;
            } // if not present
            set.add(nums[i]);
            if(set.size()>k){

                // if size of window exceeds
                set.remove(nums[i - k]);
            }
        } // no duplicated
        return false;
    }
}