# 🍯 HiveLot

> Sistema de controle de lotes de **mel** e **chia**, feito em **Java**.

Este projeto foi escrito para ser entendido por **qualquer pessoa**, mesmo quem nunca viu uma linha de código. Aqui você descobre o que o programa faz, como usar, como ele funciona por dentro e por que cada escolha foi feita.

---

## 📖 O que é o HiveLot?

Imagine uma pequena empresa que vende mel e chia. Toda vez que chega uma remessa de produto, ela precisa anotar:

- **Qual é o produto** (mel ou chia)
- **Quantos quilos** chegaram
- **Qual é o número daquela remessa**, para não confundir com as outras

Cada remessa se chama **lote**. Em vez de anotar tudo no caderno, o HiveLot faz isso no computador: guarda os lotes, mostra a lista, avisa se o estoque está baixo e permite tirar um lote que acabou.

O nome vem de **hive** (colmeia, em inglês) + **lot** (lote). A colmeia que guarda os lotes. 🐝

---

## ✨ O que o programa faz

Ao abrir, ele mostra um menu com cinco opções:

| Opção | O que acontece |
|---|---|
| **1 - Cadastrar lote** | Você informa o tipo (Mel ou Chia) e a quantidade em quilos. O programa cria o lote e dá um número a ele. |
| **2 - Listar lotes** | Mostra todos os lotes que estão guardados. |
| **3 - Classificar estoque** | Diz, para cada lote, se o estoque está **Baixo**, **Médio** ou **Alto**. |
| **4 - Remover lote** | Você digita o número do lote e ele é retirado da lista. |
| **0 - Sair** | Encerra o programa. |

### As regras do estoque

| Quantidade do lote | Classificação |
|---|---|
| 200 kg ou mais | **Alto** |
| De 100 kg até 199 kg | **Médio** |
| Menos de 100 kg | **Baixo** |

### O programa também se protege de erros

Se alguém digitar algo errado, o programa **não quebra**: ele avisa e pergunta de novo.

- Tipo diferente de Mel ou Chia → "Tipo inválido".
- Quantidade zero ou negativa → "Quantidade inválida".
- Letra no lugar de número → "Digite apenas números".
- Número de lote que não existe → "Não existe lote com esse id".

---

## 🖥️ Como fica na tela

```
=== HiveLot ===
1 - Cadastrar lote
2 - Listar lotes
3 - Classificar estoque
4 - Remover lote
0 - Sair
Escolha uma opção: 1
Tipo do lote (Mel ou Chia): Mel
Quantidade (em Kg): 120
Lote cadastrado:
Lote: 1 | Mel | Quantidade: 120 Kg
```

Depois, escolhendo a opção 3:

```
Lote 1 (Mel): 120 Kg -> Estoque Médio
```

---

## ▶️ Como rodar

### Jeito mais fácil: pelo navegador, sem instalar nada

1. Abra o site **OnlineGDB** (compilador online) e escolha a linguagem **Java**.
2. Cole o conteúdo do arquivo `Main.java` na aba principal.
3. Crie um arquivo novo chamado exatamente `Lote.java` e cole o conteúdo dele.
4. Clique no botão **Run**.

### Jeito no computador

Você precisa ter o **Java (JDK)** instalado. Abra o terminal na pasta do projeto e digite:

```
javac src/Main.java
java -cp src Main
```

- A primeira linha **compila**: traduz o código para uma forma que o computador executa.
- A segunda linha **executa** o programa.

---

## 📁 O que tem em cada pasta

```
hivelot/
├── src/
│   ├── Main.java      → o programa principal (menu e fluxo)
│   └── Lote.java      → a "ficha" de um lote
├── docs/              → documentação completa em PDF
├── README.md          → este arquivo
└── .gitignore         → lista do que o Git não deve guardar
```

- **src** vem de *source*, que significa "código-fonte": é onde mora o código.
- **.gitignore** evita enviar ao GitHub arquivos que o computador gera sozinho e que ninguém precisa guardar.

---

## 🧠 Como o programa funciona por dentro

O código tem **duas partes**, cada uma num arquivo.

### 1. `Lote.java`: a ficha de um lote

Pense numa **ficha de papel** com três campos em branco:

```
┌──────────────────────┐
│ Número (id):         │
│ Tipo:                │
│ Quantidade (kg):     │
└──────────────────────┘
```

Em Java, essa "ficha modelo" se chama **classe**. Cada lote cadastrado é **uma ficha preenchida**, chamada de **objeto**. A classe é o molde, como uma forma de biscoito, e os objetos são os biscoitos feitos com ela.

A ficha também sabe fazer duas coisas:

- **`mostrar()`**: escrever os próprios dados na tela.
- **`classificarEstoque()`**: olhar a própria quantidade e responder se é Baixo, Médio ou Alto.

Os dados da ficha são **protegidos** (`private`). Ninguém de fora pode mudar a quantidade "no braço". É preciso passar por um método que confere as regras, como um caixa eletrônico: você não entra no cofre, você pede ao caixa, que confere antes.

### 2. `Main.java`: quem conversa com a pessoa

É o "atendente". Ele:

1. Mostra o menu.
2. Lê o que a pessoa digitou.
3. Faz o que foi pedido.
4. Volta ao menu, **até a pessoa escolher sair**.

Esse "voltar ao menu" é um **laço de repetição** (`do...while`): o programa repete o mesmo bloco várias vezes sem se cansar.

### Onde ficam guardados os lotes?

Numa **lista** (`ArrayList`), que funciona como uma caixa de fichas que **cresce sozinha** conforme você coloca mais fichas. Ela fica na memória do computador enquanto o programa está aberto.

### De onde vem o número de cada lote?

O programa **cria sozinho**: o primeiro lote é o 1, o segundo é o 2, e assim por diante. Quem digita não escolhe, então **dois lotes nunca ficam com o mesmo número**.

Se você remover o lote 3 e cadastrar outro, o novo será o 4, e não o 3. De propósito: reaproveitar o número poderia confundir um lote novo com um antigo. É assim que sistemas de pedidos e notas fiscais funcionam.

---

## 🧰 Conceitos de programação usados (explicados sem complicação)

| Conceito | O que é, em palavras simples |
|---|---|
| **Variável** | Uma caixinha com nome onde o programa guarda uma informação. |
| **Classe** | O molde de uma ficha: diz quais campos ela tem e o que sabe fazer. |
| **Objeto** | Uma ficha preenchida, criada a partir da classe. |
| **Método** | Uma ação que o objeto sabe fazer (mostrar, classificar). |
| **Construtor** | O método que monta a ficha já com os dados, na hora de criar. |
| **`private`** | Tranca os dados: só a própria classe mexe neles. |
| **`ArrayList`** | Uma lista que aumenta e diminui sozinha. |
| **`Scanner`** | O "ouvido" do programa: lê o que a pessoa digita. |
| **`if / else`** | Uma decisão: "se for isto, faça aquilo; senão, faça outra coisa". |
| **`do...while`** | Repete um bloco até uma condição ser atendida. |
| **`switch`** | Escolhe o que fazer conforme a opção digitada. |
| **`try / catch`** | "Tente fazer isto; se der erro, faça aquilo em vez de quebrar." |

---

## 🤔 Por que foi feito assim?

| Escolha | O motivo |
|---|---|
| **Uma classe `Lote`** | Número, tipo e quantidade andam juntos. Numa ficha só, nada fica fora de ordem. |
| **`ArrayList` em vez de vetor** | O vetor tem tamanho fixo. Ninguém sabe quantos lotes vão existir; a lista cresce sozinha. |
| **Número do lote automático** | Se a pessoa digitasse, poderia repetir. Isso chegou a acontecer nos testes. |
| **`do...while` no menu** | O menu precisa aparecer **antes** de existir qualquer opção para conferir. |
| **`switch` nas opções** | Com várias opções fixas, fica mais limpo do que vários `if`. |
| **`try/catch` nas leituras** | Sem ele, digitar uma letra onde se espera número derrubava o programa. |
| **Dados `private`** | Impede alterar um lote de um jeito que não faz sentido, como uma quantidade negativa. |

---

## 🧪 Como foi testado

Cada caminho do programa foi testado, **inclusive os valores no limite**:

| Teste | Esperado | Resultado |
|---|---|---|
| Lote de 50 kg | Baixo | ✅ |
| Lote de 100 kg | Médio | ✅ |
| Lote de 199 kg | Médio | ✅ |
| Lote de 200 kg | Alto | ✅ |
| Digitar `abc` no menu | Avisa e volta ao menu | ✅ |
| Digitar tipo `xpto` | Recusa e pergunta de novo | ✅ |
| Digitar quantidade `0` ou `-5` | Recusa e pergunta de novo | ✅ |
| Remover número que não existe | Avisa que não existe | ✅ |
| Remover com a lista vazia | Avisa que não há lotes | ✅ |
| Cadastrar vários lotes | Números 1, 2, 3... sem repetir | ✅ |

---

## 🧗 Dificuldades encontradas e como foram resolvidas

Durante a construção apareceram problemas reais. Registrá-los é parte do projeto: cada um virou um aprendizado.

| # | Dificuldade | O que acontecia | Causa | Solução aplicada |
|---|---|---|---|---|
| 1 | Scanner fechado no meio do programa | O programa quebrava na segunda leitura | `close()` fecha o próprio teclado, não só o Scanner | Um único Scanner, aberto no início e fechado no final |
| 2 | Enter que sobra na leitura | A pergunta do tipo era "pulada" | O `nextInt()` lê o número e deixa a quebra de linha para trás | Um `nextLine()` extra para limpar antes de ler o texto |
| 3 | Ponto e vírgula depois do `while` | O programa travava sem mostrar nada | O `;` criava um laço de corpo vazio | Remover o `;` |
| 4 | Nome de classe digitado errado (`ArreyList`) | Três erros "cannot find symbol" | Uma letra trocada, repetida em três lugares | Corrigir a grafia: o Java diferencia cada letra |
| 5 | Tipo aparecendo como `null` e ids pulando | Lotes sem tipo e numeração com buracos | Uma linha de atribuição fora do lugar e o incremento do id repetido | Comparar o código com o modelo, linha a linha |
| 6 | Ids repetidos | Dois lotes com o mesmo número | O id era digitado à mão | Geração automática do id |
| 7 | Espaços escondidos no texto | `"Mel "` era tratado como diferente de `"Mel"` | O programa guarda exatamente o que é digitado | Uso de `trim()` para cortar os espaços das pontas |
| 8 | Comparação de textos | Resultados errados ao usar `==` | `==` compara o objeto, não o conteúdo | Uso de `equalsIgnoreCase()` |
| 9 | Condição composta (E x OU) | O tipo válido seria recusado | Mistura de `&&` com `\|\|` ao usar a negação `!` | Montar uma tabela-verdade no papel e escolher o `&&` |
| 10 | Entrada inválida derrubava o programa | Letra onde se esperava número encerrava tudo | O `nextInt()` lança uma exceção sem ninguém para tratá-la | `try/catch`, limpando o que sobra no Scanner |
| 11 | Remover item durante a varredura da lista | Risco de erro ao alterar a lista enquanto ela é percorrida | O `for` simples não permite modificar a lista no meio | `for` com índice e `break` logo após a remoção |
| 12 | Nomes repetidos dentro do `switch` | Erro de variável já definida | Todos os `case` compartilham o mesmo bloco | Nomes distintos para cada variável (`valido` e `idValido`) |

---

## ⚠️ Limitações conhecidas

Um projeto profissional é transparente sobre o que ainda não cobre:

| Limitação | Por que importa | Prioridade |
|---|---|---|
| **Os dados não são salvos** | Ao fechar o programa, todos os lotes se perdem (ficam só na memória) | Alta |
| **Remoção sem confirmação** | Um número digitado errado apaga o lote na hora, sem "tem certeza?" | Alta |
| **Não é possível editar um lote** | Corrigir um erro de digitação exige remover e cadastrar de novo | Média |
| **Quantidade só aceita números inteiros** | Não é possível registrar, por exemplo, 2,5 kg | Média |
| **Toda a lógica está no `Main`** | Dificulta testar e fazer o sistema crescer | Média |
| **Sem testes automatizados** | Cada mudança exige testar tudo à mão | Média |
| **O lote não registra data, validade nem fornecedor** | Limita a rastreabilidade, que é o objetivo de um controle de lotes | Média |
| **O tipo fica como foi digitado** (`mel`, `MEL`, `Mel`) | Inconsistência que atrapalharia buscas e relatórios | Baixa |
| **A condição do tipo está escrita duas vezes** | Risco de alterar uma e esquecer a outra | Baixa |
| **Sem usuários, permissões ou histórico de alterações** | Qualquer pessoa pode alterar tudo, e não há registro de quem fez o quê | Baixa (por ora) |
| **Interface apenas em texto** | Menos amigável para quem não usa terminal | Baixa |

---

## 🔧 Melhorias planejadas

### Curto prazo (próxima versão)

- [ ] Padronizar o tipo, guardando sempre `Mel` ou `Chia`
- [ ] Pedir **confirmação** antes de remover um lote
- [ ] Permitir **editar** um lote já cadastrado
- [ ] Aceitar **quantidades decimais** (por exemplo, 2,5 kg)
- [ ] Eliminar a duplicação da validação do tipo

### Médio prazo

- [ ] **Salvar e carregar** os lotes em arquivo
- [ ] **Separar responsabilidades**: uma classe só para as regras do estoque e o `Main` só para o menu
- [ ] Trocar o tipo em texto por um **`enum`** (lista fechada de valores permitidos)
- [ ] Registrar **data de entrada, validade e fornecedor**
- [ ] **Buscar** lote por número ou por tipo, mostrar o **total em estoque** e ordenar a lista
- [ ] **Testes automatizados** com JUnit
- [ ] Documentar o código com **Javadoc**

### Longo prazo

- [ ] Guardar os dados em **banco de dados** (SQL)
- [ ] Transformar o sistema em uma **API** com Spring Boot
- [ ] Criar uma **interface web** (HTML, CSS e JavaScript)
- [ ] Controle de **usuários e permissões**, com **histórico de alterações** (auditoria)
- [ ] **Integração contínua** (GitHub Actions) para compilar e testar a cada envio

### Plano de versões

| Versão | Foco |
|---|---|
| **1.0** (atual) | Cadastro, listagem, classificação e remoção, com validação de entradas |
| **1.1** | Melhorias de curto prazo: confirmação, edição, decimais, tipo padronizado |
| **2.0** | Persistência em arquivo, código reorganizado e testes automatizados |
| **3.0** | Banco de dados, API e interface web |

---

## 🌱 O que este projeto me ensinou

- Montar um programa do zero, **planejando antes de escrever**.
- Dividir o código em partes (classes) com responsabilidades claras.
- Proteger o programa contra entradas erradas.
- Testar todos os caminhos, incluindo os extremos.
- Usar Git e GitHub para contar a história do projeto.

---

## 👨‍💻 Autor

Feito por **Juan Carlos Lima Oliveira**, estudante de Análise e Desenvolvimento de Sistemas (ADS), aprendendo Java um passo de cada vez.

Sugestões e dicas são muito bem-vindas! 😊