# SRP — Atividade 2.0 (Arquitetura de Sistemas)

Este README descreve o problema identificado na classe `ProcessadorDePedido`, a refatoração proposta aplicando o Princípio da Responsabilidade Única (SRP) e os motivos pelos quais a separação de responsabilidades é importante em um sistema de e‑commerce.

---

## 1. Quais são as quatro responsabilidades da classe `ProcessadorDePedido`?

A classe original mistura quatro responsabilidades diferentes:

- Validação de negócio — verifica disponibilidade de estoque.
- Cálculo de domínio — define frete, impostos e valor final do pedido.
- Persistência — salva o pedido no banco de dados.
- Notificação externa — envia e‑mail de confirmação ao cliente.

Esses são quatro motivos diferentes para a classe mudar, violando o SRP (Single Responsibility Principle).

---

## 2. Solução SRP aplicada (refatoração)

A proposta é dividir o código em 4 classes especializadas (cada uma com uma única responsabilidade) e 1 classe orquestradora para coordenar o fluxo.

### Classes especializadas

- ValidadorEstoque  
  Responsável apenas pela validação de disponibilidade.

```java
public class ValidadorEstoque {
    public void validar(Pedido pedido) throws Exception {
        if (pedido.getQuantidadeItens() > 100) {
            throw new Exception("Estoque insuficiente para a quantidade solicitada.");
        }
    }
}
```

- CalculadoraDeValores  
  Responsável pelos cálculos de frete, impostos e valor final.

```java
public class CalculadoraDeValores {
    public double calcularValorFinal(Pedido pedido) {
        double frete = pedido.getValorTotal() < 500 ? 50.00 : 0.00;
        double impostos = pedido.getValorTotal() * 0.15;
        return pedido.getValorTotal() + frete + impostos;
    }
}
```

- RepositorioPedido  
  Responsável pela persistência (salvar no banco).

```java
public class RepositorioPedido {
    public void salvar(Pedido pedido, double valorFinal) {
        System.out.println(
            "Pedido " + pedido.getId() + " foi salvo no banco (valor: R$" + valorFinal + ")."
        );
    }
}
```

- ServicoEmail  
  Responsável por enviar a confirmação por e‑mail.

```java
public class ServicoEmail {
    public void enviarConfirmacao(String email, String idPedido) {
        System.out.println(
            "Confirmação enviada para " + email + " | Pedido: " + idPedido
        );
    }
}
```

### Classe orquestradora — ServicoDePedido

Controla o fluxo do processamento do pedido sem se envolver nos detalhes de implementação das responsabilidades especializadas.

```java
public class ServicoDePedido {

    private final ValidadorEstoque validador;
    private final CalculadoraDeValores calculadora;
    private final RepositorioPedido repositorio;
    private final ServicoEmail servicoEmail;

    public ServicoDePedido() {
        this.validador = new ValidadorEstoque();
        this.calculadora = new CalculadoraDeValores();
        this.repositorio = new RepositorioPedido();
        this.servicoEmail = new ServicoEmail();
    }

    public double processar(Pedido pedido) throws Exception {
        validador.validar(pedido);

        double valorFinal = calculadora.calcularValorFinal(pedido);

        pedido.setPago(true);

        repositorio.salvar(pedido, valorFinal);

        servicoEmail.enviarConfirmacao(
            pedido.getEmailCliente(), pedido.getId()
        );

        return valorFinal;
    }
}
```

---

## 3. Por que essa separação é crucial em um sistema de e‑commerce?

Separar responsabilidades melhora o sistema de várias formas:

- Menos risco quando algo muda  
  Mudou a regra de imposto? mexe só na classe de cálculo. Trocou o serviço de e‑mail? mexe só na classe de notificação. Sem impacto no resto do sistema.

- Testes mais simples  
  Cada classe tem uma única função → mais fácil testar isoladamente.

- Manutenção e leitura muito mais fáceis  
  Código limpo, modular e compreensível. Cada classe responde por uma coisa só.

- Evolução sem dor  
  Novas integrações, novas regras ou novas tecnologias podem ser adicionadas sem reescrever tudo.

---
