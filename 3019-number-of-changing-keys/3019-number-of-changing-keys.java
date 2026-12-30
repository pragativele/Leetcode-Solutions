class Solution {
    public int countKeyChanges(String s) {
        String lower = s.toLowerCase();
        int count = 0;
        for(int i=1; i<lower.length(); i++){
            if(lower.charAt(i) != lower.charAt(i-1)){
                count++;
            }
        }
        return count;
    }
}