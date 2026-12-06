class Solution {
    public int prefixCount(String[] words, String pref) {
        int count = 0;
        for(int i=0; i<words.length; i++){
            boolean check = words[i].startsWith(pref);
            if (check){
                count++;
            }
        }
        return count;
    }
}