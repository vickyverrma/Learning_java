package LinkedList;
class sll{ //user defined data structure
    Node head;
    Node tail;
    int size;
    void insertAtend(int val)
    {
        Node temp = new Node(val);
        if(head == null)
        {
            head = tail = temp;
        }
        else {
            tail.next = temp;
            tail = temp;
        }
        size++;
    }
    void displaythell()
    {
        Node temp = head;
        while (temp!=null) {
            System.out.print(temp.val + " ");
            temp = temp.next;

        }
        System.out.println();
    }
    void insertAtfirst(int val)
    {
        Node temp = new Node(val);
        if(head == null)
        {
            head = tail = temp;
        }else{
            temp.next = head;
            head = temp;
        }
        size++;
    }
    void displaysize()
    {
        System.out.println("the size if LL is " + size);
    }
}
public class start_6_implementation {
    public static void main(String[] args) {
        sll l = new sll();
        l.insertAtend(12);
        l.insertAtend(13);
        l.insertAtend(14);
        l.insertAtend(15);
        l.insertAtend(126);
        l.insertAtfirst(56);
        l.insertAtfirst(59);
        l.insertAtfirst(54);
        l.displaythell();
        l.displaysize();
    }
}
