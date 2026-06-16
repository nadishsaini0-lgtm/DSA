public class LL{
    Node head;
    private int size=0;
    LL(){
        this.size=0;
    }
    public class Node {
    String data;
    Node next;
    Node(String data){
        this.data=data;
        this.next=null;
        size++;
    }
}
// addFirst
 public void addFirst(String data){
    Node newnode=new Node(data);
    if(head==null){
        head=newnode;
        
        return;
    }
        newnode.next=head;
        head=newnode;
  }
    

 // addLast
  public void addLast(String data){
    Node newnode=new Node(data);
    if(head==null){
        head=newnode;
        
        return;
    }
    Node currnode=head;
    while(currnode.next!=null){
        currnode=currnode.next;

    }
    currnode.next=newnode;
  }
  // print 

  public void print(){
    Node currnode=head;
    while(currnode!=null){
        System.out.print(currnode.data+"-->");
        currnode=currnode.next;
    }
    System.out.println("null");
  }



  //removeFirst
  public void removeFirst(){
    if (head==null){
       System.out.println("The list is empty");
    }
       head=head.next;
       size--;

  }
  
  //removelast
  public void removeLast(){
    if (head==null){
       System.out.println("The list is empty");
       return;
    }
    size--;
    if (head.next==null){
        head=null;
        return;
    }
    Node secondnode=head;
    Node lastnode=head.next;
    while(lastnode.next!=null){
       lastnode=lastnode.next;
       secondnode=secondnode.next;
    }
       secondnode.next=null;
  }
  
  public int getsize(){
    return size;
  }
public static void main(String args[]){
   LL list=new LL();
   list.addFirst("a");
   list.addFirst("is");
   list.addFirst("this");
   list.print();
   list.addLast("list");
   list.print();
   list.removeFirst();
   list.removeLast();
   list.print();
  System.out.println(list.getsize()); 
}
}