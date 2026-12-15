package Topic_01_Learn_the_Basics.Day86_Find_Median_In_Row_Wise_Sorted_Matrix;

import java.util.Arrays;

public class FindMedian {
    public int findMedian(int[][] matrix) {
        int size=matrix.length*matrix[0].length;
        int result[]=new int[size];
        int k=0;
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[i].length;j++){
                result[k++]=matrix[i][j];
            }
        }
        Arrays.sort(result);
        return result[size/2];
    }    
}
