class Solution {
    public String decodeString(String s) {
     Stack<Character> st = new Stack<>();

for(char c : s.toCharArray()){
    if(c == ']'){
       StringBuilder temp = new StringBuilder();
       while(!st.isEmpty() && st.peek() != '[') temp.append(st.pop());
       st.pop();
       String temp2 = temp.reverse().toString();
       String num1 = "";
       while(!st.isEmpty() && (st.peek() + "").matches("[0-9]+")) num1 = st.pop() + num1;
       int num2 = Integer.parseInt(num1);

       for(int i = 0; i < num2; i++) {
        for(char ch : temp2.toCharArray()) st.push(ch);
       }
       
    }
    else st.push(c);
}

StringBuilder res = new StringBuilder();
while(!st.isEmpty()) res.append(st.pop());

return res.reverse().toString();

    }
}