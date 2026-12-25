package tree;
public class BinarySearchTree {

    private Node root;

    public BinarySearchTree(){
        root=null;
    }
    public Node find(int key){
        Node current=root;

        while(current!=null && current.empNo!=key){

            if(key<current.empNo){
                current=current.leftChild;
            }else {
                current=current.rightChild;
            }
        }

        if(current==null){
            System.out.println("Value is not in the tree");
            return null;
        }
        System.out.println(current.name);
        return current;
    }

    private Node findRecursive(Node localRoot,int emp){

        if(localRoot==null){
            System.out.println("Value is not in the tree");
            return null;
        }else if(localRoot.empNo==emp){
            System.out.println(localRoot.name);
            return localRoot;
        }else if(emp<localRoot.empNo){
            return findRecursive(localRoot.leftChild,emp);
        }else{
            return findRecursive(localRoot.rightChild,emp);
        }
    }

    public Node findRecursively(int eno){
        return findRecursive(root,eno);
    }


    public void insert(int eNum, String Name){
        Node newNode= new Node();
        newNode.name=Name;
        newNode.empNo=eNum;

        if(root==null){
            root=newNode;
        }else{
            Node current=root;
            Node previous;

            while (true){
                previous=current;

                if(eNum<current.empNo){

                    current=current.leftChild;
                    if(current==null){
                        previous.leftChild=newNode;
                        return;
                    }
                }else{
                    current=current.rightChild;
                    if(current==null) {
                        previous.rightChild = newNode;
                        return;
                    }
                }
            }
        }
    }

    private void inOrder(Node localRoot){

        if(localRoot!=null){
            inOrder(localRoot.leftChild);
            localRoot.displayNode();
            inOrder(localRoot.rightChild);
        }
    }

    public void traverseInOrder(){
        inOrder(root);
    }

    private void preOrder(Node localRoot){

        if(localRoot!=null){
            localRoot.displayNode();
            preOrder(localRoot.leftChild);
            preOrder(localRoot.rightChild);
        }
    }

    public void traversePreOrder(){
        preOrder(root);
    }

    private void postOrder(Node localRoot){

        if(localRoot!=null){

            postOrder(localRoot.leftChild);
            postOrder(localRoot.rightChild);
            localRoot.displayNode();
        }
    }

    public void traversePostOrder(){
        postOrder(root);
    }

    public void deleteAll(){
        root=null;
    }
}
