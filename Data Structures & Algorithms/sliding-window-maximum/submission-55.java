class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        ArrayDeque<int[]> dq = new ArrayDeque<>();
int len = nums.length;
int res[] = new int[len - k + 1];

        for(int i = 0; i < len; i++){
int n = nums[i];
while(!dq.isEmpty() && i - dq.getFirst()[0] >= k) dq.removeFirst();

while(!dq.isEmpty() && dq.getLast()[1] < n) dq.removeLast();
dq.addLast(new int[] {i , n});

if(i + 1 >= k){
    res[i + 1 - k] = dq.getFirst()[1];
}
}

return res;
    }
}
