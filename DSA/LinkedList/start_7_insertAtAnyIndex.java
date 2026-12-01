package LinkedList;
class Sll{
    ListNode head;
    ListNode tail;
    int size;
    void insertAtFirst(int val)
    {
        ListNode temp = new ListNode(val);
        if(head == null)
        {
            head = tail = temp;
        }
        else{
            temp.next = head;
            head = temp;
        }
        size++;
    }
    void display(){
        ListNode temp = head;
        while(temp!=null)
        {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
        System.out.println();
    }
    void addAtLast(int val)
    {
        ListNode temp = new ListNode(val);
        if(head == null)// means linkedList is empty.
        {
            head = tail = temp;
        }
        else{
            tail.next = temp;
            tail = temp;
        }
        size++;
    }
    void addAtanyIndex(int position, int val)
    {
        ListNode temp = new ListNode(val);
        ListNode x = head;
        if(position < 0 || position > size)
        {
            System.out.println("Cannt add");
            return;
        }else if(position == 0){
            insertAtFirst(val);
            size++;
            return;
        }
        else if(position == size)
        {
            addAtLast(val);
            return;
        }
        else {
            for(int i = 0; i<position-1; i++)
            {
                x = x.next;
            }
            temp.next = x.next;
            x.next = temp;
            size++;
        }

    }
}
public class start_7_insertAtAnyIndex {
    public static void main(String[] args) {
        Sll ll = new Sll();
        ll.insertAtFirst(12);
        ll.insertAtFirst(13);
        ll.insertAtFirst(14);
        ll.insertAtFirst(15);
        ll.addAtLast(22);
        ll.addAtanyIndex(0,100);
        ll.display();
    }
}
