package ArrayMedium;

public class RotateMatrix10 {
    public static void rotatemat(int[][] matrix){
        int n=matrix.length;
        //without creating new
        //transpose
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                int temp=matrix[i][j];
                matrix[i][j]=matrix[j][i];
                matrix[j][i]=temp;
            }
        }
        //move from left to right
        for(int i=0;i<n;i++){
            int left=0;
            int right=n-1;
            while(left<right){
                int temp=matrix[i][left];
                matrix[i][left]=matrix[i][right];
                matrix[i][right]=temp;
                left++;
                right--;
            }
        }
    }
    public static void main(String[] args) {
          int matrix[][]={{1,2,3},{4,5,6},{7,8,9}};
          rotatemat(matrix);
          int n=matrix.length;
           for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }
        
    }
}
