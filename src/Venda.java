public class Venda {
    private int mes;
    private int ano;
    private double valor;

    public Venda(int mes, int ano, double valor) {
        this.mes = mes;
        this.ano = ano;
        this.valor = valor;
    }

    public int getMes() {
        return mes;
    }

    public int getAno() {
        return ano;
    }

    public double getValor() {
        return valor;
    }
}
