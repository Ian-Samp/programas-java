public class Debito extends Operacao
{
    public Debito(double valor)
    {
        super(valor);
    }

    @Override
    public double operar()
    {
        return -Math.abs(this.valor);
    }
}