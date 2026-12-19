class Solution {
    public String simplifyPath(String path) {
  

String[] temp= path.split("/");

Deque<String> dq = new ArrayDeque<>();

for(String s : temp){
    if(s.isEmpty() || s.equals(".")) continue;

    if(s.equals("..")) {
        if(!dq.isEmpty()) dq.removeLast();
    }
    else dq.addLast(s);
}

StringBuilder res = new StringBuilder();
res.append("/");

while(!dq.isEmpty()){
String s = dq.removeFirst();
if(s.equals("{}")) continue;

res.append(s);
if(!dq.isEmpty()) res.append("/");
}

return res.toString();

      }
}