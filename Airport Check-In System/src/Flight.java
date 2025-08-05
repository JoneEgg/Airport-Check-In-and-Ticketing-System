import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Flight {
    private String flightNum;
    private String terminal;
    private double price;
    private LocalDateTime departure;
    private LocalDateTime arrival;
    private List<Airline> airlines;

    public Flight(String flightNum, String terminal, double price, LocalDateTime departure, LocalDateTime arrival) {
        this.flightNum = flightNum;
        this.terminal = terminal;
        this.price = price;
        this.departure = departure;
        this.arrival = arrival;
        this.airlines = new ArrayList<>();
    }

    public void addAirline(Airline airline) {
        airlines.add(airline);
    }

    public List<Airline> getAirlines() {
        return airlines;
    }

    public String getFlightNum() {
        return flightNum;
    }

    public String getTerminal() {
        return terminal;
    }

    public double getPrice() {
        return price;
    }

    public LocalDateTime getDeparture() {
        return departure;
    }

    public LocalDateTime getArrival() {
        return arrival;
    }

    public void setFlightNum(String flightNum) {
        this.flightNum = flightNum;
    }

    public void setTerminal(String terminal) {
        this.terminal = terminal;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setDeparture(LocalDateTime departure) {
        this.departure = departure;
    }

    public void setArrival(LocalDateTime arrival) {
        this.arrival = arrival;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        StringBuilder airlineList = new StringBuilder();
        for (Airline airline : airlines) {
            airlineList.append("\n  - ").append(airline);
        }

        return "Flight Number: " + flightNum +
               "\nTerminal: " + terminal +
               "\nPrice: Php" + price +
               "\nDeparture: " + departure.format(formatter) +
               "\nArrival: " + arrival.format(formatter) +
               "\nAirlines: " + (airlines.isEmpty() ? "None" : airlineList.toString());
    }
}
