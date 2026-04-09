package animals;

public class Blowfish extends Fish {
    private boolean poisonous;

    public Blowfish() {}

    public Blowfish(String name, int age, double weight, boolean poisonous) {
        super(name, age, weight);
        this.poisonous = poisonous;
    }

    public Blowfish(String name, boolean poisonous) {
        super(name);
        this.poisonous = poisonous;
    }

    public boolean isPoisonous() { return poisonous; }
    public void setPoisonous(boolean poisonous) { this.poisonous = poisonous; }

    @Override
    public String getVoice() {
        return "Puff";
    }

    public void inflate() {
        System.out.println(getName() + " inflates!");
    }

    @Override
    public String toString() {
        return super.toString() + ", Poisonous: " + poisonous;
    }
}