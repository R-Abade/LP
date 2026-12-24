# MiniLang (ANTLR 4)

Projeto em Java com Maven que define a gramática léxica e sintática da linguagem **MiniLang** utilizando **ANTLR 4** (`4.13.1`) e exibe a árvore sintática (*parse tree*) gerada a partir de um código-fonte.

## Estrutura do Projeto

```text
.
├── pom.xml                                  # Configuração Maven, Java 21 e plugin ANTLR 4
└── src
    └── main
        ├── antlr4
        │   └── MiniLang.g4                  # Gramática léxica e sintática da MiniLang
        └── java
            └── org
                └── example
                    └── Main.java            # Ponto de entrada para análise e impressão da árvore
```

## Pré-requisitos

- **Java JDK 21**
- **Apache Maven 3.8+**

## Como Compilar e Executar

1. **Gerar os arquivos do ANTLR e compilar o projeto:**

   ```bash
   mvn compile
   ```

2. **Executar passando um arquivo fonte como argumento:**

   ```bash
   mvn exec:java -Dexec.mainClass="org.example.Main" -Dexec.args="caminho/do/arquivo.ml"
   ```

3. **Executar em modo interativo (entrada padrão):**

   ```bash
   mvn exec:java -Dexec.mainClass="org.example.Main"
   ```

   Em seguida, digite o código na linha solicitada e pressione `Enter`.

## Recursos da Linguagem (`MiniLang.g4`)

- **Ponto de entrada:** declarações globais opcionais seguidas de `public static void main() { ... }`.
- **Tipos primitivos:** `int`, `char`, `string`, `double`, `float`, `boolean`.
- **Declarações e atribuições:** variáveis simples, listas de variáveis (`int a, b;`), arrays (`int[] v;`) e matrizes.
- **Estruturas de controle:** `if` / `else if` / `else`, `while` e `for`.
- **Expressões:**
  - Lógicas: `||`, `&&`, `!`
  - Relacionais: `>`, `<`, `==`, `!=`, `>=`, `<=`
  - Aritméticas: `+`, `-`, `*`, `/` e parênteses `(...)`
- **Comentários:** linha única (`// ...`) e bloco (`/* ... */`).

### Exemplo de Código MiniLang

```java
int globalVar;

public static void main() {
    int x = 10;
    double y = 2.5;
    if (x > 5 && y != 0.0) {
        x = x + 1;
    } else {
        x = 0;
    }
}
```
