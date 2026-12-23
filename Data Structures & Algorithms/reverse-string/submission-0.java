class Solution {
    public void reverseString(char[] s) {
        int start=0;
        int end=s.length-1;

        while(start<=end){
            char ch1=s[start];
            char ch2=s[end];

            char temp=s[start];
            s[start]=ch2;
            s[end]=temp;

            start++;
            end--;
        }
        
    }
}