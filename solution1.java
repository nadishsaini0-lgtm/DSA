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
    
    public ListNode removenthFromLast (ListNode head, int n) {
        if (head == null || n <= 0) {
            return head;
        }
        int size=0;
        ListNode currnode=head;
        while(currnode!=null){
            currnode=currnode.next;
            size++;
        }
        if(n==size){
            return head.next;
        }
        int indextosearch=size-n;
        currnode=head;
        int i=0;
        while(i<indextosearch){
          currnode=currnode.next;
            i++;
        }
        currnode.next=currnode.next.next;
        return head;
    }
}