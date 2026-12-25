package linkedlist;

public class LinkedListDemo {

    public static void main(String[] args) {

        LinkList numbers = new LinkList();
        numbers.insertFirst(12);
        numbers.insertFirst(22);
        numbers.insertFirst(32);
        numbers.insertFirst(42);
        numbers.insertFirst(62);

        System.out.println("Original list");
        numbers.displayList();

        System.out.println("After inserting 52 behind 42");
        numbers.insertAfter(42, 52);
        numbers.displayList();

        System.out.println("Contains 12: " + numbers.find(12));

        while (!numbers.isEmpty()) {
            System.out.print("Deleted ");
            numbers.deleteFirst().displayLink();
        }

        StudentList students = new StudentList();
        students.insertFirst("Nipuna", 53.5);
        students.insertFirst("Arvinda", 78.0);
        students.insertFirst("Prashani", 69.5);

        System.out.println("\nStudents");
        students.displayList();

        System.out.println("After deleting Arvinda");
        students.deleteLink("Arvinda");
        students.displayList();
    }
}
