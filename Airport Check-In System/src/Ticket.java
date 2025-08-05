import java.time.LocalDateTime;

public class Ticket {
    private LocalDateTime dateMade;
    private String ticketNum;

    public Ticket(LocalDateTime dateMade, String ticketNum) {
        this.dateMade = dateMade;
        this.ticketNum = ticketNum;
    }

    public String getDetails() {
        return ticketNum + "\n" + "[" + dateMade + "] ";
    }

    @Override
    public String toString() {
        return getDetails();
    }
}

