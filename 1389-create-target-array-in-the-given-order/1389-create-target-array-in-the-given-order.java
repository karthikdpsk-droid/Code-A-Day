class Solution {
    public int[] createTargetArray(int[] nums, int[] index) {
        int[] arr = new int[nums.length];
        for(int i = 0; i < nums.length;i++){
            int pos = index[i];
            for(int j = i; j > pos;j--){
                arr[j]=arr[j-1];
            }
            arr[pos]=nums[i];
        }
        return arr;
    }
}