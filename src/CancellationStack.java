public class CancellationStack {
    // stack icindeki her bir elemani tutan node ic sinifi
    private static class Node{
        CancellationRecord data; // dugumun icindeki iptal kaydi
        Node next; // bir alttaki dugumu gosteren baglanti
        Node (CancellationRecord data){
            this.data = data;
            this.next = null;
        }
    }
    private Node top; // en ustteki dugum
    private int size; // toplam iptal sayisi
    // bos stack olusturan constructor
    public CancellationStack(){
        this.top = null;
        this.size = 0;
    }
    // stack'in en ustune iptal kaydi ekler (LIFO) - O(1)
    public void push(CancellationRecord record){
        Node newNode = new Node(record);
        newNode.next = top;
        top = newNode; // yiginin yeni tepesi (top)
        size++;
    }
    // stack'in en ustunden kaydi cikarir ve geri dondurur (LIFO) - O(1)
    public CancellationRecord pop(){
        if (top == null){
            return null;
        }
        // en ustteki veriyi baska degiskene atiyoruz
        CancellationRecord removeRecord = top.data;
        // top isaretcisini bir alttaki dugume kaydirarak ustteki dugumu yigindan cikariyoruz
        top = top.next;
        size--;
        return removeRecord;
    }
    // en ustteki kaydi goruntuler O(1)
    public CancellationRecord peek(){
        if (top==null){
            return null;
        }
        return top.data;
    }
    // task4 icin yardimci metotlar
    public boolean isEmpty(){
        return top == null;
    }
    public int getSize(){
        return size;
    }
    // yigindaki tum iptal kayitlarini ustten alta dogru yazdirir O(n)
    public void printStack(){
        if (top == null){
            System.out.println("No cancellation records in the stack.");
            return;
        }
        Node current = top;
        while (current != null){
            System.out.println(current.data);
            current = current.next;
        }
    }

}
