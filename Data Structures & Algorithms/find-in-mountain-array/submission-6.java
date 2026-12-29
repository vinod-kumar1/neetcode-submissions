/**
 * // This is MountainArray's API interface.
 * // You should not implement it, or speculate about its implementation
 * interface MountainArray {
 *     public int get(int index) {}
 *     public int length() {}
 * }
 */

class Solution {
    public int findInMountainArray(int target, MountainArray mountainArr) {
        int l = 0, r = mountainArr.length() - 1, res = Integer.MAX_VALUE;
int len = mountainArr.length();

int mid = -1;

while(l <= r){
    int m = l + (( r - l) / 2);
    int n = mountainArr.get(m);

if((m - 1 >=0 && n > mountainArr.get(m - 1)) && (m + 1 < len &&  n > mountainArr.get(m + 1))) {
        mid = m;
        break;
    }
else if((m - 1 >= 0 && n > mountainArr.get(m - 1)) || (m + 1 < len && n < mountainArr.get(m + 1))) l = m + 1;
    else r = m - 1;
}

l = 0; r = mid;

while(l <= r){
    int m = l + ((r - l) / 2);
    if(mountainArr.get(m) == target) return m;
    else if(target < mountainArr.get(m)) r = m - 1;
    else l = m + 1; 
}

l = mid; r = len - 1;

while(l <= r){

int m = l + ((r - l) / 2);
int n = mountainArr.get(m);

if(n == target) return m;
else if(target < n) l = m + 1;
else r = m - 1;
}

return -1;    
    }
}