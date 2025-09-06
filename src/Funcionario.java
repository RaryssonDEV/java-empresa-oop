import java.time.LocalDate;
import java.time.Period;

public abstract class Funcionario {
    protected String nome;
    protected LocalDate dataContratacao;
    protected double salarioBase;

    public Funcionario(String nome, LocalDate dataContratacao, double salarioBase) {
        this.nome = nome;
        this.dataContratacao = dataContratacao;
        this.salarioBase = salarioBase;
    }

    protected int calcularAnosDeServico(int mes, int ano) {
        LocalDate dataReferencia = LocalDate.of(ano, mes, 1);
        Period periodo = Period.between(dataContratacao, dataReferencia);
        return periodo.getYears();
    }

    public abstract double calcularSalario(int mes, int ano);

    public abstract double calcularBeneficio(int mes, int ano);

    public double calcularTotal(int mes, int ano) {
        return calcularSalario(mes, ano) + calcularBeneficio(mes, ano);
    }

    public String getNome() {
        return nome;
    }
}
