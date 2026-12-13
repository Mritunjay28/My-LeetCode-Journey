class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<s.length();i+=2){
            char val = s.charAt(i);
            int shift =0;
            if(i+1<s.length())  shift= s.charAt(i + 1) - '0';

            sb.append(val);
            if(i+1<s.length()) sb.append((char)(shift+val));
        }

        return sb.toString();
    }
}