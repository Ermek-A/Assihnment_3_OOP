package org.example;
import java.util.ArrayList;
import java.util.List;

/**
 * Department — часть Hospital.
 * Rooms — Composition
 * MedicalEquipment — Aggregation
 */
public class Department {

    private String deptName;
    private int capacity;
    private List<Room> rooms;
    private List<MedicalEquipment> equipment;

    public Department(String deptName, int capacity) {
        this.deptName = deptName;
        this.capacity = capacity;
        this.rooms = new ArrayList<>();
        this.equipment = new ArrayList<>();
    }

    // Composition: комната создаётся внутри отделения
    public void addRoom(Room room) {
        rooms.add(room);
    }

    // Aggregation: оборудование может существовать отдельно
    public void addEquipment(MedicalEquipment eq) {
        equipment.add(eq);
    }

    public void removeEquipment(MedicalEquipment eq) {
        equipment.remove(eq);
    }
}