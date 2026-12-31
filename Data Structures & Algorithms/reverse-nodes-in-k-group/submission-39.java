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
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode res = new ListNode(-1);
        ListNode tail = res;
        ListNode cur = head;

        while(cur != null){
          ListNode tempStart = cur, tempEnd = tempStart;

          for(int i = 1; i < k && tempEnd != null; i++) tempEnd = tempEnd.next;
          if(tempEnd == null) {
            tail.next = tempStart;
            return res.next;
          }

ListNode next = tempEnd.next;
tempEnd.next = null;
reverseNode(tempStart);
tail.next = tempEnd;
tail = tempStart;
cur = next;
        }

        return res.next;
    }

public void reverseNode(ListNode node){
    ListNode head = null;

    while(node != null){
        ListNode next = node.next;
        node.next = head;
        head = node;
        node = next;
    }
}

}
