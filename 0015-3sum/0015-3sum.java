class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        
        for (int i = 0; i < nums.length && nums[i] <= 0; i++) {
            // Skip duplicate values for the first element
            if (i == 0 || nums[i] != nums[i - 1]) {
                twosum2(nums, i, result);
            }
        }
        return result; // Moved inside the threeSum method
    }

    void twosum2(int[] nums, int i, List<List<Integer>> result) {
        int left = i + 1;
        int right = nums.length - 1;
        
        while (left < right) {
            int sum = nums[i] + nums[left] + nums[right];
            
            if (sum < 0) {
                left++;
            } else if (sum > 0) { // Added missing condition
                right--;
            } else {
                // Fixed typo: Arraya -> Arrays
                result.add(Arrays.asList(nums[i], nums[left++], nums[right--]));
                
                // Skip duplicate values for the second element
                while (left < right && nums[left] == nums[left - 1]) {
                    ++left;
                }
            }
        }
    }
}
