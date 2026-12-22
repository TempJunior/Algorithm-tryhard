package org.example.leetcode;

public class ApplyOperations {
    public int[] applyOperations(int[] nums) {
        for (int i = 0; i < nums.length - 1; i++){
            if (nums[i] == nums[i + 1]){
                var numeroDoIndex = nums[i];
                nums[i] = numeroDoIndex * 2;
                nums[i + 1] = 0;
            }
        }

        int posicaoInsert = 0;
        for (int j = 0; j < nums.length; j++){
            if (nums[j] != 0){
                var numeroAnterior = nums[posicaoInsert];
                nums[posicaoInsert] = nums[j];
                nums[j] = numeroAnterior;
                posicaoInsert++;
            }
        }
        return nums;
    }

    public static void main(String[] args) {
        int[] nums = {0,1};
        ApplyOperations applyOperations = new ApplyOperations();
        int[] result = applyOperations.applyOperations(nums);
        for (int num : result) {
            System.out.print(num + " ");
        }
    }
}
