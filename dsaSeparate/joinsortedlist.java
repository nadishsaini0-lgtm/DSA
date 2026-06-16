package dsaSeparate;
class joinsortedlist{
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


    //merge
    public Node jsl(Node l1,Node l2){
        if (l1==null){
            return l2;
        }
        if(l2==null )
        if (l1.data<=l2.data){
            l1.next=jsl(l1.next,l2);
            return l1;
        }else{
            l2.next=jsl(l1,l2.next);
            return l2;
        }
    }

    public static void main(String args[]) {
        joinsortedlist list1=new joinsortedlist();
        joinsortedlist list2=new joinsortedlist();
        joinsortedlist list=new joinsortedlist();
        
        System.out.println(list.jsl( node list1, node list2));
        
         

    }
}




