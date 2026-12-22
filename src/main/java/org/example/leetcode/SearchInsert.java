package org.example.leetcode;

public class SearchInsert {
    public int searchInsert(int[] nums, int target) {
        var baixo = 0;
        var alto = nums.length - 1;
        var i = 0;
        var indexNum = 0;
        while(baixo <= alto){
            var meio = (baixo + alto) / 2;
            var chute = nums[meio];
            if (nums[i] < target && nums[i] > nums[i + 1]) indexNum = i + 1;
            else indexNum = nums.length + 1;

            if (chute == target) return meio;
            else if (chute > target) alto = meio - 1;
            else baixo = meio + 1;
            i++;
        }
        return indexNum;
    }
}
