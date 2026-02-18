package org.example;
import java.util.ArrayList;
import java.util.List;

/**
 * MedicalEquipment — агрегируется Department.
 * Имеет собственный жизненный цикл.
 */
public class MedicalEquipment {

    private String equipmentName;
    private double cost;
    private boolean isFunctional;
    private List<Part> parts;

    public MedicalEquipment(String equipmentName, double cost) {
        this.equipmentName = equipmentName;
        this.cost = cost;
        this.isFunctional = true;
        this.parts = new ArrayList<>();
    }

    // Composition: деталь не существует без оборудования
    public void addPart(Part part) {
        parts.add(part);
    }

    public void setFunctional(boolean status) {
        isFunctional = status;
    }
}