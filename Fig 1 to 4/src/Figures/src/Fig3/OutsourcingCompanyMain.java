package Fig3;
public class OutsourcingCompanyMain {
        public static void main(String[] args) {
            Employee designer = new Designer();
            Employee programmer = new Programmer();
            Employee tester = new Tester();

            Company company = new GameDevCompany(designer, programmer, tester);
            company.createSoftware();
        }
    }

