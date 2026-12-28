class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder prefixString = new StringBuilder();
        for(int i = 0; i < words.length; i++){
            prefixString.append(words[i]);
            if(prefixString.toString().equals(s)) return true;
        }
        return false;
    }
}