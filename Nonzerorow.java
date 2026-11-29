import java.util.Scanner;

public class Nonzerorow{
    public static boolean isnonzerorow(int r, int[][] array2d){
        for(int i = 0; i < array2d[r].length; i++){
            if(array2d[r][i] == 0){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("enter number of rows: ");
        int rows = scn.nextInt();
        System.out.println("enter the number of columns: ");
        int columns = scn.nextInt();
        int[][] array2d = new int[rows][columns];
        System.out.println("enter the numbers: ");
        for(int i = 0; i < rows; i++){
            for(int j = 0; j < columns; j++){
                array2d[i][j] = scn.nextInt();
            }
        }

        System.out.println("enter row number: ");
        int r = scn.nextInt();
        System.out.println(isnonzerorow(r, array2d));
    }
}