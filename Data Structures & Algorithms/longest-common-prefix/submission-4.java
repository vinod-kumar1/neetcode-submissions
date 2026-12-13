class Solution {
    public String longestCommonPrefix(String[] strs) {
       String cur = strs[0];

       for(int i = 1; i < strs.length; i++){
int temp = 0;
for(int j = 0; j < Math.min(cur.length() , strs[i].length()); j++){
if(cur.charAt(j) != strs[i].charAt(j)) break;
temp++;
}
if(temp == 0) return "";
if(temp < cur.length()) {
    cur = strs[i].substring(0 , temp );
}
       }

return cur;
    }
}