package de.phl.programmingproject.petadoption;
import java.util.Date;
public class Adoption {

	private Pet pet;
    private Adopter adopter;
    private Date date;

    public Adoption(final Pet pet, final Adopter adopter, final Date date) {
        this.pet = pet;
        this.adopter = adopter;
        this.date = date;
    }

    public String getInfo() {
    return "Haustier: " + pet.getName() + ", Adoptierender: " + adopter.getName() + ", Datum: " + date;
    

	}

}
