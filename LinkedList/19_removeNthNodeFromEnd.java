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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode temp = head;
        int len = 0;
      // find the length of the likedlist
        while (temp != null) {
            len ++;
            temp = temp.next;
        }
      // if we have to remove the head then point the head to next node
        if (len == n){
            return head.next;
        }
      // reach the node before the one to delete
        temp = head;
        for (int i=1; i<len-n; i++){
            temp = temp.next;
        }
      // skip the required node
        temp.next = temp.next.next;
        return head;
    }

}
