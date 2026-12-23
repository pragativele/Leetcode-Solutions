class Solution {
    public String[] assignUmbrella(int[] rain) {
        int n = rain.length;
        int countA = 0;
        int countB = 0;
        String[] str = new String[rain.length];
        for(int i=0; i<rain.length-1; i++){
            if(rain[i] == 0){
                str[i] = "None";
            }else if((i + 1 < n) && (rain[i] == 1) && (rain[i + 1] == 1)){
                if(countA <= countB){
                    str[i] = "Alice";
                    countA++;
                }else{
                    str[i] = "Bob";
                    countB++;
                }
            }else{
                str[i] = "Bob";
                countB++;
            }
        }
        if(rain[rain.length-1] == 1){
            str[rain.length-1] = "Bob";
        }else{
            str[rain.length-1] = "None";
        }
        return str;
    }
}