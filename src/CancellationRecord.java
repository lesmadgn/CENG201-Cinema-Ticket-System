public class CancellationRecord {
    // iptal edilen bilete ait bilgiler:
    private int ticketId;
    private String customerName;
    private long cancellationTime; // timestamp (zaman damgasi)
    // yeni iptal kaydi icin constructor
    public CancellationRecord(int ticketId, String customerName, long cancellationTime){
        this.ticketId = ticketId;
        this.customerName = customerName;
        this.cancellationTime = cancellationTime;
    }
    // getter metotlari

    public int getTicketId() {
        return ticketId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public long getCancellationTime() {
        return cancellationTime;
    }
    // kaydi konsola yazdirmak icin toString'i override ediyoruz
    @Override
    public String toString(){
        return "CancellationRecord [Ticket ID: " + ticketId +  " | Customer: "+ customerName + " | Cancellation Time: "+ cancellationTime+"]";

    }
}
