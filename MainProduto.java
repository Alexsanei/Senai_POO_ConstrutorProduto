public class MainProduto {
    public static void main(String[] args) {
        Produto prod = new Produto("PS5", 5000.0, 8);
        Produto prod1 = new Produto("Xbox", 1500.0, 0);

        prod.info();

        System.out.println();

        prod1.info();
    }
}
