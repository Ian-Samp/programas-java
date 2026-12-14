# Atividade – Programação Orientada a Objetos
## Questões Teóricas  
- [Questão 1](#questão-1)
- [Questão 2](#questão-2)
- [Questão 3](#questão-3)
- [Questão 4](#questão-4)
- [Questão 5](#questão-5)
- [Questão 6](#questão-6)

---

### Questão 1
> Em uma aplicação bancária, um desenvolvedor declarou todos os atributos da
> classe ContaBancaria como públicos, permitindo que qualquer outra classe alterasse
> diretamente seus valores, inclusive o saldo da conta.  
> a) Quais problemas essa decisão de implementação pode ocasionar?  

R.: Declarar os atributos da classe ContaBancária é um problema pois pode resultar na alteração
de seus valores por qualquer outra classe.


> b) Como essa classe poderia ser implementada de maneira a garantir a integridade dos seus dados?

R.: Bastaria utilizar o conceito de encapsulação, tornando os atributos que não devem ser alterados por qualquer
classe como "private" ou "protected".


> c) Apresente um exemplo em Java que demonstre a solução proposta.

R.:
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
---

### Questão 2
> Considere um sistema acadêmico que possui as classes Pessoa, Estudante, Professor e TecnicoAdministrativo.  
> a) Como essas classes poderiam ser organizadas para evitar a duplicação decódigo?

R.: A classe "Pessoa" poderia ser uma interface ou classe abstrata, enquanto as demais classes herdam suas propriedades.


> b) Quais atributos e métodos poderiam ser compartilhados entre essas classes?

R.:
- Atributos: nome, cpf, idade;
- Métodos: entradaFaculdade(), saidaFaculdade();


> c) Quais atributos e comportamentos seriam específicos de cada classe?

R.:
Estudante
- Atributos: matricula, semestre;
- Métodos: entradaFaculdade() dá ao aluno as opções de assistirAula() ou abrirChamado();

Professor
- Atributos: id, materia;
- Métodos: entradaFaculdade() permite o professor darAula();

TecnicoAdministrativo
- Atributos: id;
- Métodos: entradaFaculdade() permite o técnico resolverChamado();

saidaFaculdade() tem o mesmo comportamento paara todos.


> d) Represente a solução proposta por meio de um diagrama de classes UML

R.:
![alt text](diagrama.png)

---

### Questão 3
> Analise o código apresentado a seguir:
```
public abstract class Funcionario {
  private String nome;
  public Funcionario(String nome) {
    this.nome = nome;
  }
  public String getNome() {
    return nome;
  }
  public abstract double calcularSalario();
}
```
> a) É possível instanciar diretamente um objeto da classe Funcionario? Justifique.

R.: Não, `Funcionário` é uma classe abstrata e por isso não pode ser instanciada diretamente.

> b) Qual é a finalidade do método calcularSalario()?

R.: `calcularSalario()` é um método abstrato e sua finalidade exata deve variar de acordo com classe concreta que estender `Funcionario`.

> c) O que acontece se uma classe concreta que estende Funcionario não implementar o método calcularSalario()?

R.: Ocorre um erro na compilação, a classe concreta é obrigada a implementar o método abstrato da classe que estende.

> d) Qual é a finalidade do construtor em uma classe que não pode ser instanciada diretamente?

R.: Uma classe abstrata não pode ser instanciada diretamente, mas economiza linhas de código que seriam repetidas em classes diferentes,
contribuindo para uma maior escalabilidade e reutilizabilidade do programa.

---

### Questão 4
> Uma empresa está desenvolvendo um sistema que deverá permitir a realização de
> pagamentos por cartão de crédito, PIX e boleto bancário. Cada forma de pagamento
> possui características e procedimentos distintos, mas todas devem disponibilizar
> uma operação para realizar o pagamento.  
> a) Qual recurso da linguagem Java poderia ser utilizado para estabelecer um contrato comum entre essas classes?

R.: O recurso de interface: a classe de cada tipo de pagamento implementa uma interface que fornece o método abstrato `operacao()`.

> b) Como esse recurso poderia facilitar a inclusão de novas formas de pagamento?

R.: Uma inteerface simplifica o processo de inclusão de uma nova forma de pagamento pois a permite o uso de polimorfismo (várias formas de comportamento para um mesmo método) e um acoplamento fraco para a nova classe (permitindo que dependa da interface mas podendo herdar outra classe).

> c) Seria possível resolver esse problema utilizando uma classe abstrata? Discuta as diferenças entre as duas abordagens.

R.: Sim. Classes abstratas também podem conter atributos, construtores e métodos concretos, podendo os métodos serem também abstrtos.

> d) Apresente um exemplo de código que represente a solução proposta.
```
interface FormaPagamento
{
  void operacao();
}
```
```
public class Pix implements FormaPagamento
{
  private double valor;
  public Pix(double valor) { this.valor = valor; }
  @Override
  public void operacao(double valor)
  {
    System.out.println("Realizando transação com PIX no valor de R$ " + valor);
  }
}
```
```
public class Boleto implements FormaPagamento
{
  private double valor;
  public Boleto(double valor) { this.valor = valor; }
  @Override
  public void operacao(double valor)
  {
    System.out.println("Realizando transação com Boleto no valor de R$ " + valor);
  }
}
```
```
public class CartaoCredito implements FormaPagamento
{
  private double valor;
  public CartaoCredito(double valor) { this.valor = valor; }
  @Override
  public void operacao(double valor)
  {
    System.out.println("Realizando transação com Cartão de Crédito no valor de R$ " + valor);
  }
}
```

---

### Questão 5

---

### Questão 6
Analise o código apresentado a seguir:
```
class Calculadora {
  public int calcular(int a, int b) {
    return a + b;
  }
  public double calcular(double a, double b) {
    return a + b;
  }
  public int calcular(int a, int b, int c) {
    return a + b + c;
  }
}
```
```
class CalculadoraEspecial extends Calculadora {
  @Override
  public int calcular(int a, int b) {
    return a * b;
  }
}
```
> Considere as seguintes instruções:
> Calculadora c1 = new Calculadora();
> Calculadora c2 = new CalculadoraEspecial();
> System.out.println(c1.calcular(2, 3));
> System.out.println(c2.calcular(2, 3));
> System.out.println(c2.calcular(2.0, 3.0));
> System.out.println(c2.calcular(2, 3, 4));


> a) Qual será o resultado de cada instrução?

R.:
```
> 5
> 6
> 5.0
> 9
```

> b) Por que a classe Calculadora pode possuir vários métodos com o mesmo nome?

R.: Por conta do recurso de polimorfismo em Java.

> c) Por que a segunda instrução apresenta um comportamento diferente da primeira?

R.: Porque quem está sendo instanciada na linha é a classe `CalculadoraEspecial`, que é um "tipo" de `Calculadora` (herda suas características).

> d) Identifique e explique os mecanismos da orientação a objetos presentes nesse código.

R.:  
Sobrecarga:  
- calcular(int a, int b)  
- calcular(double a, double b)  
- calcular(int a, int b, int c)  

Sobrescrita:  
- calcular(int a, int b) na classe herdada







