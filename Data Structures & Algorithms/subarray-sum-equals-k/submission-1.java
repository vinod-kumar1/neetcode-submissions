class Solution {
    public int subarraySum(int[] nums, int k) {
  HashMap<Integer, Integer> map = new HashMap<>();
int count = 0;

  map.put(0 , 1);

int cur = 0;

  for(int n : nums){
cur += n;

int d = cur - k;

if(map.containsKey(d)) {
    count += map.get(d);
}

if(!map.containsKey(cur)) map.put(cur , 0);

map.put(cur, map.get(cur) + 1);
  
}

return count;
    }
}