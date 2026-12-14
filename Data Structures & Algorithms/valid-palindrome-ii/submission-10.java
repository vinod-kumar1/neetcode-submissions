class Solution {
    public boolean validPalindrome(String s) {
     int l = 0, r = s.length() - 1;
boolean found = false;

     while(l < r){
        char lc = s.charAt(l), rc = s.charAt(r);

if(lc != rc){
    return isPal(s , l , r - 1) || isPal(s , l + 1, r);
}
l++;
r--;
     }   

return true;
    }

public boolean isPal(String s , int l , int r){
    while(l < r){
        if(s.charAt(l) != s.charAt(r)) return false;
        l++;
        r--;
    }

return true;
}

}