import java.util.Comparator;
import java.util.List;

public class FolhaPagamento {

    public static double calcularTotalPago(List<Funcionario> funcionarios, int mes, int ano) {
        return funcionarios.stream()
                .mapToDouble(f -> f.calcularTotal(mes, ano))
                .sum();
    }

    public static double calcularTotalSalarios(List<Funcionario> funcionarios, int mes, int ano) {
        return funcionarios.stream()
                .mapToDouble(f -> f.calcularSalario(mes, ano))
                .sum();
    }

    public static double calcularTotalBeneficios(List<Funcionario> funcionarios, int mes, int ano) {
        return funcionarios.stream()
                .mapToDouble(f -> f.calcularBeneficio(mes, ano))
                .sum();
    }

    public static Funcionario buscarMaiorRecebimento(List<Funcionario> funcionarios, int mes, int ano) {
        return funcionarios.stream()
                .max(Comparator.comparingDouble(f -> f.calcularTotal(mes, ano)))
                .orElse(null);
    }

    public static Funcionario buscarMaiorBeneficio(List<Funcionario> funcionarios, int mes, int ano) {
        return funcionarios.stream()
                .max(Comparator.comparingDouble(f -> f.calcularBeneficio(mes, ano)))
                .orElse(null);
    }

    public static Vendedor buscarMaiorVenda(List<Vendedor> vendedores, int mes, int ano) {
        return vendedores.stream()
                .max(Comparator.comparingDouble(v -> v.getTotalVendas(mes, ano)))
                .orElse(null);
    }
}
