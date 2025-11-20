// Represents a customer who can receive deal notifications
public class Customer {

    private String name;

    public Customer(String name) {
        this.name = name;
    }

    // Returns the customer's name
    public String getName() {
        return name;
    }

    // Called when a new deal is announced
    public void receiveNotification(String deal) {
        System.out.println("Dear " + name + ", New deal available! " + deal);
    }
}
