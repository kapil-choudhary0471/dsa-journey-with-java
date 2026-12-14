package Topic_01_Learn_the_Basics.Day85_Find_Peak_Element_In_2D_Matrix;

public class FindPeakGrid {
    public int[] findPeakGrid(int[][] mat) {
        int top=0,bottom=0,left=0,right=0;
        int arr[]=new int[2];
        for(int i=0;i<mat.length;i++){
            for(int j=0;j<mat[0].length;j++){
                left=j-1;
                right=j+1;
                top=i-1;
                bottom=i+1;
                if(left<0){
                    left=0;
                }
                if(right>mat[0].length-1){
                    right=mat[0].length-1;
                }
                if(top<0){
                    top=0;
                }
                if(bottom>mat.length-1){
                    bottom=mat.length-1;
                }
                
                if(mat[i][j]>=mat[i][left]&&mat[i][j]>=mat[i][right]
                   &&mat[i][j]>=mat[top][j]&&mat[i][j]>=mat[bottom][j])
                {
                    arr[0]=i;
                    arr[1]=j;
                    return arr;
                }
            }
        }
        return arr;
    }
}
