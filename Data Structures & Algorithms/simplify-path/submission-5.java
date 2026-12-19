class Solution {
    public String simplifyPath(String path) {
  
  Stack<String> st = new Stack<>();
  String temp[] = path.split("/");

  for(String s : temp){
    if(s.isBlank() || s.equals(".")) continue;

    if(s.equals("..")){
        if(!st.isEmpty()) st.pop();
    }
    else st.push(s);
  }

return "/" + String.join("/" , st);

      }
}