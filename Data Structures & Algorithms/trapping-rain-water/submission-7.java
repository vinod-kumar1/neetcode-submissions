class Solution {
    public int trap(int[] height) {
        int len = height.length;

        int[] ml = new int[len];
        int[] mr = new int[len];
    ml[0] = 0;
    mr[len - 1] = 0;
    int l = height[0] , r = height[len - 1];

for(int i = 1; i < len ; i++){
    ml[i] = l;
    l = Math.max(l , height[i]);

}
for(int i = len - 2; i >= 0 ; i--){
    mr[i] = r;
    r = Math.max(r , height[i]);
}

int total = 0;
for(int i = 0; i < len; i++){

    int hg = Math.min(ml[i] , mr[i]);
  if(hg > height[i])  total += ( hg - height[i]);
}    

return total;

    }
}
