package animals;

public class Mammal extends Animal {

    public Mammal() {}

    public Mammal(String name, int age, double weight) {
        super(name, age, weight);
    }

    public Mammal(String name) {
        super(name);
    }

    @Override
    public String getVoice() {
        return "Mammal sound";
    }

    @Override
    public void eat() {
        System.out.println(getName() + " (mammal) eats food.");
    }
}