// Nome: Victor Guimarães Rodrigues
// RA: 1261946761

public class Carro {
    public String marca;
    public String modelo;
    public int ano;

    private double velocidade = 0.0;

    public Carro() {
    }

    public void acelerar(double incremento) {
        velocidade += incremento;
    }
    
    public void frear(double decremento) {
        velocidade -= decremento;
        if (velocidade < 0) {
            velocidade = 0;
        }
    }

    public String retornarDados() {
        return "Marca:" + marca +" " + "|Modelo:" + modelo + " " + "|Ano:" + ano + " " + "|Velocidade:" + velocidade + "km/h";
    }

    public static void main(String[] args) throws Exception {   
        Carro meuCarro = new Carro();
        meuCarro.marca = "Fiat";
        meuCarro.modelo = "Uno";
        meuCarro.ano = 2019;

        meuCarro.acelerar(40);
        meuCarro.acelerar(20);
        System.out.println(meuCarro.retornarDados());

        meuCarro.frear(25);
        System.out.println(meuCarro.retornarDados());
    }    
}
