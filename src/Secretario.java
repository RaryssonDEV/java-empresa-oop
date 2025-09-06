import java.time.LocalDate;

public class Secretario extends Funcionario {

    public Secretario(String nome, LocalDate dataContratacao) {
        super(nome, dataContratacao, 7000.0);
    }

    @Override
    public double calcularSalario(int mes, int ano) {
        return salarioBase + (1000 * calcularAnosDeServico(mes, ano));
    }

    @Override
    public double calcularBeneficio(int mes, int ano) {
        return calcularSalario(mes, ano) * 0.20;
    }
}
