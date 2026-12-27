public class TicketList {
    private static class Node { // listenin her bir dugumunu temsil eden ic ice sinif
        Ticket data;
        Node next;
        Node (Ticket data){
            this.data = data;
            this.next = null; // yeni dugum baslangicta null'i isaret eder
        }
    }
    private Node head; // listenin ilk dugumu
    private Node tail; // listenin son dugumu
    private int size; // listede kac adet bilet oldugunu tutar

    public TicketList(){ // constructor
        this.head = null;
        this.tail = null;
        this.size = 0;
    }
    public void addTicket(Ticket t){
        Node newNode = new Node(t); // ticket i yeni bir dugumun icine koyuyoruz
        if( head == null){
            head = newNode;
            tail = newNode;
        }else{ // liste bos degilse mevcut son dugumun next2ini yeni dugume bagla
            tail.next = newNode;
            tail = newNode; // yeni tail son eklenen dugum oldu
        }
        size++;
    }
    public boolean removeTicket(int id){
        // 1. liste bos ise
        if(head == null){
            return false;
        }
        // 2. silinen dugum head ise
        if ( head.data.getTicketId() == id){
            head = head.next; // head'i sonraki dugume kaydırıyoruz
            if(head == null){
                tail=null; // eger listedeki tek eleman silindiyse tail'i de sıfırlıyoruz
            }
            size--;
            return true;
        }
    // 3. silinecek node ortada veya sondaysa
    Node current = head;
    while ( current.next != null){
        if (current.next.data.getTicketId() == id){
            // silinecek dugum tail ise tail'i bir geri cekiyoruz
            if( current.next == tail){
                tail = current;
            }
            // aradaki dugumu atlayip bir sonrakine baglayarak onu listeden cikariyoruz
            current.next = current.next.next;
            size--;
            return true;
        }
        current = current.next; // bir sonraki dugume ilerle
    }
    return false; // tum liste gezildi ancak bu id de bilet bulunamadi
}
// verilen Id'ye sahip bileti arar
public Ticket findTicket(int id){
        Node current = head;
        while (current != null){
            if (current.data.getTicketId()==id){
                return current.data; // bilet bulundu listeyi geri dondur
            }
            current=current.next; // bulunamadıysa sonraki dugume gec
        }
        return null; // bilet bulunamadı
    }
    // listedeki tum biletleri sırasıyla konsola yazdirir
    public void printList(){
        if ( head != null){
            System.out.println("No active ticket reservations.");
            return;
        }
        Node current = head;
        while (current != null){
            System.out.println(current.data);
            current = current.next;
        }
    }
    //listedeki toplam bilet sayisini doner
    public int getSize(){
        return size;
    }
    // listedeki butun biletleri siralamak icin standart bir Ticket dizisine aktarir
    public Ticket[] toArray(){
        Ticket[] array = new Ticket[size];
        Node current = head;
        int index = 0;
        while (current != null){
            array[index] = current.data;
            index++;
            current = current.next;
        }
        return array;
    }
}
