public class ContaCorrente
{
    private double saldo = 0.0;

    private Operacao opr;

    public ContaCorrente(double saldo)
    {
        this.saldo = saldo;
    }

    //GET e SET
    public double getSaldo() { return this.saldo; }
    public void setSaldo(double saldo) { this.saldo = saldo; }
    
    //METODOS
    public void executarOperacao(Operacao opr)
    {
        if (opr != null) { this.saldo += opr.operar(); }
    }
}