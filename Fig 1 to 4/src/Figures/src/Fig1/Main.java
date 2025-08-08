package Fig1;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<LineItem> items = new ArrayList<>();
        items.add(new LineItem("Book", 10.0, 2));
        items.add(new LineItem("Toy", 15.0, 1));

        Order order = new Order(items, "US", "CA", "San Jose");
        System.out.printf("Order total = %.2f%n", order.getOrderTotal());
    }
}
