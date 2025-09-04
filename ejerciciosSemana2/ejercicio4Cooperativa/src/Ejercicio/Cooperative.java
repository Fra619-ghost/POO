package Ejercicio;
import java.util.ArrayList;
import java.util.List;




public class Cooperative {
    private String name;
    private List<Bus> buses; // Lista de buses (agregacion)

    public Cooperative(String name) {
        this.name = name;
        this.buses = new ArrayList<>();
    }

    public void addBus(Bus bus) {
        this.buses.add(bus);
    }

    public void mostrarInfo(){
        System.out.println("Corporativa: " + this.name);
        System.out.println(" Lista de buses:");
        for (Bus bus : buses) {
           bus.mostrarInfo();
        }

    }


}
