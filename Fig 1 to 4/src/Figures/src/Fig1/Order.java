package Fig1;

import java.util.ArrayList;
import java.util.List;

    public class Order {
        private TaxCalculator taxCalculator = new TaxCalculator();
        private List<LineItem> lineItems;
        private String country, state, city;

        public Order(List<LineItem> lineItems, String country, String state, String city) {
            this.lineItems = lineItems;
            this.country = country;
            this.state = state;
            this.city = city;
        }

        public double getOrderTotal() {
            double total = 0.0;
            for (LineItem item : lineItems) {
                double subtotal = item.getPrice() * item.getQuantity();
                double rate = taxCalculator.getTaxRate(country, state, item.getProduct());
                total += subtotal * (1.0 + rate);
            }
            return total;
        }

    }

