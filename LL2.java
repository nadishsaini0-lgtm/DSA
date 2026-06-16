class LL2{
    Node head;
     class Node{
        int data;
        Node next;
     }
//add
    public void add(int data) {
        Node newNode = new Node();
        newNode.data = data;
        if (head == null) {
            head = newNode;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
    }
 // reverseiterate
    public void reverseIterate(){

        if(head==null|| head.next==null){
            return;
        }
      Node prenode=head;
      Node currnode=head.next;
      while(currnode!=null){
         Node nextnode=currnode.next;
         currnode.next=prenode;

         prenode=currnode;
         currnode=nextnode;
      }
      head.next=null;
      head=prenode;

    }

// reverse recursive
    public Node reverseRecursive(Node head){
        if(head==null || head.next==null){
            return head;
        }
        Node newhead=reverseRecursive(head.next);
        head.next.next=head;
        head.next=null;
        return newhead;
      
    }
//print list
    public void print(){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data + "--> ");
            temp = temp.next;
        }
        System.out.println("null");
    }
//main function
    public static void main(String args[]){
       LL2 list=new LL2();
       list.add(1);
       list.add(2);
       list.add(3);
       list.add(4);
       list.add(5);
       list.print();
       list.reverseIterate();                       // iterative 
       list.print();
       list.head=list.reverseRecursive(list.head);   //recursive
       list.print();
    }
}