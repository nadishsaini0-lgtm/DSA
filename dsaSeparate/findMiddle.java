package dsaSeparate;

public class findMiddle {
   static  Node head;
     
    static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
            this.next=null;
        }


    }

    public void add(int data){
        Node newnode=new Node(data);
        if (head==null){
            head=newnode;
            return;
        }
        Node currnode=head;
        while(currnode.next!=null){
            currnode=currnode.next;
        }
        currnode.next=newnode;
    }

    public void print(){
        if(head==null){
            System.out.println("list is empty");
            return;
        }
        Node currnode=head;
        while(currnode!=null){
            System.out.print(currnode.data+"-->");
            currnode=currnode.next;
        }
        System.out.println("null");
    }

    public Node FindMiddle(Node head){
        Node slow=head;
        Node fast=head;
        while(fast!=null && fast.next!=null && fast.next.next!=null){
            fast=fast.next.next;
            slow=slow.next;
        }
        return slow;
    }

    public static void main(String[] args){
       findMiddle l=new findMiddle();
       l.add(1);
       l.add(2);
       l.add(3);
       l.add(4);
       l.add(5);
       l.print();
       l.FindMiddle(head);

        
        

    }
}
