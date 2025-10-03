public class Produto {
    String nome;
    double preco;
    int quantidade;

    public Produto(String nome, double preco, int quantidade){
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
        }
        public Produto(String nome, double preco, int quantidade){
            this.nome = nome;
            this.preco = preco;
            this.quantidade = 1;
            }
    public void info(){
        System.out.println("Nome do produto: " + nome 
        + "\nPreço: " + preco + "\nQuantidade: " 
        + quantidade);
    }
}
