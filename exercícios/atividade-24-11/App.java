public class App
{
    public static void main(String[] args)
    {
        String user1 = "Marcelo";
        String user2 = "Paulinha";
        String user3 = "Carlinhos";

        ContaCorrente conta1 = new ContaCorrente(200.0);
        ContaCorrente conta2 = new ContaCorrente(20.50);
        ContaCorrente conta3 = new ContaCorrente(0.0);

        Banco b = new Banco(user1, conta1, user2, conta2, user3, conta3);

        b.debitar(user1, 10.0);
        b.creditar(user2, 33.25);
        b.transferir(user1, user3, 100.0);
        
        System.out.println("Saldo de " + user1 + ": " + b.getSaldo(user1));
        System.out.println("Saldo de " + user2 + ": " + b.getSaldo(user2));
        System.out.println("Saldo de " + user3 + ": " + b.getSaldo(user3));
    }
}