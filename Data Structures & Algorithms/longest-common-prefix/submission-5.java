class Solution {
    public String longestCommonPrefix(String[] strs) {
       String cur = strs[0];

       for(int i = 1; i < strs.length; i++){
int temp = 0;
StringBuilder temp2 = new StringBuilder();

for(int j = 0; j < Math.min(cur.length() , strs[i].length()); j++){
if(cur.charAt(j) != strs[i].charAt(j)) break;
temp++;
temp2.append(cur.charAt(j));
}
if(temp == 0) return "";
if(temp < cur.length()) {
    cur = temp2.toString();
}
       }

return cur;
    }
}