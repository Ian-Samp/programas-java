public class Correntista
{
    private String nome;

    private ContaCorrente conta;

    public Correntista(String nome)
    {
        this.nome = nome;
    }

    //GETs e SETs
    public String getNome() { return this.nome; }

    public ContaCorrente getContaCorrente() { return this.conta; }
    public void setContaCorrente(ContaCorrente conta) { this.conta = conta; }
}