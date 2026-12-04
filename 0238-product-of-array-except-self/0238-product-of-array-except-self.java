class Solution {
    public int[] productExceptSelf(int[] nums) {
        // create the result array
        int[] result = new int[nums.length];
        Arrays.fill(result,1);
        //initally prefix and postfix are 1 [1,2,3,4]
        int prefix=1;
        int post=1;
        // iterate and perform left to right ---->
        for(int i=0;i<nums.length;i++){
            // we need to update result and prefix
            result[i]=prefix;
            prefix = nums[i]*prefix; //[1,1,2,6]
        }
        // now completed for prefix then right to left loop <----
        for(int i=nums.length-1;i>=0;i--){
            // we need to update result and postfix
            result[i]=result[i]*post; //[24,12,8,6]
            post=post*nums[i];
        }
        return result;
    }
}