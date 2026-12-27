class Solution {
    public boolean isFascinating(int n) {
        String s = Integer.toString(n) + Integer.toString(2 * n) + Integer.toString(3 * n);
        char [] a = s.toCharArray();

        HashMap<Character, Integer> map = new HashMap<>();

        for(char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        for(char i = 0 ; i < s.length() ; i++){
               if(a[i] == '0' || map.get(a[i]) != 1){
                return false ;
               }
        }
    

        return true ;
    }
}