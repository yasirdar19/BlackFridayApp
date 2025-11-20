import java.util.ArrayList;
import java.util.List;

public class BlackFridayDeals {

    private List<Customer> subscribedCustomers;

    public BlackFridayDeals() {
        subscribedCustomers = new ArrayList<>();
    }

    // Subscribe a customer to deal notifications
    public void subscribe(Customer customer) {
        subscribedCustomers.add(customer);
    }

    // Unsubscribe a customer
    public void unsubscribe(Customer customer) {
        subscribedCustomers.remove(customer);
    }

    // Notify all subscribed customers about a new deal
    public void notifyCustomers(String deal) {
        System.out.println();
        System.out.println("Notifying customers about a deal:");
        if (subscribedCustomers.isEmpty()) {
            System.out.println("No customers are subscribed to receive notifications.");
            return;
        }

        for (Customer c : subscribedCustomers) {
            c.receiveNotification(deal);
        }
    }

    // Helper method to check if a customer is subscribed (for the test case)
    public boolean isSubscribed(Customer customer) {
        return subscribedCustomers.contains(customer);
    }
}
