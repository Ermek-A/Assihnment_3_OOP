package org.example;

public class Main {
    public static void main(String[] args) {

        Hospital hospital = new Hospital("City Hospital", "Bishkek");

        Department emergency = new Department("Emergency", 50);

        Room room1 = new Room(101, "ICU");
        emergency.addRoom(room1);

        MedicalEquipment ventilator = new MedicalEquipment("Ventilator", 12000);
        ventilator.addPart(new Part("Motor", "M-123"));
        ventilator.addPart(new Part("Power Supply", "PS-456"));

        emergency.addEquipment(ventilator);
        hospital.addDepartment(emergency);
    }
}