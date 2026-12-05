class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length==0){
            return 0;
        }
        HashSet<Integer> numset = new HashSet<>();
        //store the nums array in hashset removes duplicate
        for(int i=0;i<nums.length;i++){
            numset.add(nums[i]);
        }
        int lcs=1;
        // loop over numbers in set
        for(int num:numset){
            //check whether previous element is present
            if(numset.contains(num-1)){
                continue;
            }
            else{
                int current = num;
                int currentsub = 1;
                while(numset.contains(current+1)){
                    current++;
                    currentsub++;
                }
                lcs = Math.max(lcs,currentsub);
            }
        }
        return lcs;
    }
}