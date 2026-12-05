import java.util.Scanner;

public class RemoveDuplicates {
    public int [] removeDuplicates(int[] arr) {
        int[] result = new int[arr.length];
        int index = 0;

        for (int i = 0; i < arr.length; i++){
            boolean duplicate = false;

            for(int j = 0; j < arr.length; j++){
                if (arr[i] == result[(j)]) {
                    duplicate = true;
                    break;
                }
            }

            if (!duplicate) {
                result[index] = arr[i];
                index++;
            }
        }

        int[] trimmedresult = new int[index];
        for(int i = 0; i < index; i++){
            trimmedresult[i] = result[i];
        }
        return trimmedresult;
    }


    public static void main(String[] args) {
        try(Scanner scn = new Scanner(System.in)){
            System.out.print("Enter the number of elements: ");
            int n = scn.nextInt();

            int[] arr = new int[n];
            System.out.println("Enter the elements");
            for(int i = 0; i < n; i++){
                arr[i] = scn.nextInt();
            }
            RemoveDuplicates obj = new RemoveDuplicates();
            int[] result = obj.removeDuplicates(arr);
            System.out.println("Array after removing duplicates: ");
            for(int value : result){
                System.out.print(value + " ");
            }
        }
    }
}
