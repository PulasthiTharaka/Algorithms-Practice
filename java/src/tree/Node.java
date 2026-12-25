package tree;

public class Node {
    public int empNo;
    public String name;
    public Node leftChild;
    public Node rightChild;

    public Node(){

    }

    public void displayNode(){

        System.out.println(empNo+" , "+name);
    }
}
