class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String st = "";
        for(int i=0;i<words.length;i++){
            st = st+words[i];
            if(st.equals(s)){
                return true;
            }
            if(st.length() > s.length()){
                return false;
            }
        }
        return false;
    }
}