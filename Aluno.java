// Nome: Victor Guimarães Rodrigues
// RA: 1261946761

public class Aluno {
    public String nome;
    public String matricula;
    public double nota1;
    public double nota2;
    
    public Aluno() {
    }    

        public double calcularMedia() {
            return ((nota1 + nota2) / 2);
    }
    public String situacao() {
        if (calcularMedia() >= 6.0) {
        return ("APROVADO");
        } else {
        return ("REPROVADO");
        }
    }
    public String exibirBoletim() {
    return ("Aluno: "+nome+"  |  "+"Matrícula: "+matricula+"\n"+"Nota 1: " + nota1 + "  |  " + "Nota 2: " + nota2+"\n"+"Média: "+calcularMedia()+"\n"+"Situação: "+situacao());
    }

    public static void main(String[] args) {
        Aluno aluno1 = new Aluno();
        aluno1.nome = "Victor Rodrigues";
        aluno1.matricula = "1261946761";
        aluno1.nota1 = 7.5;
        aluno1.nota2 = 8.0;

    System.out.println(aluno1.exibirBoletim());
    }
}