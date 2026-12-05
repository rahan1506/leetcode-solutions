class Solution {
    public boolean isAlienSorted(String[] words, String order) {
        Map <Character , Integer> ordermap= new HashMap<>();

        // iterate over given input order to store in hashmap
        for(int i=0; i<order.length();i++){
            ordermap.put(order.charAt(i),i);
        }
        //iterate over the words given as input
        for(int i=0;i<words.length-1;i++){
            //loop over the character in a words
            for(int j=0;j<words[i].length();j++){
                //  batman,bat
                if(j>=words[i+1].length()){
                    return false;
                }
                // both words are not same then compare the position in hashmap
                if(words[i].charAt(j)!=words[i+1].charAt(j)){
                    int current = ordermap.get(words[i].charAt(j));
                    int next = ordermap.get(words[i+1].charAt(j));
                    if (next<current){
                        return false;
                    }
                    else{
                        break;
                    }

                }

            }

        }
        return true;
    }
}