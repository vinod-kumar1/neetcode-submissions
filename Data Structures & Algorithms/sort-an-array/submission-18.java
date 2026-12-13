class Solution {
    public int[] sortArray(int[] nums) {
     trav(nums , 0, nums.length - 1);
     return nums;   
    }

public void trav(int[] A, int l, int r){
    if(l >= r) return;

   int m =  ((r + l) / 2);
    trav(A , l , m);
    trav(A , m + 1 , r);
    trav2(l, r, m , A);
}

public void trav2(int l, int r, int m, int[] A){
    int ll = l, rr = m + 1;
    ArrayList<Integer> temp = new ArrayList<>();

    while(ll <= m && rr <= r){
     if(A[ll] <= A[rr]) temp.add(A[ll++]);
     else temp.add(A[rr++]);
    }

while(ll <= m) temp.add(A[ll++]);    
while(rr <= r) temp.add(A[rr++]);    

for(int i = l ; i <= r; i++){
    A[i] = temp.get(i - l);
}

}

}