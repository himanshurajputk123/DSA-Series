class Solution {
    public char shift(char c, int i){
        return (char)(c + i);
    }
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while(i <= s.length() - 1){
            char chi = s.charAt(i);
            sb.append(chi);
            if(i < s.length() - 1){
                int j = i + 1;
                int chj = s.charAt(j) - '0';
                sb.append(shift(chi, chj));
            }
            i += 2;
        }
        return sb.toString();
    }
}