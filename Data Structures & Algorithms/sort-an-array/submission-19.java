class Solution {
    public int[] sortArray(int[] nums) {
        int[] temp = new int[nums.length];

        trav(nums, temp, 0, nums.length - 1);

        return nums;
    }

    public void trav(int[] A, int[] temp, int l, int r) {
        if (l >= r) return;

        int m = l + (r - l) / 2;

        trav(A, temp, l, m);
        trav(A, temp, m + 1, r);

        trav2(l, r, m, A, temp);
    }

    public void trav2(int l, int r, int m, int[] A, int[] temp) {
        int ll = l;
        int rr = m + 1;
        int k = l;

        while (ll <= m && rr <= r) {
            if (A[ll] <= A[rr]) {
                temp[k++] = A[ll++];
            } else {
                temp[k++] = A[rr++];
            }
        }

        while (ll <= m) {
            temp[k++] = A[ll++];
        }

        while (rr <= r) {
            temp[k++] = A[rr++];
        }

        for (int i = l; i <= r; i++) {
            A[i] = temp[i];
        }
    }
}