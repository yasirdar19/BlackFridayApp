public abstract class ProductComponent {

    protected String name;

    public ProductComponent(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract double getPrice();
    public abstract void add(ProductComponent component);
    public abstract void display(String indent);
}
