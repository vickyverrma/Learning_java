package LinkedList;
class sll2{
    Node head;
    Node tail;
    int size;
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
    void delete(int index)
    {
        if(index <= 0 || index >size)
        {
            System.out.println("NO valid index");
            return;
        }
        size--;
        if(index==1)
        {
            head = head.next;
            return;
        }
        Node temp = head;
        for(int i = 1; i<=index-2; i++)
        {
            temp = temp.next;
        }
        if(temp.next == tail) tail = temp;
        temp.next = temp.next.next;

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
public class start_9_deletion {
    public static void main(String[] args) {

        sll2 l1 = new sll2();
        l1.insert(10);//0
        l1.insert(20);//1
        l1.insert(30);//3
        l1.insert(40);//4
        l1.insert(50);//5
        l1.insert(60);//6
        l1.insert(70);//7
        l1.insert(80);//8

        l1.display();
        l1.delete(8);
        l1.delete(7);
        l1.delete(6);
        l1.display();
        System.out.println(l1.tail.val);

    }
}
