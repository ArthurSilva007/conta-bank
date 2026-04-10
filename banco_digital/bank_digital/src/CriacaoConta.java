import java.util.Scanner;

public class CriacaoConta {

    private Scanner scanner = new Scanner(System.in);

    public cliente criarCliente() {
        cliente c = new cliente();
        c.setNome(lerString("Digite seu nome: "));
        c.setCpf(lerString("Digite seu CPF: "));
        return c;
    }

    public conta criarConta(int tipo) {
        return (tipo == 1) ? new contaCorrente() : new contaPoupanca();
    }

    public int selecionarTipoConta() {
        System.out.println("\n=== Bem-vindo ao Banco Digital ===");
        System.out.println("Escolha o tipo de conta:");
        System.out.println("1 - Conta Corrente");
        System.out.println("2 - Conta Poupança");
        System.out.print("Opção: ");
        return scanner.nextInt();
    }

    private String lerString(String mensagem) {
        System.out.print(mensagem);
        scanner.nextLine(); // Limpar buffer
        return scanner.nextLine();
    }
}