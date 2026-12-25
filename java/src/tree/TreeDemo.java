package tree;

public class TreeDemo {

    public static void main(String[] args) {

        BinarySearchTree tree = new BinarySearchTree();

        tree.insert(149, "Anusha");
        tree.insert(167, "Kosala");
        tree.insert(47, "Dinusha");
        tree.insert(66, "Mihiri");
        tree.insert(159, "Jayani");
        tree.insert(118, "Nimal");
        tree.insert(195, "Nishantha");
        tree.insert(34, "Ayodya");
        tree.insert(105, "Bimali");
        tree.insert(133, "Sampath");

        System.out.println("Inorder");
        tree.traverseInOrder();

        System.out.println("\nPreorder");
        tree.traversePreOrder();

        System.out.println("\nPostorder");
        tree.traversePostOrder();

        System.out.println("\nFind 133 (iterative)");
        tree.find(133);

        System.out.println("\nFind 105 (recursive)");
        tree.findRecursively(105);

        System.out.println("\nFind 1");
        tree.find(1);

        tree.deleteAll();
    }
}
