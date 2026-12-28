class Solution {
    public boolean search(int[] nums, int target) {
        int l = 0, r = nums.length - 1;

        while(l <= r){
            int m = l + ((r - l) / 2);
            int n = nums[m];

            if(n == target) return true;
            if(n == nums[l] && n == nums[r]){
                l++;
                r--;
                continue;
            }
            if(nums[l] <= n){
                if(nums[l] <= target && target <= n) r = m - 1;
                else l = m + 1;
            }
            else{
                if(n <= target && target <= nums[r]) l = m + 1;
                else r = m - 1;
            }
        }

return false;
    }
}