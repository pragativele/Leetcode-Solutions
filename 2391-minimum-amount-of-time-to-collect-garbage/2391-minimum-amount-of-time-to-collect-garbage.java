class Solution {
    public int garbageCollection(String[] garbage, int[] travel) {
        //total time = total pickup time + total travel time
        //total pickup time = 1 min for each garbage eg, "G" = 1 min + "GP" = 2 min(length of garbage)
        int len = 0;
        int lastM = 0;
        int lastP = 0;
        int lastG = 0;
        for(int i=0; i<garbage.length; i++){
            //total pickup time
            len += garbage[i].length();
            for(int j =0; j<garbage[i].length(); j++){
                char ch = garbage[i].charAt(j);
                //total time for each garbage = pickup time + its last index
                if(ch == 'M') lastM = i;
                if(ch == 'P') lastP = i;
                if(ch == 'G') lastG = i;
            }
        }

        //prefix sum cal total time for travel of each index
        int[] prefixsum = new int[travel.length + 1];
        for(int i=0; i<travel.length; i++){
            prefixsum[i+1] = prefixsum[i] + travel[i];
        }
        //return total time
        return len + prefixsum[lastM] + prefixsum[lastP] + prefixsum[lastG];
    }
}