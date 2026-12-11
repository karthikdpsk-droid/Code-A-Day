class Solution {
    public int titleToNumber(String columnTitle) {

        int len=columnTitle.length();
        len=len-1;
        int result=0;
        for(char ch:columnTitle.toCharArray())
        {
            int value=ch-'A'+1;
            result=result+value*(int)Math.pow(26,len);
            len--;
        }   
        return result;
    }
}