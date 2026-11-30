class Solution {
    public boolean isPalindrome(int x) {
        if(x<0){
            return false;
        }
        int rev=0;
        int R;
        int o=x;
        while(x!=0){
            R=x%10;
            rev=rev*10+R;
            x=x/10;
        }
        if(rev==o){
            return true;
        }else{
            return false;
        }
    }
}