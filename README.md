## Short Explanation

In this assignment, I designed a hospital management system using **object-oriented programming (OOP)** principles. The main goal was to demonstrate the correct use of **composition** and **aggregation** and to show how objects interact with each other in a real-world scenario.

I defined **Hospital** as the top-level class. A hospital is composed of multiple **Departments**, which means departments cannot exist without the hospital. If the hospital is closed, all its departments are also removed. This relationship represents **composition**.

Each **Department** is composed of multiple **Rooms**. Rooms are physical parts of a department and cannot exist independently, so I modeled this relationship using **composition**. When a department is destroyed, its rooms are destroyed as well.

A department also has **MedicalEquipment**, but unlike rooms, equipment has its own lifecycle. Medical equipment can be transferred to another department, repaired, or removed without destroying the department. Therefore, I used **aggregation** to represent the relationship between **Department** and **MedicalEquipment**.

Each **MedicalEquipment** object is composed of multiple **Parts**. Parts cannot function or exist without the equipment they belong to, so this relationship is modeled as **composition**. If the equipment is scrapped, all its parts are discarded.

Overall, this design clearly separates responsibilities between classes, follows real-world logic, and correctly applies object-oriented principles. It makes the system easy to understand, maintain, and extend in the future.
