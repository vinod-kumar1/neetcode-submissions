/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
       return divide(lists, 0, lists.length - 1);
    }

    public ListNode divide(ListNode[] A, int l , int r){
        if(l > r) return null;
        if(l == r) return A[l];

        int m = l + ( r - l) / 2;
        ListNode left = divide(A , l , m);
        ListNode right = divide(A , m + 1, r);

        return concur(left , right);
    }

public ListNode concur(ListNode A, ListNode B){
ListNode cur = new ListNode(-1), tail = cur;

while(A != null && B != null){
    if(A.val <= B.val){
     tail.next = A;
     tail = A;
     A = A.next;
    }
    else{
     tail.next = B;
     tail = B;
     B = B.next;
    }
}

if(A != null) tail.next = A;
if(B != null) tail.next = B;


return cur.next;
}

}
