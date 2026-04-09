package animals;

public class Main {
    public static void main(String[] args) {

        Animal[] animals = new Animal[3];

        animals[0] = new Dog("Rex", 5, 20.5, "Labrador");
        animals[1] = new Pigeon("Sky", 2, 1.2, "Gray", "City Pigeon");
        animals[2] = new Blowfish("Bubbles", 1, 0.8, true);

        for (Animal a : animals) {
            System.out.println(a);
            System.out.println("Voice: " + a.getVoice());
            a.eat();
            System.out.println();
        }

        ((Dog) animals[0]).fetch();
        ((Pigeon) animals[1]).fly();
        ((Blowfish) animals[2]).inflate();
    }
}