class Solution {
    public int maxScore(String s) {
        //count freq of 1;
        int one = 0;
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i) == '1'){
                one++;
            }
        }
        //count freq of 0 and when 1 encounter do one--
        //for each i cal final ans
        //loop executes till i < s.length()-1 coz i < s.length puts all ele into left substring which is invalid so s.length()-1 stops before last ele it keep last ele in right substring 
        int zero = 0;
        int ans = 0;
        for(int i=0; i<s.length()-1; i++){
            if(s.charAt(i) == '0'){
                zero++;
            }else{
                one--;
            }
            ans = Math.max(ans, one+zero);
        }
        return ans;
    }
}