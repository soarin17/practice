import java.util.ArrayList;
import java.util.List;

public class Permutations {

    List<List<Integer>> ans = new ArrayList<>();
    public list<List<Integer>> permute(int[] nums){
        helper(0, nums, new ArrayList<>());
        return ans;
    }

    public void helper (int idx, int[] nums, Arraylist<Integer> curr){
        if(curr.size() == nums.length){
            ans.add(new ArrayList<Integer>(curr));
            return;
        }
        for(int i = idx; i < nums.length; i++){
            curr.add(nums[i]);
            swap(nums, i, idx);
            helper(idx + 1, nums, curr);
            swap(nums, i, idx);
            curr.remove(curr.size() - 1);
        }
    }

    public void swap(int[] nums, int i, int idx){
        int temp = nums[i];
        nums[i] = nums[idx];
        nums[idx] = temp;
    }
    public static void main(String[] args) {
        Permutations solution = new Permutations();
        int[] nums = {1, 2, 3};
        List<List<Integer>> result = solution.permute(nums);
        System.out.println(result);
    }
}