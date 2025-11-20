public class BlackFridayApp {

    public static void main(String[] args) {

        // Create products
        Product laptop = new Product("Laptop", 799.99);
        Product smartphone = new Product("Smartphone", 499.99);
        Product headphones = new Product("Headphones", 99.99);
        Product jacket = new Product("Jacket", 59.99);
        Product pants = new Product("Pants", 39.99);
        Product caps = new Product("Caps", 29.99);

        // Create categories
        Category electronics = new Category("Electronics");
        Category clothing = new Category("Clothing");


        // Add products to categories
        electronics.add(laptop);
        electronics.add(smartphone);
        electronics.add(headphones);

        clothing.add(jacket);
        clothing.add(pants);
        clothing.add(caps);

        Category blackFridayDeals = new Category("Black Friday Deals");
        blackFridayDeals.add(electronics);
        blackFridayDeals.add(clothing);

        // Display the full catalog
        System.out.println("Product Catalog:");
        blackFridayDeals.display("");



        // Create the BlackFridayDeals subject
        BlackFridayDeals deals = new BlackFridayDeals();

        // Create customers
        Customer jayson = new Customer("Jayson");
        Customer yasir = new Customer("Yasir");
        Customer hasan = new Customer("hasan");
        Customer ali = new Customer("Ali");// not subscribed


        // Subscribe only Jayson and Yasir
        deals.subscribe(jayson);
        deals.subscribe(yasir);
        deals.subscribe(hasan);

        String dealMessage = "Huge discounts on Electronics!";

        // Notify subscribed customers
        deals.notifyCustomers(dealMessage);

        // Show that Ali is not subscribed
        if (!deals.isSubscribed(ali)) {
            System.out.println("Customer " + ali.getName()
                    + " is not subscribed to deal notifications.");
        }
    }
}
