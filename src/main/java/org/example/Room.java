package org.example;
/**
 * Room — физическая часть Department.
 * Не может существовать отдельно (Composition).
 */
public class Room {

    private int roomNumber;
    private String type;
    private boolean isOccupied;

    public Room(int roomNumber, String type) {
        this.roomNumber = roomNumber;
        this.type = type;
        this.isOccupied = false;
    }

    public void occupy() {
        isOccupied = true;
    }

    public void vacate() {
        isOccupied = false;
    }
}