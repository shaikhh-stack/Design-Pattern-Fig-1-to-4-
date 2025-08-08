package Fig1;
public class TaxCalculator {
        public double getTaxRate(String country, String state, String product) {
            if (country == null) return 0.0;
            if ("US".equalsIgnoreCase(country)) return getUSTax(state);
            if ("EU".equalsIgnoreCase(country)) return getEUTax();
            if ("CN".equalsIgnoreCase(country)) return getChineseTax(product);
            return 0.10; // default 10%
        }

        private double getUSTax(String state) {
            if (state == null) return 0.06;
            if ("CA".equalsIgnoreCase(state)) return 0.0825;
            return 0.06;
        }

        private double getEUTax() {
            return 0.20;
        }

        private double getChineseTax(String product) {
            return 0.13;
        }
    }


