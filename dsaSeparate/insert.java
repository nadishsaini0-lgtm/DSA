package dsaSeparate;

public class insert {
   static  Node head;

    static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
            this.next=null;
        }
    }

    // insert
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


    //remove 

    public void  remove(){
        if(head==null ){
           System.out.println("The list is empty");
           return;
        }
          if(head.next==null){
            head=null;
            return;
          }
        
         Node preNode=head;
         Node currNode=head.next;
         
        
        while(currNode.next!=null){
            currNode=currNode.next;
            preNode=preNode.next;
        }
          preNode.next=null;
          
        
    }

    //removeByValue
    public void removeByValue(int data){
        if(head==null){
            System.out.println("The list is empty");
            return;
        }
        if (head.data==data){
            head = head.next;
            return;
        }
        
        Node preNode = head;
        Node currNode = head.next;
        while(currNode != null){
            if(currNode.data == data){
                preNode.next = currNode.next;
                return;
            }
            preNode = currNode;
            currNode = currNode.next;
        }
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

    public static void main(String args[]) {
        insert list=new insert();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        list.print();
        list.removeByValue(4);
        list.print();


    }
}


