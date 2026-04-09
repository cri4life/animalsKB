package animals;

public class Pigeon extends Bird {
    private String species;

    public Pigeon() {}

    public Pigeon(String name, int age, double weight, String featherColor, String species) {
        super(name, age, weight, featherColor);
        this.species = species;
    }

    public Pigeon(String name, String species) {
        super(name); // ✅ now works because we fixed Bird
        this.species = species;
    }

    public String getSpecies() { return species; }
    public void setSpecies(String species) { this.species = species; }

    @Override
    public String getVoice() {
        return "Coo";
    }

    public void fly() {
        System.out.println(getName() + " is flying.");
    }

    @Override
    public String toString() {
        return super.toString() + ", Species: " + species;
    }
}