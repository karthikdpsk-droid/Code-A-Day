int maxSubArray(int* nums, int numsSize) {
    int maxSum = nums[0];   // answer must include at least one element
    int currSum = 0;

    for (int i = 0; i < numsSize; i++) {
        currSum += nums[i];            // add current number
        if (currSum > maxSum) 
            maxSum = currSum;          // update max
        if (currSum < 0) 
            currSum = 0;               // reset if negative
    }

    return maxSum;
}
