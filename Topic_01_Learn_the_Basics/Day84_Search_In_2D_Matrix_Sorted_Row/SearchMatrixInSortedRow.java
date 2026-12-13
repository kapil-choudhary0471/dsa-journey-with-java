package Topic_01_Learn_the_Basics.Day84_Search_In_2D_Matrix_Sorted_Row;

public class SearchMatrixInSortedRow {
    public boolean searchMatrix(int[][] matrix, int target) {        
        for(int i=0;i<matrix.length;i++){
            int low=0;
            int high=matrix[i].length-1;
            int mid;
            while(low<=high){
                mid=low+(high-low)/2;
                if(matrix[i][mid]==target){
                    return true;
                }else if(matrix[i][mid]<target){
                    low=mid+1;
                }else{
                    high=mid-1;
                }
            }
        }
        return false;
    }
}
