function input() { return ""; };
export {};

// DEL!
class Animal {
    species: string;
    noise: string;
    age: number;
    constructor(species: string, noise: string) {
        this.species = species;
        this.noise = noise;
        this.age = 0;
    }

    makeNoise(): string {
        if (this.age === 0) {
            return "---";
        }
        if (this.age === 4) {
            return "RIP";
        }
        return this.noise;
    }

    ageBy(increment: number): void {
        this.age += increment;
        if (this.age >= 4) {
            console.log(`warning: ${this.species} morreu`);
            this.age = 4;
        }
    }

    toString(): string {
        return `${this.species}:${this.age}:${this.noise}`;
    }
}

// ADD!
function main(): void {
    // COM!
    let animal: Animal = new Animal("", "");
    // ADD!
    while (true) {
        const line = input();
        console.log("$" + line);

        const par = line.split(' ');
        const cmd = par[0];
        
        if (cmd === "end") { 
            break;
        } 
        else if (cmd === "init") {
            // INICIE O ANIMAL UTILIZANDO O CONSTRUTOR
            // COM!
            let species = par[1];
            let noise = par[2];
            // DEL!
            animal = new Animal(species, noise);
        } 
        else if (cmd === "grow") {
            // AUMENTE A IDADE DO ANIMAL
            // COM!
            let increment = +par[1];
            // DEL!
            animal.ageBy(increment); 
        } 
        else if (cmd === "noise") {
            // OBTENHA O BARULHO DO ANIMAL E IMPRIMA
            // DEL!
            console.log(animal.makeNoise());
        } 
        else if (cmd === "show") {
            // IMPRIMA O ANIMAL
            // DEL!
            console.log(animal.toString());
        }
        else {
            console.log("fail: comando invalido");
        }
    }
}

main();
