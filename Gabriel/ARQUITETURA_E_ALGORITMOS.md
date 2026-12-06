# Arquitetura e algoritmos do sistema BST

## 1. Visão geral

O Sistema de Gerenciamento de Produtos utiliza uma Árvore Binária de Busca (BST) para organizar os produtos pelo código inteiro. A aplicação foi desenvolvida em Java e utiliza Swing para a interface gráfica desktop.

A estrutura de dados foi implementada manualmente na classe `ArvoreBST`. Cada nó armazena um objeto `Produto` e referências para os filhos esquerdo e direito.

## 2. Organização do código

O código-fonte está organizado no pacote `br.com.bstprodutos`:

| Arquivo | Responsabilidade |
|---|---|
| `Main.java` | Inicializa a interface gráfica na fila de eventos do Swing e aplica a aparência padrão do sistema operacional. |
| `model/Produto.java` | Representa um produto com código, nome e preço. |
| `estrutura/ArvoreBST.java` | Implementa os nós, a raiz e as operações da árvore binária de busca. |
| `ui/TelaPrincipal.java` | Apresenta os campos, botões, tabela de produtos e desenho hierárquico da árvore. |

## 3. Regra de organização da BST

O código do produto é a chave de ordenação. Para cada nó:

- os códigos da subárvore esquerda são menores que o código do nó;
- os códigos da subárvore direita são maiores que o código do nó;
- códigos repetidos não são inseridos.

Essa propriedade permite direcionar a busca para apenas um dos lados da árvore a cada comparação.

## 4. Operações implementadas

### Inserção

A inserção começa na raiz. Se a árvore estiver vazia, o novo produto torna-se a raiz. Caso contrário, o código é comparado com o código do nó atual. A busca segue para a esquerda quando é menor e para a direita quando é maior, até encontrar uma posição vazia. Se o código já existir, a inserção é recusada.

### Busca

A busca compara o código procurado com o código do nó atual. Se forem iguais, retorna o produto. Se o código procurado for menor, continua pela esquerda; se for maior, continua pela direita. Se alcançar uma referência nula, o produto não existe na árvore.

### Remoção

A implementação trata três situações:

1. **Nó folha:** é removido sem precisar religar filhos.
2. **Nó com um filho:** o filho ocupa a posição do nó removido.
3. **Nó com dois filhos:** o produto é substituído pelo sucessor em-ordem, que é o menor nó da subárvore direita; depois, o sucessor é removido de sua posição original.

### Menor e maior código

O menor código é encontrado seguindo as referências esquerdas até não existir outro filho esquerdo. O maior código é encontrado seguindo as referências direitas.

### Altura

A altura é calculada recursivamente como `1 + max(altura esquerda, altura direita)`. Nesta implementação, a árvore vazia tem altura 0 e uma árvore com apenas a raiz tem altura 1.

### Percursos

- **Em-ordem:** esquerda, nó, direita. Em uma BST, apresenta os códigos em ordem crescente.
- **Pré-ordem:** nó, esquerda, direita.
- **Pós-ordem:** esquerda, direita, nó.

## 5. Complexidade

Considere `n` como o número de nós e `h` como a altura da árvore.

| Operação | Complexidade |
|---|---|
| Inserção | O(h) |
| Busca | O(h) |
| Remoção | O(h) |
| Consulta do menor/maior | O(h) |
| Percursos | O(n) |
| Cálculo da altura | O(n) |

Quando a árvore está aproximadamente balanceada, `h` tende a O(log n). No pior caso, quando os nós formam uma sequência inclinada, `h` pode chegar a O(n). A implementação não realiza balanceamento automático.

## 6. Atualização da interface

A classe `TelaPrincipal` utiliza a árvore como estrutura central. Depois de um cadastro ou remoção bem-sucedidos, a interface atualiza a tabela e os dados utilizados para desenhar a árvore. A tabela é preenchida pelo percurso em-ordem, por isso os produtos aparecem em ordem crescente de código.

A visualização gráfica utiliza os dados de leitura fornecidos por `obterNosVisualizacao()`, incluindo o código do nó, o código do pai, a profundidade e a posição no percurso em-ordem.

## 7. Limitação de armazenamento

Os produtos ficam armazenados na memória enquanto a aplicação está aberta. O código atual não implementa gravação em arquivo nem banco de dados; portanto, os cadastros são perdidos quando o programa é encerrado.
