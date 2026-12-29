class Solution {
    public void reverseString(char[] s) {
        int idx1=0;
        int idx2=s.length-1;
        char temp=0;
        while(idx1<idx2)
        {
             temp=s[idx1];
             s[idx1]=s[idx2];
             s[idx2]= temp;
            idx1++;
            idx2--;
        }
    }
}