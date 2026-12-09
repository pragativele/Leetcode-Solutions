class Solution {
    public int maximumNumberOfStringPairs(String[] words) {
        HashSet<String> set = new HashSet<>();
        int count = 0;
        for(int i=0; i<words.length; i++){
            String str1 = words[i];
            String str2 = "" + str1.charAt(1) + str1.charAt(0);
            if(set.contains(str2)){
                count++;
            }
            set.add(str1);
        }
        return count;
    }
}