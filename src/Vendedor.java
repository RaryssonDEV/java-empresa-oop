import java.time.LocalDate;
import java.util.List;

public class Vendedor extends Funcionario {
    private List<Venda> vendas;

    public Vendedor(String nome, LocalDate dataContratacao, List<Venda> vendas) {
        super(nome, dataContratacao, 12000.0);
        this.vendas = vendas;
    }

    @Override
    public double calcularSalario(int mes, int ano) {
        return salarioBase + (1800 * calcularAnosDeServico(mes, ano));
    }

    @Override
    public double calcularBeneficio(int mes, int ano) {
        double totalVendas = vendas.stream()
                .filter(v -> v.getMes() == mes && v.getAno() == ano)
                .mapToDouble(Venda::getValor)
                .sum();
        return totalVendas * 0.30;
    }

    public double getTotalVendas(int mes, int ano) {
        return vendas.stream()
                .filter(v -> v.getMes() == mes && v.getAno() == ano)
                .mapToDouble(Venda::getValor)
                .sum();
    }
}
