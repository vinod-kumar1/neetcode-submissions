class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
int[] cur = new int[] {0, 0, 0};

for(int temp[] : triplets){
    if(isValid(temp , target)) return true;
    if(temp[0] > target[0] || temp[1] > target[1] || temp[2] > target[2]) continue;
cur[0] = Math.max(cur[0] , temp[0]);
cur[1] = Math.max(cur[1] , temp[1]);
cur[2] = Math.max(cur[2] , temp[2]);
if(isValid(cur , target)) return true;
}

return false;
   
    }


public boolean isValid(int[] A , int[] B){
    for(int i = 0; i < A.length; i++){
        if(A[i] != B[i]) return false;
    }
    return true;
}

}
