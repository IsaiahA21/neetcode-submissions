class Solution {
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;
        int[] lis = new int [n];
        Arrays.fill(lis,1);// base the element is the LIS
        int res = 1;

        for (int i = 1; i < n; i++){
            for (int j= i-1; j >= 0; j--){
                if(nums[i] > nums[j]){
                    // if ele @ i is bigger....
                    lis[i] = Math.max(lis[i], 1+lis[j]);
                    res = Math.max(res, lis[i]);
                                        // System.out.println("@ i=" + i + " LIS arr: " + Arrays.toString(lis));
                }
            }
        }

        return res;

    }
}
