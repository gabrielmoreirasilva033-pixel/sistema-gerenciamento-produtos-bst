# Arquitetura e algoritmos do sistema BST

## 1. Visão geral
O Sistema de Gerenciamento de Produtos utiliza uma Árvore Binária de Busca (BST) para organizar produtos pelo código inteiro. A aplicação foi desenvolvida em Java com interface gráfica Swing. A estrutura é implementada manualmente na classe `ArvoreBST`; cada nó armazena um objeto `Produto` e referências para os filhos esquerdo e direito.

## 2. Organização do código
| Arquivo | Responsabilidade |
|---|---|
| `Main.java` | Inicializa a interface gráfica. |
| `model/Produto.java` | Representa código, nome e preço. |
| `estrutura/ArvoreBST.java` | Implementa nós, raiz e operações da BST. |
| `ui/TelaPrincipal.java` | Apresenta campos, botões, tabela e desenho da árvore. |

## 3. Regra da BST
Para cada nó, os códigos da subárvore esquerda são menores e os da subárvore direita são maiores. Códigos repetidos não são aceitos.

## 4. Operações
- **Inserção:** compara o código desde a raiz e segue à esquerda ou à direita até encontrar uma posição vazia.
- **Busca:** compara o código procurado com o nó atual; se não encontrar e chegar a uma referência nula, o produto não existe.
- **Remoção:** trata nó folha, nó com um filho e nó com dois filhos. Neste último caso, utiliza o sucessor em-ordem (menor nó da subárvore direita).
- **Menor/maior:** percorre, respectivamente, os filhos esquerdos/direitos até o último nó.
- **Altura:** calculada recursivamente como 1 + máximo entre as alturas das subárvores. Árvore vazia: 0; somente raiz: 1.
- **Percursos:** em-ordem (esquerda, nó, direita), pré-ordem (nó, esquerda, direita) e pós-ordem (esquerda, direita, nó).

## 5. Complexidade
Considere n como número de nós e h como altura.

| Operação | Complexidade |
|---|---|
| Inserção, busca e remoção | O(h) |
| Consulta de menor/maior | O(h) |
| Percursos | O(n) |
| Cálculo da altura | O(n) |

Em árvore aproximadamente balanceada, h tende a O(log n). No pior caso, h pode chegar a O(n). A implementação não realiza balanceamento automático.

## 6. Interface
Após cadastro ou remoção bem-sucedidos, a interface atualiza tabela e representação gráfica. A tabela utiliza percurso em-ordem e exibe os produtos por código crescente.

## 7. Limitação
Os produtos ficam somente na memória durante a execução. Não há gravação em arquivo ou banco de dados; ao encerrar o programa, os cadastros são perdidos.
