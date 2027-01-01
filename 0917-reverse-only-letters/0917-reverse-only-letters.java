class Solution {
    public String reverseOnlyLetters(String s) {
        int n = s.length();
        int i = 0;
        int j = n - 1;
        char[] ch = s.toCharArray();
        while(i < j){
            boolean leftLetter = (ch[i] >= 'a' && ch[i] <= 'z') ||
                                 (ch[i] >= 'A' && ch[i] <= 'Z');

            boolean rightLetter = (ch[j] >= 'a' && ch[j] <= 'z') ||
                                  (ch[j] >= 'A' && ch[j] <= 'Z');
            
            if(leftLetter && rightLetter){
                char temp = ch[i];
                ch[i] = ch[j];
                ch[j] = temp;
                i++;
                j--;
            }else if(!leftLetter){
                i++;
            }
            else if(!rightLetter) j--;
        }
        return new String(ch);
    }
}