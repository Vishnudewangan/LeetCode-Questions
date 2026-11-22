class Solution {
    public boolean checkString(String s) {
        int idxOFB = s.length();
        int idx = 0;
        for(char ch : s.toCharArray()){
            if(ch == 'b'){
                idxOFB = idx;
                break;
            }
            idx++;
        }

        for(int i=0;i<s.length();i++){
            if(s.charAt(i) == 'a' && idxOFB < i){
                return false;
            }
        }

        return true;
    }
}