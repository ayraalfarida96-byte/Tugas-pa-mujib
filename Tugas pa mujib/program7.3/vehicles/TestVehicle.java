package vehicles;

public class TestVehicle {
    public static void main(String[] args) {
        // 1c. Mengakses static variable sebelum instance dibuat
        System.out.println("Manufacturer: " + Vehicle.MAKE);
        System.out.println("Number of vehicles manufactured: " + Vehicle.numVehicles);

        // 1f - 1i. Membuat vehicle1 ("Vision") dan menampilkan isinya
        Vehicle vehicle1 = new Vehicle("Vision");
        System.out.println(vehicle1);

        // 1j - 1l. Membuat vehicle2 ("Edict") dan menampilkan isinya
        Vehicle vehicle2 = new Vehicle("Edict");
        System.out.println(vehicle2);

        // 2a & 2b. Mengubah static variable MAKE melalui vehicle2 dan menampilkan ulang
        vehicle2.setMake("Seer");
        System.out.println("\n--- Setelah setMake(\"Seer\") ---");
        System.out.println(vehicle1);
        System.out.println(vehicle2);

        // 4d & 4e. Membuat instance nested static class Vehicle.Engine ("Fortune")
        System.out.println("\n--- Pengujian Nested Static Class Engine ---");
        Vehicle.Engine vehicle3 = new Vehicle.Engine("Fortune");
        System.out.println("Vehicle number " + vehicle3.getChassisNo() +
                           " is a " + vehicle3.getModel() +
                           " model and has an engine capacity of " +
                           Vehicle.Engine.getCAPACITY() + "cc");

        // 1m. Menampilkan total jumlah mobil yang diproduksi
        System.out.println("\nNumber of vehicles manufactured: " + Vehicle.numVehicles);
    }
}