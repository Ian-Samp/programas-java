# Atividade – Programação Orientada a Objetos
## Questões Teóricas 
### Questão 1.
> Em uma aplicação bancária, um desenvolvedor declarou todos os atributos da
> classe ContaBancaria como públicos, permitindo que qualquer outra classe alterasse
> diretamente seus valores, inclusive o saldo da conta.

> a) Quais problemas essa decisão de implementação pode ocasionar?  

R1.: Declarar os atributos da classe ContaBancária é um problema pois pode resultar na alteração
de seus valores por qualquer outra classe.


> b) Como essa classe poderia ser implementada de maneira a garantir a integridade dos seus dados?

R2.: Bastaria utilizar o conceito de encapsulação, tornando os atributos que não devem ser alterados por qualquer
classe como "private" ou "protected".


> c) Apresente um exemplo em Java que demonstre a solução proposta.

R3.:
```
public class ContaBancaria
{
  private double saldo;
  
  public ContaBancaria(double saldo)
  {
    this.saldo = saldo;
  }

  public double getSaldo() { return this.saldo; }
  public void setSaldo(double saldo) { this.saldo = saldo; }
}
```
