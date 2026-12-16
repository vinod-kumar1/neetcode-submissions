class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
 int len = speed.length;
 Stack<Double> st = new Stack<>();
 int[][] temp = new int[len][2];

for(int i =0; i < len; i++) temp[i] = new int[] {position[i] , speed[i]};
Arrays.sort(temp , (b,a) -> Integer.compare(a[0] , b[0]));

for(int cur[] : temp){
 int d = target - cur[0] , s = cur[1];
 double t = d / (double) s;

if(st.isEmpty() || t > st.peek()) st.push(t);

}

return st.size();
    }
}
