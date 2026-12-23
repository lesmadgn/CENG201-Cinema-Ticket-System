public class Main{
    public static void main (String[] args){
        runTask1();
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
}
