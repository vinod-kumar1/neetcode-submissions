
class Solution {
    public String decodeString(String s) {

Stack<Character> st = new Stack<>();

for(char c : s.toCharArray()){
    if(c == ']'){
      ArrayList<Character> temp = new ArrayList<>();
      while(!st.isEmpty() && st.peek() != '[') temp.add(st.pop());
      st.pop();
      String num = "";
      while(!st.isEmpty() && Character.isDigit(st.peek())) num = st.pop() + num;
      int num2 = Integer.parseInt(num);
      Collections.reverse(temp);

      for(int i = 0; i < num2 ; i++) st.addAll(temp);
    }
    else st.push(c);
}
    
StringBuilder res = new StringBuilder();
while(!st.isEmpty()) res.append(st.pop());


return res.reverse().toString();
    }
}