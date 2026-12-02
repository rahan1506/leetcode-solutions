class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> map = new HashMap<>();

        //iterate through array
        for(int i=0;i<nums.length;i++){

            // calculate complement of current number
            int complement = target - nums[i];

            // if complement present in map
            if (map.containsKey(complement)){
                return new int[] {map.get(complement),i};
            }
            // otherwise add the current number and its index to map
            map.put(nums[i],i);

        }
        // return empty array if no solution is found
        return new int[] {};
    }
}