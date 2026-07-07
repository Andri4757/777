package model;

public class Patient {
    private int id;
    private String name;
    private String reason;

    public Patient(int id, String name, String reason) {
        this.id = id;
        this.name = name;
        this.reason = reason;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getReason() { return reason; }

    @Override
    public String toString() {
        return "Patient{id=" + id + ", name='" + name + "', reason='" + reason + "'}";
    }
}
