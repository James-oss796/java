package Java.ADTs;

//create a node class
class Node{
    int data;
    Node next;

    Node(int data){
        this.data=data;
        this.next=null;
    }
}

//create a linked list
class SLinkedList{
    //needs a head
    Node head;
    SLinkedList(){
        head=null;
    }

  void insertAtStart(int value){
        Node newNode= new Node(value);
        newNode.next=head;
        head=newNode;
    }                       

    void printList(){
        Node current = head;

        while(current!=null){
            System.out.print(current.data + "->");
            current=current.next;
        }
        System.out.println("null");
    }

    void insertAtEnd(int value){
        Node newNode=new Node(value);
        if(head==null){
            head=newNode;
            return;
        }

        Node current=head;
        while(current.next != null){
            current=current.next;
        }
        current.next=newNode;
    }

    void deleteFromStart(){
        if(head==null){
            System.out.println("List empty");
            return;
        }
        head=head.next;
    }

    void deleteByValue(int value){
        if(head==null){
            return;
        }
        if(head.data==value){
            head=head.next;
            return;
        }

        Node current=head;
        while(current.next !=null && current.data != value){
            current = current.next;
        }

        if(current.next != null){
            current.next = current.next.next;
        }
    }
}


public class linkedList {
    public static void main(String[] args) {
        SLinkedList list = new SLinkedList();

        list.insertAtEnd(30);
        list.insertAtEnd(40);
        list.insertAtEnd(50);
        
        list.printList();
    }
}
