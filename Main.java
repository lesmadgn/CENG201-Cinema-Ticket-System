import org.w3c.dom.ls.LSOutput;

public class Main{
    public static void main (String[] args){
        runTask1();
        System.out.println();
        runTask2();
    }
    public static void runTask1(){
        System.out.println("==========================================");
        System.out.println("TASK 1: TICKET RESERVATION LIST TEST");
        System.out.println("==========================================");
        TicketList ticketList = new TicketList();
        //1. listeye 5 adet bilet ekleme
        ticketList.addTicket(new Ticket(101, "Esma Gül Doğan", "Demon Slayer", "A12" , "15:30"));
        ticketList.addTicket(new Ticket(102, "Samet Durgun", "Demon Slayer", "A13" , "15:30"));
        ticketList.addTicket(new Ticket(103, "Nilsu Yıldız", "Dune", "B09" , "18:30"));
        ticketList.addTicket(new Ticket(104, "İlke Deniz Karakaş", "Jujutsu Kaisen", "C16" , "14:30"));
        ticketList.addTicket(new Ticket(105, "Belinay Doğan", "Interstellar", "D08" , "12:00"));
        System.out.println("\n--- Baslangic Bilet Listesi (5 Bilet Eklendi) ---");
        ticketList.printList();
        //2. Id'ye gore 1 bile silme
        int silinecekId = 103;
        boolean silindiMi = ticketList.removeTicket(silinecekId);
        System.out.println("\n--- Bilet Silme Islemi (ID: " + silinecekId + ") ---");
        if (silindiMi) {
            System.out.println("Ticket ID " + silinecekId + " basariyla silindi.");
        } else {
            System.out.println("Ticket ID " + silinecekId + " bulunamadi.");
        }

        // 3. ID'ye gore 1 bilet arama
        int aranacakId = 102;
        Ticket bulunanBilet = ticketList.findTicket(aranacakId);
        System.out.println("\n--- Bilet Arama Islemi (ID: " + aranacakId + ") ---");
        if (bulunanBilet != null) {
            System.out.println("Bilet bulundu -> " + bulunanBilet);
        } else {
            System.out.println("Ticket ID " + aranacakId + " sistemde yok.");
        }

        // 4. Listenin son halini yazdirma
        System.out.println("\n--- Guncel Bilet Listesi (Toplam: " + ticketList.getSize() + ") ---");
        ticketList.printList();
    }
    public static void runTask2(){
        System.out.println("==========================================");
        System.out.println("TASK 2: SEAT WAITING QUEUE TEST");
        System.out.println("==========================================");
        SeatQueue seatQueue = new SeatQueue();
        // gercekci ve birbirinden farkli zaman damgalari (long) uretmek icin taban zaman
        long baseTime = System.currentTimeMillis();
        // step1: kuyruga 8 adet koltuk talebi ekleme (enqueue)
        seatQueue.enqueue(new SeatRequest(701, "Uptown Girls", baseTime + 1000));
        seatQueue.enqueue(new SeatRequest(702, "Dune", baseTime + 2000));
        seatQueue.enqueue(new SeatRequest(703, "Obsession", baseTime + 3000));
        seatQueue.enqueue(new SeatRequest(704, "Inside Out", baseTime + 4000));
        seatQueue.enqueue(new SeatRequest(705, "Interstellar", baseTime + 5000));
        seatQueue.enqueue(new SeatRequest(706, "Demon Slayer", baseTime + 6000));
        seatQueue.enqueue(new SeatRequest(707, "Dune", baseTime + 7000));
        seatQueue.enqueue(new SeatRequest(708, "Jujutsu Kaisen", baseTime + 8000));
        System.out.println("\n--- Baslabgic Bekleme Kuyrugu (Toplam: "+ seatQueue.size()+")---");
        seatQueue.printQueue();
        // step2: ilk 3 talebi sirasiyla isleme alma (dequeue)
        System.out.println("\n--- Ilk 3 Talep Isleniyor (Dequeue - LIFO) ---");
        for (int i = 1; i<=3; i++){
            SeatRequest processed = seatQueue.dequeue();
            System.out.println(i + ". islenen talep -> " + processed);
        }
        // step3: kalan kuyrugu ve guncel boyutu yazdirma
        System.out.println("\n--- Kalan Bekleme Kuyrugu (Toplam: "+ seatQueue.size()+ ")---");
        seatQueue.printQueue();
    }
}
