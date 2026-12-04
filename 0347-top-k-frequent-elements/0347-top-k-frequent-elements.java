class Solution {
    public int[] topKFrequent(int[] nums, int k) {
       
        //creating a hashmap
        Map<Integer,Integer> count=new HashMap<>();
        for (int n:nums){
            //add the elements with the frequency count
            count.put(n,count.getOrDefault(n,0)+1); // num and the count
        }
        // initialize a priority queue of k length
        Queue <Integer> heap=new PriorityQueue<>(
            (a,b) -> count.get(a)-count.get(b));
        for (int n:count.keySet()){
            heap.add(n);

            if (heap.size()>k){
                heap.poll();
            }
        }
        int[] ans = new int[k];
        for (int n=0;n<k;n++){
            ans[n] = heap.poll();
        }
    return ans ;
}
}