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
      PriorityQueue<ListNode> pq = new PriorityQueue<>((a,b) -> Integer.compare(a.val , b.val));

      for(ListNode node : lists) {
        if(node == null) continue;
        pq.offer(node);
      }

      ListNode res = new ListNode(-1);
      ListNode tail = res;

      while(!pq.isEmpty()){
        ListNode temp = pq.poll();
        ListNode next = temp.next;
        temp.next = null;
        tail.next = temp;
        tail = temp;
        if(next != null) pq.offer(next);
      }


return res.next;
    }
}
