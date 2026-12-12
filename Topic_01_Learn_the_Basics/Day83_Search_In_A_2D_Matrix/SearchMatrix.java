package Topic_01_Learn_the_Basics.Day83_Search_In_A_2D_Matrix;

public class SearchMatrix {
    public boolean searchMatrix(int[][] mat, int target) {
        for(int i=0;i<mat.length;i++){
            for(int j=0;j<mat[i].length;j++){
                if(mat[i][j]==target){
                    return true;
                }
            }
        }
        return false;
    }
}
