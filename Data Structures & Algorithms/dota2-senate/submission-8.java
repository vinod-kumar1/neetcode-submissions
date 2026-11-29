public class Solution {
    public String predictPartyVictory(String senate) {
Deque<Integer> rq = new ArrayDeque<>();
Deque<Integer> dq = new ArrayDeque<>();
    int n = senate.length();

    for(int i = 0; i < senate.length(); i++){
        if(senate.charAt(i) == 'D') dq.addLast(i);
        else rq.addLast(i);
    }

while(!rq.isEmpty() && !dq.isEmpty()){
    int r = rq.removeFirst(), d = dq.removeFirst();

if(r < d) rq.addLast(r + n);
else if(d < r) dq.addLast(d + n);
}

return rq.isEmpty() ? "Dire" : "Radiant";

    }
}