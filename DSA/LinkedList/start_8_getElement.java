package LinkedList;
class sll1{
    Node head;
    Node tail;
    int size;
    void getElemnet(int ind)
    {
        Node temp = head;
        if(ind<0 || ind>size)
        {
            System.out.println("invalid index");
            return;
        }
        for(int i = 0; i<ind-1; i++)
        {
            temp = temp.next;
        }
        System.out.println(temp.val);
    }
    void insert(int val)
    {
        Node temp = new Node(val);
        if(tail == null){
            head = tail = temp;
        }else{
            tail.next = temp;
            tail = temp;
        }
        size++;
    }

}
public class start_8_getElement {
    public static void main(String[] args) {
        sll1 l = new sll1();
        l.insert(10);
        l.insert(20);
        l.insert(30);
        l.insert(40);
        l.insert(50);
        l.getElemnet(1);
        l.getElemnet(3);

    }
}
