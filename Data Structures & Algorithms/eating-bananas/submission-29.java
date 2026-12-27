class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int l = 1, r = Arrays.stream(piles).max().getAsInt();
int res = 0;

        while(l <= r){
            int m = l + ((r - l) / 2);

            if(isValid(piles , h , m)){
                r = m - 1;
                res = m;
            }
            else l = m + 1;
        }

return res;
    }

public boolean isValid(int[] A , int h, int m){
    int res = 0;

    for(int n : A){
res += Math.ceil(n / (1.0 * m));
    }

return res <= h;
}

}
