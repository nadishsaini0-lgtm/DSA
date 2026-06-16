package dsaSeparate;
public class RemoveDuplicates{
    static Node head;
    static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
            this.next=null;
        }

    }   
// add
    public void  add(int data){
        Node newNode=new Node(data);
        if (head==null){
            head=newNode;
            return;
        } 
            Node currNode=head;
            while(currNode.next!=null){
                currNode=currNode.next;
            }
            currNode.next=newNode;
        
        }
//print 
    public void print(){
        if(head==null){
            System.out.print("null");
            return;
        }
        Node currNode=head;
        while(currNode!=null){
            System.out.print(currNode.data+"-->");
            currNode=currNode.next;
        }
        System.out.println("null");
    }
// remove duplicates
public void removeDuplicates(){
    if (head==null){
      System.out.println("list is empty");
      return;  
    }
   
  Node current=head;
  while (current.next!=null) {
    if (current.data==current.next.data){
       current.next=current.next.next;
    }
    else{
        current=current.next;
    }
  }   

}

public static void main(){
    RemoveDuplicates list=new RemoveDuplicates();
    list.add(1);
    list.add(1);
    list.add(2);
    list.add(2);
    list.add(2);
    list.add(3);
    list.add(3);
    list.print();
    list.removeDuplicates();
    list.print();
}

}