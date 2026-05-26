// Nome: Victor Guimarães Rodrigues
// RA: 1261946761

public class Celular {
    
    public String marca;
    public String modelo;
    public int bateria;
    public boolean ligado;
    public Double armazenamentoUsado; // em GB
    public Double armazenamentoTotal; // em GB

    public Celular() {
        if (bateria < 0) {
            bateria = 0;
        }
    }

    public void ligar() {
        if (bateria > 0 ) {
            ligado = true;
        }
    }
    public void desligar() {
         ligado = false;
    }
    public void carregarBateria(int percentual) {
        bateria = bateria + percentual;
        if (bateria > 100) {
            bateria = 100;
        }
    }
    public void usarArmazenamento(double gb) {
        if (gb <= (armazenamentoTotal - armazenamentoUsado)) {
            armazenamentoUsado = (armazenamentoUsado + gb);
        } else {
            System.out.println("Erro: Memoria insuficiente");
        }
    }
    public void exibirStatus() {
        String estadoCelular = ligado ? "LIGADO" : "DESLIGADO";
         System.out.println(marca+" "+modelo+" - "+estadoCelular);
         System.out.println("Bateria: "+bateria+"%");
         System.out.println("Armazenamento: "+armazenamentoUsado+" GB / "+armazenamentoTotal+" GB usados");
    }
    public static void main(String[] args) {
    Celular cel = new Celular();
    cel.marca = "Samsung";
    cel.modelo = "Galaxy A54";
    cel.bateria = 15;
    cel.ligado = false;
    cel.armazenamentoUsado = 50.0;
    cel.armazenamentoTotal = 128.0;

    cel.ligar();
    cel.carregarBateria(85);
    cel.usarArmazenamento(20.0);
    cel.exibirStatus();
    }
}   
