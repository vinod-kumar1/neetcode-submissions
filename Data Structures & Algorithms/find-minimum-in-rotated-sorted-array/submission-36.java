class Solution {
    public int findMin(int[] nums) {
        int l = 0, r = nums.length - 1;
int res = nums[0];

        while(l <= r){
if(nums[l] < nums[r]) return Math.min(res , nums[l]);

int m = l + ((r - l )/ 2);

int n = nums[m];

res = Math.min(n , res);

if(nums[l] <= n) l = m + 1;
else r = m - 1;

        }
    
    return res;

    }
}
