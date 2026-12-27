class Solution {
    public int shipWithinDays(int[] weights, int days) {
     int l = weights[0], r = weights[0];   
    for(int n : weights){
        r += n;
        l = Math.max(l , n);
    }

    int res = 0;

        while(l <= r){
            int m = l + ((r - l) / 2);

            if(isValid(weights , days , m)){
                r = m - 1;
                res = m;
            }
            else l = m + 1;
        }

return res;
    }

public boolean isValid(int[] A , int max, int size){
    int days = 0;
int cur= 0;

    for(int n : A){
        if(cur + n > size){
            days++;
            cur = 0;
        }
         cur += n;
    }

if(cur > 0) days++;

return days <= max;
}

}