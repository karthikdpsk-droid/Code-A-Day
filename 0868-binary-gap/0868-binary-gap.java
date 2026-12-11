class Solution {
    public int binaryGap(int n) {
    String binary = Integer.toBinaryString(n);
    int perIndex = -1;
    int maxGap = 0;
    for(int i = 0;i < binary.length();i++){
        if(binary.charAt(i)=='1'){
            if(perIndex != -1){
                maxGap = Math.max(maxGap,i  - perIndex);
            }
            perIndex = i;
        }
    }
    return maxGap;
    }
}