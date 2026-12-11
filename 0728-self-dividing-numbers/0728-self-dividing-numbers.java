class Solution {
    public List<Integer> selfDividingNumbers(int left, int right) {
     List <Integer> result = new ArrayList<>();
     for(int v = left ; v <= right ; v++){
        int n = v;
        boolean allTrue = true;
        while(n > 0){
            int r =  n % 10;
            if( r == 0 || v % r != 0){
                allTrue =false;
                break;
            }
            n = n / 10;
        }
        if(allTrue){
            result.add(v);
        }
     }   
     return result;
    }
}