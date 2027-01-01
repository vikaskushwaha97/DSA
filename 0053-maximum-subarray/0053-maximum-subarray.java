class Solution {
    public int maxSubArray(int[] nums) {
        // int n = nums.length ;
        // int currentSum =0;
        // int maxSum= Integer.MIN_VALUE;

        // for(int i =0; i<n;i++){
        //     currentSum=0;
        //     for (int j=i;j<n;j++){

        //          currentSum += nums[j];
        //         if (currentSum> maxSum){
        //             maxSum = currentSum;

        //         }
        //     }
        // }return maxSum;

int currentSum = 0;
        int maxSum = Integer.MIN_VALUE;

        for (int num : nums) {
            currentSum += num;

            if (currentSum > maxSum) {
                maxSum = currentSum;
            }

            // The ONLY new rule: if running sum goes negative, reset to 0
            if (currentSum < 0) {
                currentSum = 0;
            }
        }
        return maxSum;






        
    }
}