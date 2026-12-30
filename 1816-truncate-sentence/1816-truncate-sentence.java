class Solution {
    public String truncateSentence(String s, int k) {
        String [] a = s.split(" ");
        String str = "" ;
        for(int i = 0 ; i < k ; i++){
               str += a[i] + " " ;
        
        }
        return str.trim() ;
    }
}