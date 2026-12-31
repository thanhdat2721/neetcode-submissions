class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int rows = matrix.length;
        int cols = matrix[0].length;

        int top = 0, bot = rows-1;

        while(top<=bot){
            int row = top + (bot-top)/2;

            if(matrix[row][0]> target){
                bot = row-1;
            }else if(matrix[row][cols-1]< target){
                top = row+1;
            }else break;
        } 

        if(!(top<=bot))return false;
        int row = (top+bot)/2;
        int left = 0, right = cols-1;

        while(left<=right){
            int mid = left + (right-left)/2;
            if(matrix[row][mid]< target){
                left = mid+1;
            }else if(matrix[row][mid]> target){
                right = mid-1;
            }else return true;
        }
        return false;
    }
}
