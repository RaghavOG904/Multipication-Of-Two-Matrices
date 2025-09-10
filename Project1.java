import java.util.*;
public class Project1{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter The Number Of Rows : ");
        int rows1 = sc.nextInt();
        System.out.print("Enter The Number Of Columns : ");
        int columns1 = sc.nextInt();
        int[][] matrix1 = new int[rows1][columns1];

        for ( int i = 0 ; i < rows1 ; i++ ){
            for( int j = 0 ; j < columns1 ; j++ ){
                matrix1[i][j] = sc.nextInt();                
            }
        }
        System.out.print("Enter The Number Of Rows : ");
        int rows2 = sc.nextInt();
        System.out.print("Enter The Number Of Columns : ");
        int columns2 = sc.nextInt();
        int[][] matrix2 = new int[rows2][columns2];

        for ( int i = 0 ; i < rows2 ; i++ ){
            for ( int j = 0 ; j < columns2 ; j++ ){
                matrix2[i][j] = sc.nextInt();
            }
        }
        int[][] matrix3 = new int[rows1][columns2];


        for ( int i = 0 ; i < rows1 ; i++ ){
            for ( int j = 0 ; j < columns2 ; j++ ){
                matrix3[i][j] = 0;
                for ( int k = 0 ; k < columns1 ; k++){
                    matrix3[i][j] = matrix3[i][j] + matrix1[i][k] * matrix2[k][j];
                } 
            }
        }
        System.out.println("Resultant Matrix");
        for ( int i = 0 ; i < rows1 ; i++ ){
            for ( int j = 0 ; j < columns2 ; j++ ){
                System.out.print(matrix3[i][j] + " ");
            }
            System.out.println();
        }
    }
}