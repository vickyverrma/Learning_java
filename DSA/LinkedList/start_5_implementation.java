package LinkedList;
class SLL{ //use defined data structure
    Node head;
    Node tail;
    void addAtLast(int val)
    {
        Node temp = new Node(val);
        if(head == null)
        {
            head = temp;
            tail = temp;
        }
        else {
          tail.next = temp;
          tail = temp;

        }
    }
    void addAtFirst(int val)
    {
        Node temp = new Node(val);
        if(head == null) head = tail = temp;
        else{
            temp.next = head;
            head = temp;
        }

    }
    void display(){
        Node temp = head;
        while(temp!=null)
        {
            System.out.print(temp.val + " ");
            temp = temp.next;

        }
        System.out.println();
    }

}
public class start_5_implementation {
    public static void main(String[] args) {
        SLL list = new SLL();
        list.addAtLast(10);
        list.addAtLast(20);
        list.addAtLast(30);
        list.addAtLast(40);
        list.addAtFirst(4);
        list.addAtLast(50);
        list.addAtFirst(4);
        list.display();


    }
}
