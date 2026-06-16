package dsaSeparate;

public class reverseLL {
    static Node head;

    static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
            this.next=null;
        }

    }

    //add
    public void add(int data){
        Node newNode=new Node(data);
        if (head==null){
            head=newNode;
            return;
        }
        Node curr=head;
        while (curr.next!=null){
            curr=curr.next;

        }
        curr.next=newNode;
        

    }

    // print 
    public void print(){
        if (head==null){
            System.out.print("the list is empty");
            return;
        }
        Node curr=head;
        while (curr!=null){
            System.out.print(curr.data+"-->");
            curr=curr.next;
        }
        System.out.println("null");
    }
    
    //iterative
    public void reverseIterate(){
       if (head==null|| head.next==null){
        System.out.println("list is empty");
        return;
       }
       
       Node pre=head;
       Node curr=head.next;
       while(curr!=null){
        Node Next=curr.next;
          curr.next=pre;
          pre=curr;
          curr=Next;
          
       }
       head.next=null;
       head=pre;
       
    } 

    // recursive 

    public Node  reverseRecursive(Node head){
        if (head==null || head.next==null){
            return head;
        }
        Node newHead=reverseRecursive(head.next);
        head.next.next=head;
        head.next=null;
        return newHead;
    }
    public static void main(String args[]){
        reverseLL list=new reverseLL();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.print();
        list.reverseIterate();
        list.print();
       list.head= list.reverseRecursive(list.head);
       list.print();
    }
    
}
