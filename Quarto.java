public class Quarto {
    protected int numero;
    protected double diariaBase;

    public Quarto(int numero, double diariaBase) {
        this.numero = numero;
        this.diariaBase = diariaBase;
    }

    public double calcularDiaria() {
        return diariaBase;
    }

    public void exibir() {
        System.out.println("Quarto " + numero + ": R$ " + calcularDiaria() + " por noite");
    }
}
