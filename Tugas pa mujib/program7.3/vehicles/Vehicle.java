package vehicles;

public class Vehicle {
    // 1b. Static variable
    public static String MAKE = "Augur";
    public static int numVehicles = 0;

    // 1b. Instance variable
    private String chassisNo;
    private String model;

    // 1b. Constructor
    public Vehicle(String model) {
        numVehicles++;
        this.chassisNo = "ch" + numVehicles;
        this.model = model;
        System.out.println("Vehicle manufactured");
    }

    // 3 & 4. Nested static class Engine yang extends Vehicle
    public static class Engine extends Vehicle {
        private static final String MAKE = "Predicter";
        private static final int CAPACITY = 1600;

        // 4b & 4c. Constructor menerima String model dan meneruskannya ke super
        public Engine(String model) {
            super(model);
        }

        public static String getMAKE() {
            return MAKE;
        }

        public static int getCAPACITY() {
            return CAPACITY;
        }
    }

    // Getter dan Setter untuk instance variable
    public String getChassisNo() {
        return chassisNo;
    }

    public void setChassisNo(String chassisNo) {
        this.chassisNo = chassisNo;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    // 2a. Method untuk mengubah static variable MAKE
    public void setMake(String make) {
        MAKE = make;
    }

    // 1k & 3g. Method toString() menampilkan detail vehicle dan mesin
    @Override
    public String toString() {
        return "The vehicle is manufactured by: " + MAKE +
               "\nThe model type is " + model +
               "\nThe chassis number is " + chassisNo +
               "\nThe engine make is " + Engine.getMAKE() +
               "\nThe engine capacity is " + Engine.getCAPACITY() + "cc";
    }
}