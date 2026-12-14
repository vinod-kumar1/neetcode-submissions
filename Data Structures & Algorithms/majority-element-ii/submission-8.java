class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n1 = 0, n2 = 0, c1 = 0, c2 = 0;

        for(int n : nums){
            if(c1 == 0 && n != n2){
                n1 = n;
                c1 = 1;
            }
            else if(c2 == 0 && n != n1){
                n2 = n;
                c2 = 1;
            }
            else if(n == n1) c1++;
            else if(n == n2) c2++;
            else {
                c1--;
                c2--;
            }

        }

c1 = 0; c2= 0;

for(int n : nums){
    if(n == n1) c1++;
    if(n == n2) c2++;
}
ArrayList<Integer> res = new ArrayList<>();
int len = nums.length;

if(c1 > ( len / (1.0 *3))) res.add(n1);
if(c2 > ( len / (1.0* 3))) res.add(n2);


return res;
    }
}