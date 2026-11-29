import java.util.Scanner;

public class Numnonzerorow {
    static void inputArray(int[][] arr, int rows, int cols){
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the elements of the 2d array: ");
        for(int i = 0; i < rows; i++){
            for(int j = 0; j < cols; j++){
                arr[i][j] = scn.nextInt();
            }
        }
    }

    static int countNonZeroRows(int[][] arr, int rows, int cols){
        int count = 0;
        for(int i = 0; i < rows; i++){
            boolean nonZero = true;

            for(int j = 0; j < cols; j++){
                if (arr[i][j] == 0) {
                    nonZero = false;
                    break;
                }
            }

            if(nonZero){
                count++;
            }
        }

        return count;

    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.print("Enter the number of rows in the array: ");
        int rows = scn.nextInt();
        System.out.print("Enter the number of columns int the array: ");
        int cols = scn.nextInt();

        int[][] arr = new int[rows][cols];
        inputArray(arr, rows, cols);
        int result = countNonZeroRows(arr, rows, cols);
        System.out.println("the number of non zero rows is: " + result);
    }
}
