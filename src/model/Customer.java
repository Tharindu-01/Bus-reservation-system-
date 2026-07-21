package model;

public class Customer extends User {
    private String phone;
    private String destination;

    public Customer(int id, String name, String email) {
        super(id, name, email);
        this.phone = "";
        this.destination = "";
    }

    public Customer(int id, String name, String email, String phone, String destination) {
        super(id, name, email);
        this.phone = phone;
        this.destination = destination;
    }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }

    @Override
    public String getRole() {
        return "CUSTOMER";
    }
}