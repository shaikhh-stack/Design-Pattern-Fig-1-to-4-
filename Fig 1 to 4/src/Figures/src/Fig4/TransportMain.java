package Fig4;
public class TransportMain {
        private Engine engine;
        private Driver driver;
        public TransportMain(Engine engine, Driver driver) {
            this.engine = engine;
            this.driver = driver;
        }
        public void startJourney() {
            engine.start();
            driver.drive();
        }
        public static void main(String[] args) {
            Engine combustionEngine = new CombustionEngine();
            Driver humanDriver = new Human();

            TransportMain car = new TransportMain(combustionEngine, humanDriver);
            car.startJourney();

            Engine electricEngine = new ElectricEngine();
            Driver robotDriver = new Robot();

            TransportMain roboCar = new TransportMain(electricEngine, robotDriver);
            roboCar.startJourney();
        }
    }


