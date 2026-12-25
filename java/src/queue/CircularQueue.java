package queue;

public class CircularQueue {

    private int maxSize;
    private int []queueArray;
    private int front;
    private int rear;
    private int nItems;

    public CircularQueue(int x){

        maxSize=x;
        queueArray= new int[maxSize];
        front=0;
        rear=-1;
        nItems=0;
    }

    public void insert(int j){

        if(!isFull()) {
            if (rear == maxSize - 1) {
                rear=-1;
            }
            queueArray[++rear]=j;
            nItems++;

        }else{
            System.out.println("Queue is Full");
        }
    }

    public boolean isFull() {

        // rear wraps around, so the item count decides when the queue is full
        return (nItems==maxSize);

    }

    public boolean isEmpty() {

        //return (nItems==0);
        if(nItems==0)
            return true;
        else
            return false;
    }

    public int remove(){

        if(!isEmpty()) {
              nItems--;
              int temp=queueArray[front++];
              if(front==maxSize){
                  front=0;
              }
                  return temp;

        }else{
            System.out.println("Queue is Empty");
            return 0;
        }

    }

    public int peekFront(){

        if(!isEmpty()) {
            int temp=queueArray[front];
            return temp;
        }else{
            System.out.println("Queue is Empty");
            return 0;
        }

    }

}
