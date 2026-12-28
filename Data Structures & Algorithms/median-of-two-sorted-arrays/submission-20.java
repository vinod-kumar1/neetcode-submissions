class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if(nums1.length > nums2.length){
            int temp[] = nums1;
            nums1 = nums2;
            nums2 = temp;
        }
        int len1 = nums1.length , len2 = nums2.length;
        int half = (len1 + len2 + 1) / 2;
    
    int l = 0, r = len1;
    
    while(l <= r){
        int m1 = l + ((r - l) / 2);
        int m2 = half - m1;

        int Aleft = m1 - 1 >= 0 ? nums1[m1 - 1] : Integer.MIN_VALUE;
        int Aright = m1 < len1 ? nums1[m1] : Integer.MAX_VALUE;
        int Bleft = m2 - 1 >= 0 ? nums2[m2 - 1] : Integer.MIN_VALUE;
        int Bright = m2  < len2 ? nums2[m2 ] : Integer.MAX_VALUE;
    
    if(Aleft <= Bright && Bleft <= Aright){
        if((len1 + len2) % 2 != 0) return 1.0 * Math.max(Aleft , Bleft);
        return (Math.max(Aleft , Bleft) + Math.min(Aright , Bright)) / 2.0;
    }
    else if(Aleft > Bright) r = m1 - 1;
    else l = m1 + 1;
    }

    return -1;
    }
}
