public class ConsumoRestaurante implements Cobravel {
    private String prato;
    private double precoUnitario;
    private int quantidade;

    public ConsumoRestaurante(String prato, double precoUnitario, int quantidade) {
        this.prato = prato;
        this.precoUnitario = precoUnitario;
        this.quantidade = quantidade;
    }

    @Override
    public String descricao() {
        return "Restaurante: " + prato + " (qtd: " + quantidade + ")";
    }

    @Override
    public double calcularValor() {
        return precoUnitario * quantidade;
    }
}
