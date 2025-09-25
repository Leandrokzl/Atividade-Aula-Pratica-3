/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package redes.gerenciabanco;

/**
 *
 * @author Leandro
 */
public class Usuario {
    private String nome;
    private String sobrenome;
    private String cpf;
    private double saldo = 100;
    //contrutor metodos Set
    public void setNome(String novoNome){
        this.nome = novoNome;
    }
    public void setSobrenome(String novoSobrenome){
        this.sobrenome = novoSobrenome;
    }
    public void setCpf(String novoCpf){
        this.cpf = novoCpf;
    }
    public void setSaldo(double novoSaldo) {
        this.saldo = novoSaldo;
    }
    //contrutor metodos Get
    public String getNome(){
        return nome;
    }
    public String getSobrenome(){
        return sobrenome;
    }
    public String getCpf(){
        return cpf;
    }
  
    public double getSaldo() {
        return saldo;
    }
    
    public void exibirDados() {
        System.out.printf("Nome: %s %s%n", nome, sobrenome);
        System.out.printf("Cpf: %s%n", cpf);
        // O tipo de formatação para saldo deve ser %.2f
        System.out.printf("Seu saldo é de: R$ %.2f%n", saldo);
    }
}
