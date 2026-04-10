# Conta Bank

Projeto simples em Java para praticar Programacao Orientada a Objetos (POO) com operacoes bancarias.

## Pilares da POO

### Abstracao
Capacidade de focar nos aspectos essenciais de um dominio, ignorando detalhes acidentais.

Neste projeto, a classe `conta` representa o conceito de conta bancaria com atributos e comportamentos basicos (`agencia`, `numeroConta`, `saldo`, `sacar`, `depositar`, `transferir`).

### Encapsulamento
Encapsular significa esconder detalhes internos e expor apenas o necessario para uso seguro do objeto.

Aqui, os dados de `cliente` (`nome` e `cpf`) sao privados e acessados por metodos `get` e `set`.

### Heranca
Permite criar classes filhas que reaproveitam e especializam comportamentos da classe base.

As classes `contaCorrente` e `contaPoupanca` herdam de `conta` e reutilizam os dados e operacoes comuns.

### Polimorfismo
Permite tratar objetos de classes diferentes por uma referencia do tipo base.

No `Main`, variaveis do tipo `conta` recebem instancias de `contaCorrente` e `contaPoupanca`, e cada uma imprime seu extrato de forma especifica via `imprimirExtrato()`.

## Estrutura

- `src/Main.java`: ponto de entrada e demonstracao de uso
- `src/cliente.java`: dados do cliente
- `src/conta.java`: classe abstrata com regras comuns da conta
- `src/contaCorrente.java`: implementacao de conta corrente
- `src/contaPoupanca.java`: implementacao de conta poupanca
- `src/IConta.java`: contrato de operacoes
- `src/CriacaoConta.java`: apoio para entrada de dados no terminal
- `src/Servicos.java`: camada de servicos

## Como executar

1. Compile os arquivos Java da pasta `src`.
2. Execute a classe `Main`.

Exemplo de fluxo:
- Deposito em conta corrente
- Transferencia para poupanca
- Impressao de extratos

