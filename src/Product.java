public class Product extends ProductComponent {

    private double price;

    public Product(String name, double price) {
        super(name);
        this.price = price;
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public void add(ProductComponent component) {

    }

    @Override
    public void display(String indent) {
        System.out.println(indent + "Product: " + getName() + ", Price: $" + String.format("%.2f", price));
    }
}
