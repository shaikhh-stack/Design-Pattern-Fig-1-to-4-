package Fig3;
    public class GameDevCompany implements Company {
        private Employee designer;
        private Employee programmer;
        private Employee tester;

        public GameDevCompany(Employee designer, Employee programmer, Employee tester) {
            this.designer = designer;
            this.programmer = programmer;
            this.tester = tester;
        }

        @Override
        public void createSoftware() {
            designer.work();
            programmer.work();
            tester.work();
        }
    }
