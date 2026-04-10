package LeetCode.Math;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Q976 {
    static List<List<Integer>> validTriangle(int[] nums){
        Arrays.sort(nums);
        List<List<Integer>> valid = new ArrayList<>();
        for(int k = 2; k < nums.length; k++){
            int left = 0;
            int right = k - 1;
            while(left <= right){
                if(nums[left] + nums[right] > nums[k]){
                    while(left < right){
                        List<Integer> triangle = new ArrayList<>();
                        triangle.add(nums[left]);
                        triangle.add(nums[right--]);
                        triangle.add(nums[k]);

                        valid.add(triangle);
                    }
                }else{
                    left++;
                }
            }
        }
        System.out.println(valid);
        return valid;
    }
    public static void main(String[] args) {
        int[] nums = {1, 3, 5};
        List<List<Integer>> list = validTriangle(nums);
    }
}
