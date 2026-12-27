/*
  Name       : Esma Gül Doğan
  Student ID : 240444002
 */
import java.util.Scanner;

public class Main{
    public static void main (String[] args){
        runTask1();
        System.out.println();
        runTask2();
        runTask3();
        System.out.println();
        runTask4();

        // interaktif menu secenegi
        Scanner scanner = new Scanner(System.in);
        System.out.println("\nInteraktif Sinema Yonetim Menusunu Acmak Ister Misiniz? (E/H): ");
        String answer = scanner.nextLine().trim();

        if (answer.equalsIgnoreCase("E")){
            runInteractiveMenu(scanner);
        } else {
            System.out.println("Program sonlandirildi.");
        }
        scanner.close();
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
        System.out.println("\n--- Baslangic Bekleme Kuyrugu (Toplam: "+ seatQueue.size()+")---");
        seatQueue.printQueue();
        // step2: ilk 3 talebi sirasiyla isleme alma (dequeue)
        System.out.println("\n--- Ilk 3 Talep Isleniyor (Dequeue - FIFO) ---");
        for (int i = 1; i<=3; i++){
            SeatRequest processed = seatQueue.dequeue();
            System.out.println(i + ". islenen talep -> " + processed);
        }
        // step3: kalan kuyrugu ve guncel boyutu yazdirma
        System.out.println("\n--- Kalan Bekleme Kuyrugu (Toplam: "+ seatQueue.size()+ ")---");
        seatQueue.printQueue();
    }
    public static void runTask3(){
        System.out.println("==========================================");
        System.out.println("TASK 3: CANCELLED TICKET STACK TEST");
        System.out.println("==========================================");
        CancellationStack cancellationStack = new CancellationStack();
        long baseTime = System.currentTimeMillis();
        // step1: yigine 5 adet iptal kaydi ekleme (push)
        cancellationStack.push(new CancellationRecord(601, "Hilal Yelekçi", baseTime+1000));
        cancellationStack.push(new CancellationRecord(602, "Sueda Uluca", baseTime+2000));
        cancellationStack.push(new CancellationRecord(603, "Miraç Fırat", baseTime+3000));
        cancellationStack.push(new CancellationRecord(604, "Efe Şan", baseTime+4000));
        cancellationStack.push(new CancellationRecord(605, "Lidya Pınar", baseTime+5000));
        System.out.println("\n--- Baslangic Iptal Yigini ( En Guncel En Ustte) ---");
        cancellationStack.printStack();
        // en son iptal edilen kayda silmeden bakma (peek)
        System.out.println("\nEn son iptal kaydi (peek) -> "+cancellationStack.peek());
        // step2: En ustteki 2 iptal kaydini isleme alma / cikarma (pop - LIFO)
        for ( int i = 1; i <= 2; i++){
            CancellationRecord processed = cancellationStack.pop();
            System.out.println(i + ". cikarilan kayit -> "+ processed);
        }
        // step3: Kalan yigini yazdirma
        System.out.println("\n--- Kalan Iptal Yigini (Toplam: "+ cancellationStack.getSize()+ ")---");
        cancellationStack.printStack();
    }
    public static void runTask4(){
        System.out.println("==========================================");
        System.out.println("TASK 4: INTEGRATED CINEMA MANAGEMENT SYSTEM ");
        System.out.println("==========================================");
        CinemaSystem cinema = new CinemaSystem();
        long baseTime = System.currentTimeMillis();

        // step1: sisteme 10 tane bilet ekleme
        cinema.addTicket(new Ticket(401, "Nilsu Yıldız", "Dune", "B04" , "18:00"));
        cinema.addTicket(new Ticket(402, "Esma Gül Doğan", "Demon Slayer", "A01" , "14:00"));
        cinema.addTicket(new Ticket(403, "Samet Durgun", "Demon Slayer", "A02" , "14:00"));
        cinema.addTicket(new Ticket(404, "Ilke Deniz Karakas", "Jujutsu Kaisen", "B05" , "12:30"));
        cinema.addTicket(new Ticket(405, "Belinay Doğan", "Interstellar", "C08" , "15:45"));
        cinema.addTicket(new Ticket(406, "Hilal Yelekçi", "Dune", "D03" , "19:30"));
        cinema.addTicket(new Ticket(407, "Sueda Uluca", "Oppenheimer", "C04" , "13:00"));
        cinema.addTicket(new Ticket(408, "Miraç Fırat", "The Batman", "A07" , "12:00"));
        cinema.addTicket(new Ticket(409, "Efe Şan", "Inception", "C03" , "17:30"));
        cinema.addTicket(new Ticket(410, "Lidya Pınar", "Interstellar", "E05" , "21:00"));

        // step2: kuyruga 5 tane koltuk bekleme talebi ekleme
        cinema.addSeatRequest(new SeatRequest(601, "Demon Slayer", baseTime+1000));
        cinema.addSeatRequest(new SeatRequest(602, "Dune", baseTime+2000));
        cinema.addSeatRequest(new SeatRequest(603, "Inception", baseTime+3000));
        cinema.addSeatRequest(new SeatRequest(604, "Interstellar", baseTime+4000));
        cinema.addSeatRequest(new SeatRequest(605, "Jujutsu Kaisen", baseTime+5000));

        // step3: 2 tane iptal kaydi ekleme
        System.out.println("\n--- Iptal islemleri ---");
        cinema.addCancellationRecord(new CancellationRecord(401,"Nilsu Yıldız", baseTime + 6000));
        cinema.addCancellationRecord(new CancellationRecord(407, "Sueda Uluca", baseTime + 7000));

        // step4: bekleme kuyrugundan 4 kisiyi isleme alma
        System.out.println("\n--- Bekleme kuyrugundan 4 musteri isleniyor ---");
        for (int i =0; i<4; i++){
            cinema.proccessWaitingCustomer();
        }

        //step5: sistemin son durumunu yazdirma
        cinema.printSystemState();

        //step6: kalan aktif biletleri seans saatine (showTime) gore siralayip yazdirma
        cinema.sortAndPrintTicketByShowTime();
    }
    // YARATICILIK: kullanicinin sistemi canli test edebilecegi interaktif konsol menusu
    public static void runInteractiveMenu(Scanner scanner){
        CinemaSystem liveCinema = new CinemaSystem();

        // menu bos acilmasin diye 3 ornek biletle baslatiyoruz
        liveCinema.addTicket(new Ticket(801, "Esma Gül Doğan", "Demon Slayer", "A01", "18:30"));
        liveCinema.addTicket(new Ticket(802, "Samet Durgun", "The Batman", "B06", "14:00"));
        liveCinema.addTicket(new Ticket(803, "Nilsu Yıldız", "Interstellar", "C12", "21:30"));
        boolean running = true;
        while (running){
            System.out.println("\n========= CINEMA MANAGEMENT MENU =========");
            System.out.println("1. Yeni Bilet Ekle (Linked List)");
            System.out.println("2. Bekleme Kuyruguna Talep Ekle (Queue)");
            System.out.println("3. Bilet Iptal Et (Stack + List)");
            System.out.println("4. Bekleme Kuyrugundan Musteri Isle (FIFO)");
            System.out.println("5. Biletleri Seans Saatine Gore Sirala (Merge Sort)");
            System.out.println("6. Film Adina Gore Bilet Ara");
            System.out.println("7. Sistem Istatistiklerini Goster (Dashboard)");
            System.out.println("8. Tum Sistem Durumunu Yazdir");
            System.out.println("0. Cikis");
            System.out.print("Seciminiz: ");

            int choice;
            try {
                //nextLine + parseInt kullanarak alt satir kaymasini ve harf giris hatasini onluyoruz
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e){
                System.out.println("Gecersiz giris! Lutfen 0-8 arasi bir sayi giriniz.");
                continue;
            }
            switch (choice){
                case 1:
                    try {
                        System.out.print("Bilet ID (sayi): ");
                        int id = Integer.parseInt(scanner.nextLine().trim());
                        System.out.print("Musteri Adi: ");
                        String name = scanner.nextLine().trim();
                        System.out.print("Film Adi: ");
                        String movie = scanner.nextLine().trim();
                        System.out.print("Koltuk No (orn. D05): ");
                        String seat = scanner.nextLine().trim();
                        System.out.print("Seans Saati (HH:mm, orn. 16:30): ");
                        String time = scanner.nextLine().trim();

                        liveCinema.addTicket(new Ticket(id,name,movie,seat,time));
                        System.out.println("Bilet basariyla eklendi.");
                    } catch (NumberFormatException e){
                        System.out.println("Hata: bilet ID sadece sayi olmalidir.");
                    }
                    break;
                case 2:
                    try{
                        System.out.print("Musteri ID (sayi): ");
                        int customerId = Integer.parseInt(scanner.nextLine().trim());
                        System.out.print("Talep Edilen Film Adi: ");
                        String reqMovie = scanner.nextLine().trim();

                        liveCinema.addSeatRequest(new SeatRequest(customerId, reqMovie, System.currentTimeMillis()));
                        System.out.println("Talep bekleme kuyruguna eklendi.");
                    } catch (NumberFormatException e) {
                        System.out.println("Hata: Musteri ID sadece sayi olmalidir.");
                    }
                    break;
                case 3:
                    try {
                        System.out.println("Iptal edilecek bilet ID: ");
                        int cancelId = Integer.parseInt(scanner.nextLine().trim());
                        System.out.println("Musteri adi: ");
                        String cancelName = scanner.nextLine().trim();
                        liveCinema.addCancellationRecord(
                                new CancellationRecord(cancelId, cancelName, System.currentTimeMillis()));
                    }catch(NumberFormatException e){
                        System.out.println("Hata: bilet ID sadece sayi olmalidir.");
                    }
                    break;
                case 4:
                    liveCinema.proccessWaitingCustomer();
                    break;
                case 5:
                    liveCinema.sortAndPrintTicketByShowTime();
                    break;
                case 6:
                    System.out.println("Aranacak film adi: ");
                    String searchMovie = scanner.nextLine().trim();
                    liveCinema.searchTicketsByMovie(searchMovie);
                    break;
                case 7:
                    liveCinema.printStatistics();
                    break;
                case 8:
                    liveCinema.printSystemState();
                    break;
                case 0:
                    running = false;
                    System.out.println("Menuden cikiliyor. Iyi seyirler!");
                    break;
                default:
                    System.out.println("Lutfen 0-8 arasinda bir secenek giriniz.");
            }

        }

    }
}
