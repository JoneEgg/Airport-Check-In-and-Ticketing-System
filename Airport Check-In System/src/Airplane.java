public class Airplane {
    private String airline;
    private String code; // e.g., "PAL", "Cebu"
    private int capacity;

    public Airplane(String name, String code, int capacity) {
        this.airline = airline;
        this.code = code;
        this.capacity = capacity;
    }

    public String getAirline() {
        return airline;
    }

    public String getCode() {
        return code;
    }

    public int getCapacity() {
        return capacity;
    }

    @Override
    public String toString() {
        return airline + " (" + code + ")";
    }
}
