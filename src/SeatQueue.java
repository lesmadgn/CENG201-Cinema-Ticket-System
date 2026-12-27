public class SeatQueue {
    // kuyruktaki her bir elemanı tutacak node class'ı
    private static class Node {
        SeatRequest data;
        Node next;
        Node(SeatRequest data){
            this.data = data;
            this.next = null;
        }
    }
    private Node front; // kuyrugun en onu (dequeue buradan yapilir)
    private Node rear; // kuyrugun en arkasi ( enqueue buradan yapilir)
    private int count; // kuyrukta bekleyen istek sayisi
    // bos kuyruk olusturan constructor
    public SeatQueue(){
        this.front = null;
        this.rear = null;
        this.count = 0;
    }
    // kuyrugun sonuna yeni koltuk talebi ekler (LIFO) - O(1)
    public void enqueue(SeatRequest request){
        Node newNode = new Node(request);
        if ( rear == null ){
            // kuyruk bos ise yeni node hem rear hem front olur
            front = newNode;
            rear = newNode;
        } else {
            // kuyruk bos degil ise mevcut son dugumun arkasina baglar ve rear'i gunceller
            rear.next =  newNode;
            rear = newNode;
        }
        count++;
    }
    // kuyrugun en basindaki ilk talebi cikarir ve dondurur (LIFO) - O(1)
    public SeatRequest dequeue(){
     // kuyruk bos ise cikarilacak istek yoktur
     if (front == null){
         return null;
     }
     // en bastaki veriyi kaybetmeden once bir degiskene atiyoruz
        SeatRequest removedRequest = front.data;
     // front isaretcisini bir sonraki dugume kaydirarak ilk dugumu kuyruktan dusuruyoruz
        front = front.next;
        // eger sona kalan eleman da ciktiysa kuyruk bosalmis demektir, rear da null yapilir
        if ( front == null){
            rear = null;
        }
        count--;
        return removedRequest;
    }
    // kuyruktaki guncel istek sayisini dondurur O(1)
    public int size(){
        return count;
    }
    // task-4 icin yardimci bosluk kontrolu
    public boolean isEmpty(){
        return front == null;
    }
    // kuyrukta bekleyen talepleri bastan sona yazdirir O(1)
    public void printQueue(){
        if ( front == null){
            System.out.println("The seat waiting queue is empty.");
            return;
        }
        Node current = front;
        while ( current != null){
            System.out.println(current.data);
            current = current.next;
        }
    }
}
