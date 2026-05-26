import java.util.Random;

class Conta{
    private double saldo;
        public Conta(){
            this.saldo = 0.0f;
        }
        public synchronized void depositar(double valor){
            this.saldo += valor;
        }
        public synchronized void saque(double valor){
            this.saldo -= valor;
        }
        public synchronized double saldo(){
            return this.saldo;
        }
}

class DepositoThread extends Thread{
    private Conta conta;
    public DepositoThread(Conta conta){
        this.conta = conta;
    }
    public void run(){
        Random random = new Random();
        while (true) {
            double valor = random.nextDouble();
            this.conta.depositar(valor);
            try {Thread.sleep(100);} catch (InterruptedException e) {throw new RuntimeException(e);}
            System.out.println("Deposito:" + valor);
        }
        
    }
}
class SaqueThread extends Thread{
    private Conta conta;
    public SaqueThread(Conta conta){
        this.conta = conta;
    }
    public void run(){
        Random random = new Random();
        while (true) {
            double valor = random.nextDouble();
            if(this.conta.saldo() >=  valor){
                this.conta.saque(valor);
                System.out.println("Saque: " + valor);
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

        SaqueThread saqueThread1 = new SaqueThread(conta);
        saqueThread1.start();
        System.out.println("Saldo: " + conta.saldo());

        DepositoThread depositoThread1 = new DepositoThread(conta);
        System.out.println("Saldo: " + conta.saldo());
        depositoThread1.start();

        SaqueThread saqueThread2 = new SaqueThread(conta);
        System.out.println("Saldo: " + conta.saldo());
        saqueThread2.start();

        DepositoThread depositoThread2 = new DepositoThread(conta);
        System.out.println("Saldo: " + conta.saldo());
        depositoThread2.start();

        SaqueThread saqueThread3 = new SaqueThread(conta);
        System.out.println("Saldo: " + conta.saldo());
        saqueThread3.start();





    }
}
