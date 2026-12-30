class Solution {
    public String defangIPaddr(String address) {
        String [] a = address.split("") ;
        String s = "" ;

        for(int i = 0 ; i < address.length() ; i++){
            if(a[i].equals(".")){
                a[i] = "[.]";
            }
        }

        for(int i = 0 ; i < a.length ; i++){
            s += a[i] ;
        }

        return s ;
    }
}