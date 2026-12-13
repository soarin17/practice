import java.util.*;

public class Substrings {
        public static List<List<Integer>> subsets(int[] nums){
            List<List<Integer>> result = new ArrayList<>();
            List<Integer> current = new ArrayList<>();
            Arrays.sort(nums);
            findSubsets(nums, 0, current, result);

            return result;
        }

        public static void findSubsets(int[] nums, int index, List<Integer> current, List<List<Integer>> result){
          
          
            if (index == nums.length){
                result.add(new ArrayList<>(current));
                return;
            }

            int next = index + 1;

            while(next < nums.length && nums[next] == nums[index]){
                next++;
            }

            findSubsets(nums, next, current, result);

            current.add(nums[index]);



            findSubsets(nums, index + 1, current, result);

            current.remove(current.size() - 1);
        }
        public static void main(String[] args) {
           
            
            int[] nums = {1, 2, 2};
            List<List<Integer>> result = subsets(nums);
            System.out.println(result);
        }
}
