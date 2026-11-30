package LinkedList;
class listnode1{
    int data;
    listnode1 next;
    listnode1(int data)
    {
        this.data=data;
    }
}
public class restart {
    public static void print(listnode1 head)
    {
        listnode1 temp = head;
        while (temp!=null)
        {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }
    public static void main(String[] args) {
        listnode1 a = new listnode1(10);
        listnode1 b = new listnode1(20);
        listnode1 c = new listnode1(30);
        listnode1 d = new listnode1(40);
        listnode1 e = new listnode1(50);
//        System.out.println(a.data);
//        linking stage
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        print(c);

    }
}
