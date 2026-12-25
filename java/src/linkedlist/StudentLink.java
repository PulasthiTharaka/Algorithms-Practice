package linkedlist;

public class StudentLink {

    public String name;
    public double average;
    public StudentLink next;

    public StudentLink(String name, double average) {
        super();
        this.name = name;
        this.average = average;
        this.next = null;
    }

    public void displayData() {
        System.out.println(name + "  " + average);
    }
}