

public class Conta {
    private String titular;
    private double saldo;

    public Conta(String titular){
        this.titular = titular;
        this.saldo = 0.0;
    }

    public String getTitular(){
        return titular;
    }

    public double getSaldo(){
        return saldo;
    }
    
    public void depositar(double valor){
        if (valor > 0){
        saldo += valor;
        System.out.println("Deposito realizado com sucesso.");
        }else {
        System.out.println("Valor invalido para deposito.");
    }
    }

    public void sacar(double valor){
        if(valor <= 0){
            System.out.println("Valor invalido para saque.");
        } else if(valor > saldo){
            System.out.println("Saldo insuficiente para saque.");
        } else{
            saldo -= valor;
            System.out.println("Saque realizado com sucesso.");
        }
    }

        public void exibirDados(){
            System.out.println("\n----- DADOS DA CONTA -----\n");
            System.out.println("Titular: " + titular);
            System.out.printf("Saldo: R$ %.2f%n", saldo);
        }
}
