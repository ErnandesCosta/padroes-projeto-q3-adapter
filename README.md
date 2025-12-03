# Questão 3 – Padrão Adapter (Pagamentos)

---

## 📌 Enunciado

### 🔧 Integração de Pagamentos
Um site de comércio eletrônico precisa migrar do sistema de pagamento **MercadoPapo (`MPay`)** para o **PayPal (`PPay`)**.

**O Problema:**
- [cite_start]O código legado usa objetos `MPay` em mais de 100 classes e não pode ser alterado, pois já está em produção [cite: 95-97].
- O novo fornecedor aceita apenas objetos do tipo `PPay`.
- As interfaces são incompatíveis: o sistema antigo separa Mês e Ano, enquanto o novo espera uma data única.

**Cenário:**

    Suponha que você trabalha em um site de comércio eletrônico. O site permite que os usuários
    comprem e paguem online. O site é integrado a um sistema de pagamento de terceiros, por
    meio do qual os usuários podem pagar suas contas com cartão de crédito. Tudo ia bem, até
    que surgiu a necessidade de mudar o fornecedor do sistema de pagamento. O problema que
    surge aqui é que o site está anexado ao sistema de pagamento MercadoPapo, que recebe
    um objeto do tipo MPay. O novo fornecedor, PayPal, permite apenas o tipo de objetos PPay
    para permitir o processo de pagamento. Você não deseja alterar todo o conjunto de 100
    classes que têm referência a um objeto do tipo MPay. Isso também aumenta o risco do projeto,
    que já está rodando em produção. Você também não pode alterar o sistema de pagamentos
    de terceiros. O problema ocorre devido às interfaces incompatíveis entre as duas partes
    diferentes do código. Para que o processo de pagamento funcione, você precisa encontrar
    uma maneira de tornar o código compatível com a API fornecida pelo novo fornecedor.

    ● Usando o padrão Adapter, implemente a solução para o problema de
    incompatibilidade entre serviços de pagamento.

    ● Você deverá usar como base os arquivos fonte presentes no arquivo
    pagamento.zip.

    ● Você deverá criar uma classe que demonstre o correto funcionamento de sua solução,
    ela deverá apresentar o seguinte método de teste:

    public static void testPPay(PPay pp){

    System.out.println(pp.getCardOwnerName());
    System.out.println(pp.getCustCardNo());
    System.out.println(pp.getCardExpMonthDate());
    System.out.println(pp.getCVVNo());
    System.out.println(pp.getTotalAmount());

    }

---

## 🎯 Tarefa

Usando o **Padrão Adapter**, escreva um programa que:
1. [cite_start]Integre as interfaces incompatíveis entre os serviços de pagamento[cite: 100].
2. [cite_start]Utilize como base os arquivos fonte fornecidos (`MPay`, `PPay`, `MpayImpl`)[cite: 101].
3. Implemente uma classe `Adapter` que converta os dados do formato antigo para o novo.
4. [cite_start]Demonstre o funcionamento correto através do método de teste `testPPay` [cite: 102-103].

---

## 🧩 Estrutura da Solução

- **Código Legado (Base):**
  - `MPay.java` e `PPay.java`: Interfaces incompatíveis dos dois sistemas.
  - `MpayImpl.java`: Implementação concreta do sistema antigo.

- `PPayAdapter.java`
  Classe Adapter responsável por:
  - Implementar a interface `PPay` (o que o novo sistema espera).
  - Receber uma instância de `MPay` (o dado que já temos).
  - Converter os tipos de dados e formatos "on the fly" (ex: juntar Mês e Ano).

- `Main.java`
  Classe principal que:
  - Cria um objeto do sistema antigo (`MPay`).
  - Encapsula ele no Adapter.
  - Executa o método `testPPay` para provar a compatibilidade.

---

## 🧠 Documentação do Uso de IA e Ajustes

1. **Geração de Código (IA)**
   - **Prompt:** "Execute o que foi pedido no enunciado dessa questão, seguindo os passos que foram dados, vou liberar os aquivos que foram repassados para resolver a questão, lembrando que quero passo a passo e com explicações para estudar."
   - **Contribuição da IA:** A IA gerou a estrutura correta da classe Adapter, implementando todos os métodos da interface `PPay` e criando o construtor para receber o `MPay`.
    - **Ajustes Manuais:** Pequenas correções na formatação e nomenclatura para aderir aos padrões do projeto.

## 📚 Prompts utilizados

- "Execute o que foi pedido no enunciado dessa questão, seguindo os passos que foram dados, vou liberar os aquivos que foram repassados para resolver a questão, lembrando que quero passo a passo e com explicações para estudar."
- "Me explique por que colocou mes e ano separados no adapter."