class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {

        int count = 0;
        int maxCount = 0;

        // Check each element in the array
        for(int num : nums){

            if(num == 1){
                count++;  // Increase count if element is 1
            }else{
                count = 0;  // Reset count if element is 0
            }

            // Store the maximum count
            maxCount = Math.max(maxCount, count);
        }

        return maxCount;  // Return the maximum consecutive ones
    }
}
