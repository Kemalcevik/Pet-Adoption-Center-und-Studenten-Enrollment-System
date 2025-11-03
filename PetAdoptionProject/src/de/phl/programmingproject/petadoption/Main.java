package de.phl.programmingproject.petadoption;

import java.util.Date;
public class Main {
public static void main(String[] args) {
        // 1. Neues Pet-Objekt erstellen
        Pet buddy = new Pet("Buddy", 3, "Labrador Retriever");
        
        // 2. Neues Adopter-Objekt erstellen
        Adopter jane = new Adopter("Jane Smith", "555-555-5555", "janesmith@email.com");
        
        // 3. Informationen des Haustiers ausgeben
        System.out.println(buddy.getInfo());
        
        // 4. Informationen des Adoptierenden ausgeben
        System.out.println(jane.getInfo());
        
        // 5. Überprüfen, ob das Haustier adoptiert wurde
        System.out.println("Adoptiert? " + buddy.isAdopted());
        
        // 6. Haustier adoptieren
        Date today = new Date();
        Adoption adoption = buddy.adopt(jane, today);
        
        // 7. Adoptionsinformationen ausgeben
        System.out.println(adoption.getInfo());
        
        // 8. Nochmals überprüfen, ob das Haustier adoptiert wurde
        System.out.println("Adoptiert? " + buddy.isAdopted());
    }

}
