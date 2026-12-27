public class CinemaSystem {
    // daha once sifirdan yazdigimiz 3 veri yapisini birlestiriyoruz
    private TicketList ticketList;
    private SeatQueue seatQueue;
    private CancellationStack cancellationStack;
    // bekleme kuyrugundan bilete donusen musterilere otomatik olarak ID ve koltuk vermek icin sayaclar
    private int autoTicketId = 500;
    private int autoSeatNo = 1;
    // sistemi baslatan constructor
    public CinemaSystem(){
        this.ticketList = new TicketList();
        this.seatQueue = new SeatQueue();
        this.cancellationStack = new CancellationStack();
    }
    // 1- sisteme yeni bilet ekler (linked list)
    public void addTicket (Ticket ticket){
        ticketList.addTicket(ticket);
    }
    public void addSeatRequest(SeatRequest request){
        seatQueue.enqueue(request);
    }
    // 3- iptal kaydi ekler (stack - LIFO)
    public void addCancellationRecord(CancellationRecord record){
        cancellationStack.push(record);
        // veri yapilari arasi etkilesim: iptal edilen bşlet aktif listede varsa cikarilir
        boolean removed = ticketList.removeTicket(record.getTicketId());
        if (removed){
            System.out.println("Ticket ID "+ record.getTicketId()+ " aktif listeden cikarildi ve iptal yiginina eklendi.");
        }
    }
    // 4- kuyrujta ilk bekleyen musteriyi isler (Queue -> linked list etkilesimi)
    public void proccessWaitingCustomer(){
        SeatRequest request = seatQueue.dequeue();
        if (request == null){
            System.out.println("Bekleme kuyrugunda islenecek musteri yok.");
            return;
        }
        // kuyruktan cikan musteriye yeni bilet oluşturup aktif bilet listesine ekliyoruz
        String assignedSeat = "W" + autoSeatNo;
        autoSeatNo++;
        Ticket newTicket = new Ticket( autoTicketId++, "Customer#"+ request.getCustomerId(), request.getMovieName(), assignedSeat, "19:30");
        ticketList.addTicket(newTicket);
        System.out.println("Bekleyen musteri islendi ve bilet atandi -> "+ newTicket);
    }
    // 5- sistemin tum bilesenlerinin guncel halini ekrana yazdirir
    public void printSystemState(){
        System.out.println("\n--- AKTIF BILET LISTESI (Linked List) ---");
        ticketList.printList();
        System.out.println("\n--- BEKLEME KUYRUGU (Queue - Kalan: "+ seatQueue.size()+ ") ---");
        seatQueue.printQueue();
        System.out.println("\n--- IPTAL KAYITLARI (Stack - LIFO) ---");
        cancellationStack.printStack();
    }
    // 6- aktif biletleri seans saatine (show time) gore Merge Sort ile siralar ve yazdirir
    public void sortAndPrintTicketByShowTime() {
        Ticket[] tickets = ticketList.toArray();
        if (tickets.length == 0) {
            System.out.println("Siralanacak aktif bilet yok.");
            return;
        }
        // merge sort
        mergeSort(tickets, 0, tickets.length - 1);
        System.out.println("\n--- SEANS SAATİNE (showTime) GORE SIRALI BILETLER (Merge Sort) ---");
        for (int i = 0; i < tickets.length; i++) {
            System.out.println(tickets[i]);
        }
    }
        // merge sort: diziyi surekli ortadan ikiye boler (divide) ve sirali sekilde birlestirir (conquer)
        private  void mergeSort(Ticket[] arr, int left, int right){
            if (left >= right){
                return; // tek eleman kaldiginda bolme durur (base case)
            }
            int mid = left + (right - left)/2;
            mergeSort(arr, left, mid); // sol yariyi sirala
            mergeSort(arr, mid+1, right); // sag yariyi sirala
            merge(arr, left, mid, right); // iki sirali yariyi birlestir
        }
        // iki sirali alt diziyi showTime degerine gore karsilastirarak birlestirir
    private void merge(Ticket[] arr, int left, int mid, int right){
        int n1 = mid - left + 1;
        int n2 = right - mid;
        // gecici sol ve sag diziler olusturulur
        Ticket[] leftArr = new Ticket[n1];
        Ticket[] rightArr = new Ticket[n2];
        for (int i = 0; i<n1; i++ ){
            leftArr[i] = arr[left + i];
        }
        for (int j = 0; j<n2; j++){
            rightArr[j] = arr[mid + 1 + j];
        }
        int i = 0;
        int j = 0;
        int k = left;

        // kucuk olan seans saatini ana diziye sirayla yerlestir
        while (i < n1 && j < n2) {
            // compareTo <= 0 kullanimi ayni saatteki biletlerin sirasini korur (stable sort)
            if (leftArr[i].getShowTime().compareTo(rightArr[j].getShowTime()) <= 0) {
                arr[k] = leftArr[i];
                i++;
            } else {
                arr[k] = rightArr[j];
                j++;
            }
            k++;
        }

        // sol dizide kalan eleman varsa ekle
        while (i < n1) {
            arr[k] = leftArr[i];
            i++;
            k++;
        }

        // sag dizide kalan eleman varsa ekle
        while (j < n2) {
            arr[k] = rightArr[j];
            j++;
            k++;
        }

    }
    // YARATICILIK 1: film adina gore biletleri filtreler
    public void searchTicketsByMovie(String movieName){
        Ticket[] tickets = ticketList.toArray();
        int matchCount =0;

        System.out.println(("\n--- '" + movieName + "' FILMI ICIN AKTIF BILETLER ---"));
        for (int i = 0; i< tickets.length; i++){
            if (tickets[i].getMovieName().equalsIgnoreCase(movieName)){
                System.out.println(tickets[i]);
                matchCount++;
            }
        }
        if (matchCount == 0){
            System.out.println("Bu film icin aktif bilet bulunamadi.");
        } else {
            System.out.println("Toplam bulunan bilet: " + matchCount);
        }
    }
    // YARATICILIK 2: sistemin anlik ozet istatistik panelini (dashboard) yazdirir
    public void printStatistics(){
        Ticket[] activeTickets = ticketList.toArray();
        CancellationRecord lastCancelled = cancellationStack.peek();

        System.out.println("\n==========================================");
        System.out.println("       CINEMA SYSTEM DASHBOARD  ");
        System.out.println("==========================================");
        System.out.println("Aktif Bilet Sayisi      : " + activeTickets.length);
        System.out.println("Bekleme kuyrugu Sayisi  : " + seatQueue.size());
        System.out.println("Iptal Edilen Biletler   : " + cancellationStack.getSize());

        if (lastCancelled != null){
            System.out.println("Son Iptal Kaydi (peek)  : Ticket #" + lastCancelled.getTicketId() + " (" + lastCancelled.getCustomerName() + ")");
        } else {
            System.out.println("Son Iptal Kaydi (peek)  : Yok ");
        }
        System.out.println("==========================================");
    }
}
