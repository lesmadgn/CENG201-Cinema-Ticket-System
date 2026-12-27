public class Ticket {
    // encapsulation icin private degiskenler
    private int ticketId;
    private String customerName;
    private String movieName;
    private String seatNumber;
    private String showTime;
    // constructor
    public Ticket ( int ticketId, String customerName, String movieName, String seatNumber, String showTime){
        this.ticketId = ticketId;
        this.customerName = customerName;
        this.movieName= movieName;
        this.seatNumber = seatNumber;
        this.showTime = showTime;
    }
    // getter metotları
    public int getTicketId(){
        return ticketId;
    }
    public String getCustomerName() {
        return customerName;
    }
    public String getMovieName() {
        return movieName;
    }
    public String getSeatNumber() {
        return seatNumber;
    }
    public String getShowTime() {
        return showTime;
    }
    @Override
    public String toString(){
        return "Ticket Id: " + ticketId +" | Customer: " + customerName + " | Movie: " + movieName + " | Seat: " +  seatNumber + " | Show Time: " + showTime;
    }
}
