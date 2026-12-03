class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        if(strs.length==0){
            return new ArrayList();
        }
        Map<String,List> ansMap = new HashMap<>();

        int[] count = new int[26];

        //loop across given input strings
        for(String s : strs){
            // initially all values are 0 in array
            Arrays.fill(count,0);
            // change the value from 0 to 1
            for(char c : s.toCharArray()){
                count[c-'a']++;
            }

            //to store it in hashmap
            StringBuilder sb = new StringBuilder("");

            for(int i=0;i<26;i++){
                sb.append("#");
                sb.append(count[i]);

            }
            String key = sb.toString();

            // if the key is not present add it as new arraylist
            if(!ansMap.containsKey(key)){
                ansMap.put(key,new ArrayList());
            }
            // if the key already exist add it to the list of same key

            ansMap.get(key).add(s);

        }
        return new ArrayList(ansMap.values());
    }
}