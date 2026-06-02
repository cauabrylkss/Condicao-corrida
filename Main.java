import java.util.Random;

class Conta{
    private double saldo;
        public Conta(){
            this.saldo = 0.0f;
        }
        public void depositar(double valor){
            this.saldo += valor;

        }
        public void saque(double valor){
            this.saldo -= valor;

        
        }
        public double saldo(){
            return this.saldo;
        }
}

class DepositoThread extends Thread{
    private Conta conta;
    private int id;
    public DepositoThread(Conta conta, int id){
        this.conta = conta;
        this.id = id;
    }
    public void run(){
        Random random = new Random();
        while (true) {
            double valor = random.nextDouble();
            synchronized (this.conta){
                this.conta.depositar(valor);
                System.out.println("Deposito thread" + this.id + " Valor: " + valor + " Saldo: " + conta.saldo());
            }
            try {Thread.sleep(100);} catch (InterruptedException e) {throw new RuntimeException(e);}
        }
        
    }
}
class SaqueThread extends Thread{
    private Conta conta;
    private int id;
    public SaqueThread(Conta conta, int id){
        this.conta = conta;
        this.id = id;
    }
    public void run(){
        Random random = new Random();
        while (true) {
            double valor = random.nextDouble();
            synchronized (this.conta){
                if(this.conta.saldo() - valor >= 0.0f ){
                    this.conta.saque(valor);
                    System.out.println("Saque thread" + this.id + " Valor: " + valor + " Saldo: " + conta.saldo());
                }
    
            }
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        }

    }

}

public class Main {
    public static void main(String[] args) throws InterruptedException{
        Conta conta = new Conta();

        SaqueThread saqueThread1 = new SaqueThread(conta, 0);
        saqueThread1.start();

        DepositoThread depositoThread1 = new DepositoThread(conta, 1);
        depositoThread1.start();

        SaqueThread saqueThread2 = new SaqueThread(conta, 2);
        saqueThread2.start();

        DepositoThread depositoThread2 = new DepositoThread(conta, 3);
        depositoThread2.start();

        SaqueThread saqueThread3 = new SaqueThread(conta, 4);
        saqueThread3.start();





    }
}
