package stack;

public class CharStack {

    private int maxSize;
    private char[] stackArray;
    private int top;

    public CharStack(int m) {

        maxSize=m;
        stackArray=new char [maxSize];
        top=-1;

    }

    public void push(char j) {

        if(top==maxSize-1) {
            System.out.println("Stack is Full");
        }else {
            stackArray[++top]=j;
            //top++
            //stackArray[top]=j;
        }
    }

    public char pop() {
        if(top==-1) {

            System.out.println("Stack is Empty");
            return '*';

        }else
            return stackArray[top--];
        // return stackArray[top];
        //top--

    }

    public char peek() {
        if(top==-1){

            System.out.println("Stack is Empty");
            return '*';

        }else
            return stackArray[top];
    }

    public boolean isFull() {

        //return (top==maxSize-1);
        if(top==maxSize-1)
            return true;
        else
            return false;

    }

    public boolean isEmpty() {

        //return (top==-1);
        if(top==-1)
            return true;
        else
            return false;
    }
}
