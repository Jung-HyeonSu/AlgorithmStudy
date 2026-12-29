class Solution {
    public int solution(int[][] sizes) {
        int maxA = 0;
        int maxB = 0;
        for(int i=0; i<sizes.length; i++){
            if(sizes[i][0] < sizes[i][1]){
                int temp = sizes[i][0];
                sizes[i][0] = sizes[i][1];
                sizes[i][1] = temp;
            }
            if(maxA < sizes[i][0]){
                maxA = sizes[i][0];
            }
            if(maxB < sizes[i][1]){
                maxB = sizes[i][1];
            }
        }
        return maxA * maxB;
    }
}