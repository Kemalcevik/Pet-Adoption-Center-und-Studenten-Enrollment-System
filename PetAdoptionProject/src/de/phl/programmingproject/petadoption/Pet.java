package de.phl.programmingproject.petadoption;
import java.util.Date;

public class Pet {
	private String name;
    private int age;
    private String breed;
    private boolean adopted = false;

    public Pet(final String name, final int age, final String breed) {
        this.name = name;
        this.age = age;
        this.breed = breed;
    }

    public String getInfo() {
        return "Name: " + name + ", Alter: " + age + ", Rasse: " + breed;
    }

    public boolean isAdopted() {
        return adopted;
    }

    public Adoption adopt(final Adopter adopter, final Date date) {
        this.adopted = true;
        return new Adoption(this, adopter, date);
    }

    public String getName() {
        return name;
    }

	

	

}
