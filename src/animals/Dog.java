package animals;

public class Dog extends Mammal {
    private String breed;

    public Dog() {}

    public Dog(String name, int age, double weight, String breed) {
        super(name, age, weight);
        this.breed = breed;
    }

    public Dog(String name, String breed) {
        super(name);
        this.breed = breed;
    }

    public String getBreed() { return breed; }
    public void setBreed(String breed) { this.breed = breed; }

    @Override
    public String getVoice() {
        return "Bark";
    }

    public void fetch() {
        System.out.println(getName() + " is fetching!");
    }

    @Override
    public String toString() {
        return super.toString() + ", Breed: " + breed;
    }
}