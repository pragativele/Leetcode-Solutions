class Solution {
    public int wateringPlants(int[] plants, int capacity) {
        int count = 0;
        int cap = capacity;
        for(int i=0; i<plants.length; i++){
            if(cap >= plants[i]){
                count++;
                cap = cap - plants[i];
            }else{
                count = count + i;
                cap = capacity;
                count = count + i + 1;
                cap = cap - plants[i];
            }
        }
        return count;
    }
}