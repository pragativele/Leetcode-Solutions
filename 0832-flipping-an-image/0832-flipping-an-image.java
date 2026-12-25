class Solution {
    public int[][] flipAndInvertImage(int[][] image) {
        for(int i=0; i<image.length; i++){
            int left = 0;
            int right = image[i].length - 1;
            while(left <= right){
                int a = image[i][left];
                int b = image[i][right];
                if(left == right){
                    image[i][left] = 1 - b;
                }else{
                    image[i][left] = 1- b;
                    image[i][right] = 1- a;
                }
                left++;
                right--;
            }
        }
        return image;
    }
}