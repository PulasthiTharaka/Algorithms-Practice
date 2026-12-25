package linkedlist;

public class StudentList {

    private StudentLink first;

    public StudentList(){

        first=null;
    }

    public boolean isEmpty(){

        return (first==null);
    }

    public void insertFirst(String name, double average){

        StudentLink newLink= new StudentLink(name,average);
        newLink.next=first;
        first=newLink;
    }

    public StudentLink deleteFirst(){

        if(first==null){
            return null;
        }
        StudentLink temp=first;
        first=first.next;
        return temp;
    }

    public StudentLink deleteLink(String name){
        StudentLink current=first;
        StudentLink previous=first;

        while (current!=null && !current.name.equals(name)){
            previous=current;
            current=current.next;
        }

        if(current==null){
            return null;
        }

        if(current==first){
            first=first.next;
        }else{
            previous.next=current.next;
        }
        return current;
    }

    public void displayList(){

        StudentLink current=first;

        while(current!=null){

            current.displayData();
            current=current.next;
        }
        System.out.println(" ");
    }
}
