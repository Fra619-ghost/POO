package Ejercicio5;

import java.util.ArrayList;
import java.util.List;

public class House {
    private List<Room> rooms;  // Lista de habitaciones que pertenecen a la casa

    // Constructor: al crear una House, se crean sus rooms
    public House() {
        rooms = new ArrayList<>();
        rooms.add(new Room("Sala"));
        rooms.add(new Room("Cocina"));
        rooms.add(new Room("Dormitorio"));
        rooms.add(new Room("Patio"));
    }

    // Método para mostrar habitaciones
    public void mostrarHabitaciones() {
        System.out.println("La casa tiene las siguientes habitaciones:");
        for (Room room : rooms) {
            System.out.println("- " + room.getNombre());
        }
    }

    // Clase interna Room: solo existe como parte de House
    public class Room {
        private String nombre;

        public Room(String nombre) {
            this.nombre = nombre;
        }

        public String getNombre() {
            return nombre;
        }
    }
}
