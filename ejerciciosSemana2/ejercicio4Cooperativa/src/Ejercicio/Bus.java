package Ejercicio;

public class Bus {
    private String plate;
    private int capacity;

    public Bus(String plate, int capacity) {
        this.plate = plate;
        this.capacity = capacity;
    }
    public String getPlate() {
        return plate;
    }
    public void setPlate(String plate) {
        this.plate = plate;
    }
    public int getCapacity() {
        return capacity;
    }
    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public void mostrarInfo() {
        System.out.println("Plate: " + this.plate);
        System.out.println("Capacity: " + this.capacity);
    }
}
