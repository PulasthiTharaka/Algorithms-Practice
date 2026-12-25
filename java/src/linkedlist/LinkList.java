package linkedlist;

public class LinkList {

    private Link first;

    public LinkList(){

        first=null;
    }

    public boolean isEmpty(){

        return (first==null);
    }

    public void displayList(){

        Link current=first;

        while(current!=null){

            current.displayLink();
            current=current.next;
        }
        System.out.println(" ");
    }

    public boolean find(int id){

        Link current=first;
        while(current!=null){

            if(current.iData==id){
                return true;
            }else{
                current=current.next;
            }
        }
        System.out.println(id +" is not in this list");
        return false;
    }

    public void insertFirst(int id){

        Link newLink= new Link(id);
        newLink.next=first;
        first=newLink;
    }

    public void insertAfter(int key,int id){

        Link newLink= new Link(id);

        Link current=first;

        while(current!=null){

            if(current.iData==key){
                newLink.next=current.next;
                current.next=newLink;
                return;
            }else{
                current=current.next;
            }
        }
    }

    public Link deleteFirst(){

        if(first==null){
            return null;
        }
        Link temp=first;
        first=first.next;
        return temp;
    }
}
