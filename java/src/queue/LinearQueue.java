package queue;

public class LinearQueue {

    private int maxSize;
    private int []queueArray;
    private int front;
    private int rear;
    private int nItems;


    public LinearQueue(int x){

        maxSize=x;
        queueArray= new int[maxSize];
        front=0;
        rear=-1;
        nItems=0;
    }

    public void insert(int j){

        if(rear== maxSize-1){
            System.out.println("Queue is Full");
        }else{
            queueArray[++rear]=j;
            nItems++;
            //++rear;
            // queueArray[rear]=j;
        }

    }

    public boolean isFull() {

        //return (rear==maxSize-1);
        if(rear==maxSize-1)
            return true;
        else
            return false;

    }

    public boolean isEmpty() {

        //return (nItems==0);
        if(nItems==0)
            return true;
        else
            return false;
    }

    public int remove(){

        if(nItems==0){
            System.out.println("Queue is Empty");
            return -99;
        } else{
            nItems--;
            return queueArray[front++];
        }

    }

    public int peekFront(){

        if(nItems==0){
            System.out.println("Queue is Empty");
            return -99;
        } else{
            return queueArray[front];
        }

    }
}
