# Sistema de Gerenciamento de Produtos — Árvore Binária de Busca (BST)

Projeto acadêmico da disciplina Estrutura de Dados 2. O código implementa manualmente uma Árvore Binária de Busca, usando o código inteiro do produto como chave, e oferece uma interface desktop em Java Swing.

## Requisitos
- JDK 17 ou superior.
- Não utiliza bibliotecas externas.

## Como executar
1. Abra a pasta do projeto em uma IDE Java (IntelliJ IDEA, Eclipse ou VS Code com suporte Java).
2. Localize `src/main/java/br/com/bstprodutos/Main.java`.
3. Execute a classe `Main`.

Pelo terminal, a partir da pasta do projeto:

```bash
javac -encoding UTF-8 -d out src/main/java/br/com/bstprodutos/model/Produto.java src/main/java/br/com/bstprodutos/estrutura/ArvoreBST.java src/main/java/br/com/bstprodutos/ui/TelaPrincipal.java src/main/java/br/com/bstprodutos/Main.java
java -cp out br.com.bstprodutos.Main
```

## Funcionalidades
- Cadastro de produto com código, nome e preço.
- Busca e remoção pelo código.
- Listagem em ordem crescente.
- Percursos pré-ordem, em-ordem e pós-ordem.
- Consulta do menor e do maior código.
- Consulta da altura.
- Visualização hierárquica da árvore.
- Validação de campos, preços negativos e códigos duplicados.

## Organização
- `model/Produto.java`: entidade Produto.
- `estrutura/ArvoreBST.java`: implementação manual da BST e seus algoritmos.
- `ui/TelaPrincipal.java`: interface gráfica Swing.
- `Main.java`: inicialização da aplicação.

## Regra da BST
Para cada nó, os códigos da subárvore esquerda são menores que o código do nó, e os códigos da subárvore direita são maiores. Códigos duplicados não são aceitos.

## Versionamento
O repositório deve ser criado no GitHub ou GitLab. Cada integrante deve realizar commits próprios em código, documentação ou testes. Não compartilhem a mesma conta para registrar os commits.

## Observação
Os dados são mantidos em memória durante a execução. Ao fechar o programa, os cadastros são perdidos. Persistência em arquivo ou banco de dados não faz parte dos requisitos mínimos descritos no enunciado.
