class Solution {
    public int findNumbers(int[] nums) {
        int cou = 0;
        for(int i = 0; i < nums.length;i++){
            int ch = nums[i];
            int count = 0;
            while(ch > 0){
                int r = ch % 10;
                ch  = ch /10;
                count++;
            }
            if(count % 2 ==0){
                cou++;
            }
        }
        return cou;
    }
}