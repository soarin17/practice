import java.util.Scanner;
import java.util.HashSet;
import java.util.Set;

public class RemoveUnique {

    public int[] findDuplicates(int[] arr) {
        Set<Integer> uniqueValues = new HashSet<>();
        Set<Integer> duplicateValues = new HashSet<>();

        for(int num : arr) {
            if(!uniqueValues.add(num)) {
                duplicateValues.add(num);
            }
        }

        int[] result = new int [duplicateValues.size()];
        int index = 0;

        for(int num : duplicateValues){
            result[index] = num;
            index++;
        }

        return result;
    }

    public static void main(String[] args) {
        try(Scanner scn = new Scanner(System.in)){
            RemoveUnique obj = new RemoveUnique();
            System.out.print("Enter the number of elements: ");
            int n = scn.nextInt();
            int[] arr = new int[n];
            System.out.println("Enter the elements; ");
            for(int i = 0; i < n; i++){
                arr[i] = scn.nextInt();
            }

            int[] result = obj.findDuplicates(arr);
            if(result.length > 0){
                System.out.print("Duplicates found: ");
                for(int num : result){
                    System.out.print(num + " ");
                }
            }else {
                System.out.println("No duplicates found");
            }
        }
    }
}
// public class RemoveUnique {
//     public int[] findDuplicates(int[] arr){
//         int[] result = new int[arr.length];
//         int index = 0;

//         for (int i = 0; i < arr.length; i++){
//             boolean duplicate = false;

//             for(int j = 0; j < arr.length; j++){
//                 if (arr[i] == result[(j)]) {
//                 duplicate = true;
//                 break;
//             }
//         }

//         if(duplicate){
//             boolean alreadyAdded = false;

//             for(int j = 0; j < index; j++){
//                 if(arr[i] == result[i]){
//                     alreadyAdded = true;
//                     break;
//                 }
//             }

//             if (!alreadyAdded) {
//                 result[index] = arr[i];
//                 index++;
//             }
//         }
//         int[] trimmedresult = new int[index];
//         for(int k = 0; k < index; k++){
//             trimmedresult[k] = result[k];
//         }

//         return trimmedresult;
//     }
//         return result;


// }


// }



