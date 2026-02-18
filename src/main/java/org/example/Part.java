package org.example;
/**
 * Part — составная часть MedicalEquipment.
 * Не существует отдельно.
 */
public class Part {

    private String partName;
    private String serialNumber;

    public Part(String partName, String serialNumber) {
        this.partName = partName;
        this.serialNumber = serialNumber;
    }
}