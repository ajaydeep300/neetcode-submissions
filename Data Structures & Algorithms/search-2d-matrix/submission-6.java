class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int r = matrix.length;
        int c = matrix[0].length;
        int left = 0;
        int right = r * c - 1;

        while(left <= right){
            int mid = left + (right - left)/2;
            int sr = mid / c;
            int sc = mid % c;
            if(matrix[sr][sc] < target){
                left = mid + 1;
            }
            else if(matrix[sr][sc] > target){
                right = mid - 1;
            }
            else{
                return true;
            }
        }

        return false;
        
    }
}
