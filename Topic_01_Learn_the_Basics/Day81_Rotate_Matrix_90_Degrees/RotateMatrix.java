package Topic_01_Learn_the_Basics.Day81_Rotate_Matrix_90_Degrees;

public class RotateMatrix {
    public void rotateMatrix(int[][] matrix) {
        int rows=matrix.length-1;
        int cols=0;
        int i=0,j=0;
        int [][]resultMatrix=new int[matrix.length][matrix[0].length];
        while(cols<matrix[0].length){
            j=0;
            rows=matrix.length-1;
            while(rows>=0){
                resultMatrix[i][j]=matrix[rows][cols];
                rows--;
                j++;
            }
            cols++;
            i++;
        }
        for(int p=0;p<matrix.length;p++){
            for(int q=0;q<matrix[0].length;q++){
                matrix[p][q]=resultMatrix[p][q];
            }
        }
    }
}
