class Solution {
    public String toHex(int num) {
      String hex = "";
      for(int i = 0; i < 8; i++){
        int r = num & 15;
        if(r < 10){
            hex = (char)('0'+r)+hex;
        }else{
            hex = (char)('a'+(r-10))+hex;
        }
      num = num >>> 4;
      }   
      int i = 0;
      while(i < hex.length() -1 && hex.charAt(i) == '0'){
        i++;
      }
        return hex.substring(i);
    }
}