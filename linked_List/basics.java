package linked_List;
class node{
    int data;
    node next;

    //constructor
    node(int data){
        this.data= data;
        this.next=null;
    }
}

class Head{
    node head;
}

public class basics{
public static void main(String[] args) {
    //seperated nodes
    node n1=new node(10);
    node n2 = new node(20);
    node n3 = new node (30);

    //nodes connected
    n1.next=n2;
    n2.next=n3;

    //head
    Head h1= new Head();
    h1.head=n1;
    System.out.println("head of the linked list " + h1.head.data);

    //add new nodes data at the begining.
    node newnode = new node(5);
    newnode.next = h1.head;
    h1.head=newnode;

    //output
    System.out.println("adding node at the beginning " +h1.head.data);

    //add node at the end
    node temp = h1.head;
    while(temp.next != null){
        temp =  temp.next;
    }

    temp.next = new node(40);
    System.out.println("add element at the end " +temp.next.data);
    System.out.println("  ");

    //linekd list traversal
    node temmp = h1.head;
    while(temmp != null){
        System.out.println(temmp.data);
        temmp = temmp.next;
    }
    //deletion at the beginning
    h1.head=h1.head.next;
    System.out.println( "updated head " + h1.head.data);

    node temppp = h1.head;
    while (temppp.next.next != null) {
        temppp = temppp.next;
    }
    temppp.next = null;

    System.out.println("After deletion at end:");

    node current = h1.head;

    while (current != null) {
        System.out.println(current.data);
        current = current.next;


    //insertion at specific position
    }
}
}