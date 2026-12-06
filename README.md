# Sistema de Gerenciamento de Produtos — Árvore Binária de Busca (BST)

Projeto acadêmico da disciplina Estrutura de Dados 2. O sistema permite gerenciar produtos por meio de uma Árvore Binária de Busca (BST) implementada manualmente em Java, com interface gráfica desktop desenvolvida em Swing.

## Integrantes
- Gabriel Moreira Silva
- Thiago Oliveira Rodrigues
- Eliaquim Anselmo Dias

## Tecnologias e requisitos
- Java JDK 17 ou superior.
- Java Swing para a interface gráfica.
- Não utiliza bibliotecas externas.

## Como executar pela IDE
1. Instale o JDK 17 ou superior.
2. Abra a pasta do projeto em uma IDE Java (IntelliJ IDEA, Eclipse ou VS Code com suporte Java).
3. Localize `src/main/java/br/com/bstprodutos/Main.java`.
4. Execute a classe `Main`.

## Como compilar e executar pelo terminal
Execute os comandos a partir da pasta raiz do repositório.

```bash
javac -encoding UTF-8 -d out src/main/java/br/com/bstprodutos/model/Produto.java src/main/java/br/com/bstprodutos/estrutura/ArvoreBST.java src/main/java/br/com/bstprodutos/ui/TelaPrincipal.java src/main/java/br/com/bstprodutos/Main.java
java -cp out br.com.bstprodutos.Main
```

No Windows, se o terminal informar que `javac` não foi encontrado, verifique se o JDK está instalado e configurado no PATH.

## Funcionalidades
- Cadastro de produtos com código, nome e preço.
- Busca e remoção pelo código.
- Listagem em ordem crescente.
- Percursos pré-ordem, em-ordem e pós-ordem.
- Consulta do menor e do maior código.
- Consulta da altura da árvore.
- Visualização hierárquica da árvore.
- Validação de entradas e rejeição de códigos duplicados.

## Organização do repositório
```text
src/main/java/br/com/bstprodutos/
├── Main.java
├── estrutura/ArvoreBST.java
├── model/Produto.java
└── ui/TelaPrincipal.java

docs/
├── ARQUITETURA_E_ALGORITMOS.md
├── REGRAS_E_CASOS_DE_USO.md
└── RELATORIO_DE_TESTES.md

README.md
DOCUMENTACAO.md
```

## Documentação
- [Documentação principal: requisitos, manual e plano de testes](DOCUMENTACAO.md)
- [Arquitetura e algoritmos da BST](docs/ARQUITETURA_E_ALGORITMOS.md)
- [Regras de negócio e casos de uso](docs/REGRAS_E_CASOS_DE_USO.md)
- [Relatório da execução dos testes](docs/RELATORIO_DE_TESTES.md)

## Regra da BST
Para cada nó, os códigos da subárvore esquerda são menores que o código do nó e os códigos da subárvore direita são maiores. Códigos duplicados não são aceitos.

## Limitações conhecidas
- Os produtos são mantidos somente na memória durante a execução. Ao fechar o programa, os cadastros são perdidos.
- A árvore não realiza balanceamento automático. Assim, inserção, busca e remoção têm custo O(h), podendo chegar a O(n) no pior caso.

## Testes
O grupo registrou uma execução do arquivo `EXECUTAR_TESTES.bat` com 31 verificações aprovadas. O relatório complementar informa quais descrições estavam legíveis na captura da execução e registra essa limitação.

## Versionamento
Cada integrante deve realizar e registrar suas próprias contribuições usando sua conta individual do GitHub. O histórico de commits deve refletir as alterações efetivamente realizadas por cada pessoa.

## Evidências do funcionamento

### Interface gráfica
A captura abaixo mostra a tela principal, os campos de cadastro, as operações disponíveis, a tabela de produtos e a representação visual da BST.

![Interface do sistema](docs/interface-sistema.png.webp)

### Testes automatizados
A captura abaixo registra a execução dos testes automatizados, com 31 verificações aprovadas.

![Resultado dos testes automatizados](docs/testes-automatizados.png.webp)
