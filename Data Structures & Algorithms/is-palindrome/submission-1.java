class Solution {
    public boolean isPalindrome(String s) {
        int idx1=0;
        int idx2=s.length()-1;
        s=s.toLowerCase();
        while (idx1<idx2)
        {
            if(!Character.isLetterOrDigit(s.charAt(idx1)))
            {
                idx1++;
            }
            else if(!Character.isLetterOrDigit(s.charAt(idx2))){
                idx2--;
            }
            else{
                if(s.charAt(idx1)!=s.charAt(idx2)){
                    return false;
                }
                else{
                    idx1++;
                    idx2--;
                }
            }





        }
        return true;
    }
}
