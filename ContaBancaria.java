// Nome: Victor Guimarães Rodrigues
// RA: 1261946761

public class ContaBancaria {
    public String titular;
    public String numeroConta;
    public Double saldo;

    public ContaBancaria() {
    }
    public void depositar(Double depValor) {
        if (depValor <= 0) {
        System.out.println("======================= ERRO =====================");
            System.out.println("O valor para deposito deve ser maior que zero."); 
            System.out.println("==============================================");
        } else {
        saldo = saldo + depValor;    
        }
    }

    public void sacar(Double sacValor) {
        if (sacValor > saldo) {
            System.out.println("======================= ERRO =======================");
            System.out.println("Saldo insuficiente: O saque não pode ser realizado."); 
            System.out.println("====================================================");
        } else {
            saldo = saldo - sacValor;
        }
    }
    public void exibirExtrato() {
        System.out.println("====== Extrato ======");
        System.out.println("Titular: "+titular+"\n"+"Conta: "+numeroConta+"\n"+"Saldo: R$ "+saldo);
        System.out.println("=====================");
    }
    public static void main(String[] args) {

    ContaBancaria conta = new ContaBancaria();
        conta.titular = "Carlos Souza";
        conta.numeroConta = "0042-7";
        conta.saldo = 0.0;

        conta.depositar(1500.00);
        conta.depositar(250.00);
        conta.sacar(300.00);
        conta.exibirExtrato();

    }
}