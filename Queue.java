public class Queue {
    static class queue{
        static int arry[];
         static int size;
         static int rear=-1;
         queue(int n){
            arry=new int[n];
             this.size=n;
         }
         public static  boolean isEmpty(){
            return rear==-1;
         }

         //add
         public static void add(int data){
              if (rear==size-1){
                System.out.println("Queue is full");
                return;
              }
              rear++;
              arry[rear]=data; 
         }

         //remove 
         public static int remove(){
            if(isEmpty()){
                System.out.println("queue is empty");
                return -1;
            }
            int front=arry[0];
            for (int i=0;i<rear;i++){
                arry[i]=arry[i+1];
            }
            rear--;
            return front;
         }
         // peek
         public static int peek(){
             if (isEmpty()){
                System.out.println("queue is empty");
                return -1;
             }
             return arry[0];
         }

    }
    public static void main(String args[]){
        queue q=new queue(5);
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        while(!q.isEmpty()){
          System.out.println( q.peek());
          q.remove();
        }
    }
}
 