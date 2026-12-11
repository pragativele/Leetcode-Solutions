class Solution {
    public int countSeniors(String[] details) {
        int count = 0;
        for(int i=0; i<details.length; i++){
            String s = details[i];
            String substr = s.substring(11,13);
            int age = Integer.parseInt(substr);
            if(age > 60){
                count++;
            }
        }
        return count;
    }
}