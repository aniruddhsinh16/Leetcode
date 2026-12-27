class Solution {
    public String gcdOfStrings(String str1, String str2) {
        int min = Math.min(str1.length(),str2.length());

        for(int i = min; i>= 1; i--){
            String t = str1.substring(0,i);

            if(str1.equals(t.repeat(str1.length() / i)) && str2.equals(t.repeat(str2.length() / i))){
                return t;
            }
        }
        return "";
    }
}