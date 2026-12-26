class Solution {
    public int largestRectangleArea(int[] heights) {
     int len = heights.length;
        int[] ps = new int[len] , ns = new int[len];

        Stack<Integer> st1 = new Stack<>();
        Stack<Integer> st2 = new Stack<>();
int max = 0;

        for(int i = 0; i < len; i++){

            int n = heights[i];

            while(!st1.isEmpty() && n <= heights[st1.peek()]) st1.pop();

            if(st1.isEmpty()) ps[i] = -1;
            else ps[i] = st1.peek();
            st1.push(i); 

           int j = len - 1 - i;

            int m = heights[j];

            while(!st2.isEmpty() && m <= heights[st2.peek()]) st2.pop();

            if(st2.isEmpty()) ns[j] = len;
            else ns[j] = st2.peek();
            st2.push(j);

        }

for(int i = 0; i < len; i++){
    max = Math.max(max , heights[i] * (ns[i] - ps[i] - 1));
}


return max;
    }
}
