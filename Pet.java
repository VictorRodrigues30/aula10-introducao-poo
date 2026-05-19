// Nome: Victor Guimarães Rodrigues
// RA: 1261946761

public class Pet {
    public String nome;
    public String especie;
    public String raca;
    public int idade;
    public double peso;

    public Pet() {
    }
    public void apresentar() {
        System.out.println("Olá! Meu nome é "+nome+", sou um "+especie+" da raça "+raca+".");
        System.out.println("Tenho "+idade+" anos e peso "+peso+" kg.");
    }
    public void aniversario() {
        idade = (idade + 1);
        System.out.println(nome+" fez aniversário!"+"\n"+ "Sua idade atual é "+idade+" anos");
    }
    public void avaliarPeso(double pesoIdeal) {
        if (peso < pesoIdeal) {
            System.out.println(nome+" está abaixo do peso ideal "+"("+pesoIdeal+" kg)");
        } else if (peso > pesoIdeal) {
            System.out.println(nome+" está acima do peso ideal "+"("+pesoIdeal+" kg)");
        } else { 
            System.out.println(nome+" está no peso ideal "+"("+pesoIdeal+" kg)");
        }
    }
    public static void main(String[] args) {
        Pet pet = new Pet();
        pet.nome = "Rex";
        pet.especie = "Cachorro";
        pet.raca = "Labrador";
        pet.idade = 3;
        pet.peso = 28.5;

        pet.apresentar();

        pet.avaliarPeso(30.0);

        pet.aniversario();
    }   
}