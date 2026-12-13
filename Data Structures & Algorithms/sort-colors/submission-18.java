class Solution {
    public void sortColors(int[] nums) {
     int l = 0, r = nums.length - 1;

     for(int i = 0; i <= r ; i++){
        int n = nums[i];

        if(n == 0){
            int temp = nums[l];
            nums[l] = 0;
            nums[i] = temp;
            l++;
        }
      else if(n == 2){
            int temp = nums[r];
            nums[r] = n;
            nums[i] = temp;
            r--;
            if(nums[i] != 1) i--;            
        }
     }   
    }
}