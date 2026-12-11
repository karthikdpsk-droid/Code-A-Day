class Solution {
    public int addDigits(int num) {
        int r;
        while(num >= 10){
            int sum = 0;
            while(num>0){
                r = num%10;
                sum += r;
                num= num/10;
            }
            num = sum;}
            return num;
        }
    
}