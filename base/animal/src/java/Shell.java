import java.util.Scanner;

// DEL!

class Animal {
    private String species;
    private String noise;
    private int age;
    public Animal(String species, String noise) {
        this.species = species;
        this.noise = noise;
        this.age = 0;
    }

    public String makeNoise() {
        if (age == 0) {
            return "---";
        }
        if (age == 4) {
            return "RIP";
        }
        return this.noise;
    }

    public void ageBy(int increment) {
        age += increment;
        if (age >= 4) {
            System.out.printf("warning: %s morreu%n", species);
            age = 4;
        }
    }

    public String toString() {
        return String.format("%s:%d:%s", species, age, noise);
    }
}

// ADD!
public class Shell {

    public static void main(String[] _args) {
        // COM!
        Animal animal = new Animal("", "");
        // ADD!

        while (true) {
            var line = scanner.nextLine();
            System.out.println("$" + line);

            var par = line.split(" ");
            var cmd = par[0];

            if (cmd.equals("end")  ) { 
                break;
            }
            else if (cmd.equals("init") ) {
                // INICIE O ANIMAL UTILIZANDO O CONSTRUTOR
                // COM!
                var species = par[1];
                var noise = par[2];
                // DEL!
                animal = new Animal(species, noise);
            } 
            else if (cmd.equals("show")) {
                // MOSTRE O ANIMAL
                // DEL!
                System.out.println(animal);
            } 
            else if (cmd.equals("noise")) {
                // OBTER O BARULHO DO ANIMAL E IMPRIMA
                // DEL!
                System.out.println(animal.makeNoise());
            } 
            else if (cmd.equals("grow") ) {
                // AUMENTE A IDADE DO ANIMAL
                // COM!
                var increment = Integer.parseInt(par[1]);
                // DEL!
                animal.ageBy(increment);
            }  
            else {
                System.out.println("fail: comando invalido\n");
            }
        }
    }

    static Scanner scanner = new Scanner(System.in);
}
