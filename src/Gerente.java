import java.time.LocalDate;

public class Gerente extends Funcionario {

    public Gerente(String nome, LocalDate dataContratacao) {
        super(nome, dataContratacao, 20000.0);
    }

    @Override
    public double calcularSalario(int mes, int ano) {
        return salarioBase + (3000 * calcularAnosDeServico(mes, ano));
    }

    @Override
    public double calcularBeneficio(int mes, int ano) {
        return 0.0;
    }
}
