/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package redes.gerenciabanco;

import java.util.Scanner;

/**
 * @author Leandro
 */
public class GerenciaBanco {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        Usuario usuario1 = new Usuario();

        ProcedimentosBancarios operacoes = new ProcedimentosBancarios();
        aplicarBanco aplicacao = new aplicarBanco();
        
        boolean continuarPrincipal = true; // Loop principal
        
        System.out.println("-----------Bem-Vindo ao Sistema bancario------------------");
        System.out.println("informe seu nome: ");
        usuario1.setNome(entrada.next());
        System.out.println("informe seu Sobrenome: ");
        usuario1.setSobrenome(entrada.next());
        System.out.println("informe seu cpf: ");
        usuario1.setCpf(entrada.next());

        usuario1.exibirDados();
        
        while (continuarPrincipal) {
            System.out.println("\n----------------------------------");
            System.out.println("Você Deseja realizar que tipo de transacao?");
            System.out.println("1) Transações comum");
            System.out.println("2) Investimento");
            System.out.println("3) Sair");
            System.out.println("----------------------------------");
            
            int opcaoMain = entrada.nextInt();
            
            switch (opcaoMain) {
                case 1:
                    boolean continuarTransacoes = true;
                    while (continuarTransacoes) {
                        System.out.println("\n----------------------------------");
                        System.out.println("Selecione uma opção:");
                        System.out.println("1. Consultar Saldo");
                        System.out.println("2. Depositar");
                        System.out.println("3. Retirar (Saque)");
                        System.out.println("4. Voltar");
                        System.out.println("----------------------------------");

                        int opcao = entrada.nextInt();
                        switch (opcao) {
                            case 1:
                                operacoes.consultarSaldo(usuario1);
                                break;
                            case 2:
                                System.out.print("Digite o valor para depósito: ");
                                double valorDeposito = entrada.nextDouble();
                                operacoes.realizarDeposito(usuario1, valorDeposito);
                                break;
                            case 3:
                                System.out.print("Digite o valor para retirada: ");
                                double valorRetirada = entrada.nextDouble();
                                operacoes.realizarSaque(usuario1, valorRetirada);
                                break;
                            case 4:
                                continuarTransacoes = false;
                                break;
                            default:
                                System.out.println("Opção inválida. Por favor, tente novamente.");
                                break;
                        }
                    }
                    break;
                case 2:
                    boolean continuarInvestimento = true;
                    while (continuarInvestimento) {
                        System.out.println("\n----------------------------------");
                        System.out.println("Selecione uma opção:");
                        System.out.println("1. CDB (10% ao ano)");
                        System.out.println("2. LCI (8% ao ano)");
                        System.out.println("3. Voltar");
                        System.out.println("----------------------------------");

                        int opcao = entrada.nextInt();
                        switch (opcao) {
                            case 1:
                                System.out.print("Digite o valor a ser investido em CDB: ");
                                double valorCDB = entrada.nextDouble();
                                System.out.print("Digite o número de meses: ");
                                int mesesCDB = entrada.nextInt();
                                aplicacao.aplicarCDB(usuario1, valorCDB, mesesCDB);
                                break;
                            case 2:
                                System.out.print("Digite o valor a ser investido em LCI: ");
                                double valorLCI = entrada.nextDouble();
                                System.out.print("Digite o número de meses: ");
                                int mesesLCI = entrada.nextInt();
                                aplicacao.aplicarLCI(usuario1, valorLCI, mesesLCI);
                                break;
                            case 3:
                                continuarInvestimento = false;
                                break;
                            default:
                                System.out.println("Opção inválida. Por favor, tente novamente.");
                                break;
                        }
                    }
                    break;
                case 3:
                    continuarPrincipal = false;
                    break;
                default:
                    System.out.println("Opção inválida. Por favor, tente novamente.");
                    break;
            }
        }
        
        System.out.println("\n-----------Bye----Bye------------------");
        entrada.close();
    }
}
