public class LLQueue {
    static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    static class  queue{
        static Node head=null;
        static Node tail=null;
         
        public static boolean isEmpty(){
            return head==null && tail==null;  
        }

        // add
        static void add(int  data){
            Node newnode=new Node(data);
            if (tail==null){
                tail=head=newnode;
                return;
            }
            tail.next=newnode;
            tail=newnode;
        }

        //remove
        static int remove(){
            if (isEmpty()){
                System.out.println("queue is empty");
                return -1;
            }
            int front=head.data;
            if (head==tail){
                tail=null;
            }
             head= head.next;
            return front;
        }

        //peek
        static int peek(){
            if (isEmpty()){
                System.out.println("queue is empty");
                return -1;
            }
            return head.data;
        }
    }
    public static void main(String arge[]){
        queue q=new queue();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        q.add(6);
        while(!q.isEmpty()){
            System.out.println(q.peek());
            q.remove();
        }
    }
    
    
}
