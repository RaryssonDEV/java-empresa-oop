import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Criando lista de vendas
        List<Venda> vendasAna = Arrays.asList(
                new Venda(12, 2021, 5200),
                new Venda(1, 2022, 4000),
                new Venda(2, 2022, 4200),
                new Venda(3, 2022, 5850),
                new Venda(4, 2022, 7000)
        );

        List<Venda> vendasJoao = Arrays.asList(
                new Venda(12, 2021, 3400),
                new Venda(1, 2022, 7700),
                new Venda(2, 2022, 5000),
                new Venda(3, 2022, 5900),
                new Venda(4, 2022, 6500)
        );

        // Criando funcionários
        Funcionario jorge = new Secretario("Jorge Carvalho", LocalDate.of(2018, 1, 1));
        Funcionario maria = new Secretario("Maria Souza", LocalDate.of(2015, 12, 1));
        Vendedor ana = new Vendedor("Ana Silva", LocalDate.of(2021, 12, 1), vendasAna);
        Vendedor joao = new Vendedor("João Mendes", LocalDate.of(2021, 12, 1), vendasJoao);
        Funcionario juliana = new Gerente("Juliana Alves", LocalDate.of(2017, 7, 1));
        Funcionario bento = new Gerente("Bento Albino", LocalDate.of(2014, 3, 1));

        List<Funcionario> funcionarios = Arrays.asList(jorge, maria, ana, joao, juliana, bento);
        List<Vendedor> vendedores = Arrays.asList(ana, joao);

        // Testando métodos
        int mes = 1, ano = 2022;

        System.out.println("Total pago (salários + benefícios): R$ " +
                FolhaPagamento.calcularTotalPago(funcionarios, mes, ano));

        System.out.println("Total apenas salários: R$ " +
                FolhaPagamento.calcularTotalSalarios(funcionarios, mes, ano));

        System.out.println("Total apenas benefícios: R$ " +
                FolhaPagamento.calcularTotalBeneficios(funcionarios, mes, ano));

        System.out.println("Maior recebimento no mês: " +
                FolhaPagamento.buscarMaiorRecebimento(funcionarios, mes, ano).getNome());

        System.out.println("Maior benefício no mês: " +
                FolhaPagamento.buscarMaiorBeneficio(funcionarios, mes, ano).getNome());

        System.out.println("Maior venda no mês: " +
                FolhaPagamento.buscarMaiorVenda(vendedores, mes, ano).getNome());
    }
}
