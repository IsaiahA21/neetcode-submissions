/**
Kadane's Algorithm - finds the largest sum of a contiguous subarray.
Kadane’s Algorithm is based on one simple observation:
if the running sum becomes negative, keeping it will only reduce the sum of any future subarray
So whenever the current sum drops below zero, we reset it and start a new subarray from the next element.
*/
class Solution {

    public int maxSubArray(int[] nums) {
       int n = nums.length;
        int res = nums[0];
        int currSum = nums[0];

        for (int i = 1; i < n; i++) {

            currSum = Math.max(nums[i], currSum+ nums[i]);
            res = Math.max(res, currSum);
        }
        return res;
    }
}
