public class SeatRequest {
    // Koltuk talebine ait temel bilgiler
    private int customerId;   // Koltuk talep eden musterinin ID'si
    private String movieName; // Talep edilen filmin adi
    private long requestTime; // Talebin olusturuldugu zaman damgasi (timestamp)

    // Yeni bir koltuk talebi olusturan yapici metot (Constructor)
    public SeatRequest(int customerId, String movieName, long requestTime) {
        this.customerId = customerId;
        this.movieName = movieName;
        this.requestTime = requestTime;
    }

    // Diger siniflarin bilgilere erisebilmesi icin Getter metotlari
    public int getCustomerId() {
        return customerId;
    }

    public String getMovieName() {
        return movieName;
    }

    public long getRequestTime() {
        return requestTime;
    }

    // Nesneyi konsola duzgun bir formatta yazdirmak icin toString metodunu eziyoruz
    @Override
    public String toString() {
        return "SeatRequest [Customer ID: " + customerId
                + " | Movie: " + movieName
                + " | Request Time: " + requestTime + "]";
    }
}
