
public class Main {
    public static void main(String[] args) {
        conta cc = new contaCorrente();
        cc.depositar(100);

        conta poupanca = new contaPoupanca();
        cc.transferir(50, poupanca);

        cc.imprimirExtrato();
        poupanca.imprimirExtrato();

        CriacaoConta criacao = new CriacaoConta();
        cliente c = criacao.criarCliente();
    }
}