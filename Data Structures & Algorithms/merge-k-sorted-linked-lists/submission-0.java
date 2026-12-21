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
        PriorityQueue<ListNode> minHeap = new PriorityQueue<>((a,b) -> a.val - b.val);
        for(ListNode l : lists){
            minHeap.offer(l);
        }

        ListNode head = new ListNode();
        ListNode cur = head;
        while(!minHeap.isEmpty()){
            ListNode list = minHeap.poll();
            cur.next = list;
            list = list.next;
            if(list != null){
                minHeap.offer(list);
            }
            cur = cur.next;
        }

        return head.next;
    }
}
