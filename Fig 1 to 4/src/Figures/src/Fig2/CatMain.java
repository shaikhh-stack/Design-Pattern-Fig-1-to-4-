package Fig2;
public class CatMain {
        public static void main(String[] args) {
            Food sausage = new Sausage("Chicken Sausage", 150.0);
            System.out.println("Food Name: " + sausage.getName());
            System.out.println("Price: " + sausage.getPrice());
        }
    }
