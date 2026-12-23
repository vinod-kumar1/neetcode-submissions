class FreqStack {
HashMap<Integer, Integer> fr = new HashMap<>();

HashMap<Integer , Stack<Integer>> st = new HashMap<>();
int max;

    public FreqStack() {
max = 0;        
    }
    
    public void push(int val) {
        fr.putIfAbsent(val, 0);
        fr.put(val , fr.get(val) + 1);

        int fq = fr.get(val);

        if(!st.containsKey(fq)) st.put(fq , new Stack<>());
        st.get(fq).push(val);
        max = Math.max(max , fq);

    }
    
    public int pop() {

int num = st.get(max).pop();
if(fr.containsKey(num)) fr.put(num , fr.get(num) - 1);

if(st.get(max).isEmpty()){
    max--;
    while(max > 0 && !st.containsKey(max)) max--;

}

return num;
    }
}

/**
 * Your FreqStack object will be instantiated and called as such:
 * FreqStack obj = new FreqStack();
 * obj.push(val);
 * int param_2 = obj.pop();
 */