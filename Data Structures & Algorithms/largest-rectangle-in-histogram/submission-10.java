class Solution {
    public int largestRectangleArea(int[] heights) {
     int len = heights.length;
        int[] ps = new int[len] , ns = new int[len];

        Stack<Integer> st = new Stack<>();

        for(int i = 0; i < len; i++){
            int n = heights[i];

            while(!st.isEmpty() && n <= heights[st.peek()]) st.pop();

            if(st.isEmpty()) ps[i] = -1;
            else ps[i] = st.peek();
            st.push(i); 
        }

        st.clear();

        for(int i = len - 1; i >= 0; i--){
            int n = heights[i];

            while(!st.isEmpty() && n <= heights[st.peek()]) st.pop();

            if(st.isEmpty()) ns[i] = len;
            else ns[i] = st.peek();
            st.push(i);
        }
    
int max = 0;

    for(int i = 0; i < len; i++){
max = Math.max(max , heights[i] * (ns[i] - ps[i] - 1));       
    }


return max;
    }
}
