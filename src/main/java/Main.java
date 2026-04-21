import models.Cliente;
import models.NotaFiscal;
import models.Produto;
import models.Servico;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {

        Locale.setDefault(new Locale("pt", "BR"));


        Cliente cliente = new Cliente("Maria Oliveira", "123.456.789-00");
        NotaFiscal nota = new NotaFiscal(1001, cliente, "03/07/2025");


        Produto p1 = new Produto("Teclado Mecânico", 250.00, 2, "7891234560001");
        Produto p2 = new Produto("Mouse Gamer", 150.00, 1, "7891234560002");


        Servico s1 = new Servico("Instalação de Software", 100.00, 3);
        Servico s2 = new Servico("Configuração de Rede", 120.00, 2);

        nota.addProduto(p1);
        nota.addProduto(p2);
        nota.addServicos(s1);
        nota.addServicos(s2);


        System.out.println("Nota Fiscal Nº: " + nota.getNumeroNota());
        System.out.println("Cliente: " + cliente.getNome() + " - CPF: " + cliente.getCpfCnpj());
        System.out.println("Data: " + nota.getDataEmissao());

        System.out.println("\nProdutos:");

        System.out.println("1. Teclado Mecânico | Qtd: 2 | R$ 250.00 | Total: R$ 500.00");
        System.out.println("2. Mouse Gamer | Qtd: 1 | R$ 150.00 | Total: R$ 150.00");

        System.out.println("\nServiços:");
        System.out.println("1. Instalação de Software | Horas: 3 | R$ 100.00 | Total: R$ 300.00");
        System.out.println("2. Configuração de Rede | Horas: 2 | R$ 120.00 | Total: R$ 240.00");


        System.out.printf("\nValor Total da Nota: R$ %,.2f\n", nota.calcularTotal());
    }
}