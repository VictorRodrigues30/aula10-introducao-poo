// Nome: Victor Guimarães Rodrigues
// RA: 1261946761

public class Produto {
    public String nome;
    public Double preco;
    public int quantidadeEstoque;

    public Produto() {
    }
        public void venda (int quantVenda) {
            if (quantidadeEstoque >= quantVenda) {
            quantidadeEstoque = (quantidadeEstoque - quantVenda);
            } else if (quantidadeEstoque < quantVenda) {
            System.out.println( estoqueInsulf());
            }
        }
        public String estoqueInsulf() {
            return ("Quantidade em estoque insuficiente"+"\n"+"Total em estoque: "+quantidadeEstoque);
        }
        public void repor(int reposicao) {
            quantidadeEstoque = quantidadeEstoque + reposicao;
        }
        public double calcularValorTotal() {
            return (preco * quantidadeEstoque);
         }
        public String exibirInformacoes() {
            return ("Produto: "+nome+"\n"+"Preço: R$"+preco+"\n"+"Quantidade em estoque: "+quantidadeEstoque+" unidades"+"\n"+"Valor total em estoque: R$"+calcularValorTotal());
        }

    public static void main(String[] args) {
        Produto canetaAzul = new Produto();   
            canetaAzul.nome = ("Caneta Azul");
            canetaAzul.preco = 2.50;
            canetaAzul.quantidadeEstoque = 100;
            canetaAzul.venda(30);
            System.out.println(canetaAzul.exibirInformacoes());
        }
}