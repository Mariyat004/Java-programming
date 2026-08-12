package tutorial6;
public class Animal {
    String species;   // default access
public Animal (String species) {
        this.species = species;
    }

public void displaySpecies() {
        System.out.println("Species: " + species);
    }
}
