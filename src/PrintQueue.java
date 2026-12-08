public class PrintQueue {

    private PrintOrder[] orders;
    private int front;
    private int rear;
    private int count;

    private static final int MAX_SIZE = 100;

    public PrintQueue(){
        orders=new PrintOrder[MAX_SIZE];
        front=0;
        rear=-1;
        count=0;
    }

    public boolean isEmpty(){
        return count == 0;
    }

    public boolean isFull(){
        return count == MAX_SIZE;
    }

    public void enqueue(PrintOrder order){
        if (order==null){
            System.out.println("Invalid order.");
        }
        else if (isFull()){
            System.out.println("Printing queue is full.");
        }
        else{
            rear=(rear+1) % MAX_SIZE;
            orders[rear] = order;
            count++;

            System.out.println("Order added to printing queue.");
        }
    }

    public PrintOrder dequeue(){

        if (isEmpty()){
            System.out.println("Printing queue is empty.");
            return null;
        }
        PrintOrder removedOrder=orders[front];
        orders[front]=null;
        front = (front+1)%MAX_SIZE;
        count--;

        return removedOrder;
    }
    public void displayQueue(){
        if(isEmpty()){
            System.out.println("No orders in the printing queue.");
            return;
        }

        System.out.println("\n----PRINTING QUEUE----");

            for (int i=0; i<count; i++){
                int index = (front+i)%MAX_SIZE;

                System.out.println("Order ID:"+ orders[index].getOrderId());
            }
            System.out.println("Total orders:" + count);
        }

        public int getQueueSize(){
            return count;
        }
    
}
