package Topic_01_Learn_the_Basics.Day82_Row_With_Maximum_1s;

public class RowWithMax1s {
    public int rowWithMax1s(int[][] mat) {
        int maxCount=0;
        int row=0;
        int k=-1;
        for(int i[]:mat){
            int count=0;
            for(int j:i){
                if(j==1){
                    count++;
                }
            }
            if(maxCount<count){
                maxCount=count;
                k=row;
            }
            row++;
        }
        return k; 
    }
}
