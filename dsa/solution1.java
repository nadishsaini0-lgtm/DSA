package dsa;

public class solution1{
    
    public static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
        }

        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }
    
    public ListNode remove(ListNode head, int n) {
        if (head == null || n <= 0) {
            return head;
        }

        ListNode dummy = new ListNode(0, head);
        ListNode first = dummy;
        for (int i = 0; i <= n; i++) {
            if (first == null) {
                return head;
            }
            first = first.next;
        }

        ListNode second = dummy;
        while (first != null) {
            first = first.next;
            second = second.next;
        }

        if (second.next != null) {
            second.next = second.next.next;
        }

        return dummy.next;
    }
}