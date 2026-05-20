// Nome: Victor Guimarães Rodrigues
// RA: 1261946761

public class Filme {
    public String titulo;
    public String diretor;
    public int anoLancamento;
    public int duracao; // em minutos
    public Double nota; // de 0 a 10

    public Filme() {
    }
    public void exibirDetalhes() {
        String respostaRecomendado;
        if (recomendado()) {
        respostaRecomendado = "SIM";
        } else {
            respostaRecomendado = "NÃO"; 
        }
        System.out.println("Titulo: "+titulo+"  ("+anoLancamento+")"+"\n"+"Diretor: "+diretor+"\n"+"Tempo de duração: "+duracaoFormatada()+"\n"+"Nota do filme: "+nota+"\n"+"Recomendado: "+respostaRecomendado);
    }
    public String duracaoFormatada() {
        return (duracao / 60+"h "+duracao % 60+"m");
    }

    public Boolean recomendado() {
        if (nota >= 7.0) {
            return true;
        } else { 
            return false; 
        }
    }

    public static void main(String[] args) {

        Filme filme = new Filme();
        filme.titulo = "Interestelar";
        filme.diretor = "Christopher Nolan";
        filme.anoLancamento = 2014;
        filme.duracao = 169;
        filme.nota = 9.2;

        filme.exibirDetalhes();
    }

}     