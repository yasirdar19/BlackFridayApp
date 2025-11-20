import java.util.ArrayList;
import java.util.List;

public class Category extends ProductComponent {

    private List<ProductComponent> components = new ArrayList<>();

    public Category(String name) {
        super(name);
    }

    @Override
    public void add(ProductComponent component) {
        components.add(component);
    }

    @Override
    public double getPrice() {
        double total = 0;
        for (ProductComponent component : components) {
            total += component.getPrice();
        }
        return total;
    }

    @Override
    public void display(String indent) {
        System.out.println(indent + "Category: " + getName());
        for (ProductComponent component : components) {
            component.display(indent + "    ");
        }
    }
}
