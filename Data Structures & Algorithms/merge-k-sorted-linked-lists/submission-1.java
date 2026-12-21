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
        PriorityQueue<ListNode> q = new PriorityQueue<>((a,b) -> a.val - b.val);

        for(ListNode list : lists){
            while(list != null){
                q.offer(list);
                list = list.next;
            }
        }

        ListNode ret = new ListNode();
        ListNode cur = ret;
        while(!q.isEmpty()){
            ListNode newNode = q.poll();
            cur.next = newNode;
            cur = cur.next;
        }

        return ret.next;
    }
}
