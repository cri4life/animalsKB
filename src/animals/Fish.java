package animals;

public class Fish extends Animal {

    public Fish() {}

    public Fish(String name, int age, double weight) {
        super(name, age, weight);
    }

    public Fish(String name) {
        super(name);
    }

    @Override
    public String getVoice() {
        return "Blub";
    }
}