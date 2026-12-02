# Documentação — Sistema de Gerenciamento de Produtos (BST)

## 1. Descrição do projeto
O sistema permite cadastrar, consultar, remover e listar produtos utilizando uma Árvore Binária de Busca (BST). O código do produto é a chave de ordenação. A interface é desktop e foi desenvolvida com Java Swing.

## 2. Requisitos Funcionais (RF)
- **RF01 — Cadastrar produto:** o sistema deve permitir cadastrar um produto informando código inteiro, nome e preço.
- **RF02 — Validar cadastro:** o sistema deve impedir códigos duplicados, nome vazio e preço inválido ou negativo.
- **RF03 — Buscar produto:** o sistema deve localizar um produto pelo código informado.
- **RF04 — Remover produto:** o sistema deve remover um produto pelo código, contemplando nó folha, nó com um filho e nó com dois filhos.
- **RF05 — Listar produtos:** o sistema deve exibir os produtos em ordem crescente de código, por percurso em-ordem.
- **RF06 — Exibir pré-ordem:** o sistema deve apresentar os produtos no percurso pré-ordem.
- **RF07 — Exibir pós-ordem:** o sistema deve apresentar os produtos no percurso pós-ordem.
- **RF08 — Consultar mínimo:** o sistema deve localizar o produto de menor código.
- **RF09 — Consultar máximo:** o sistema deve localizar o produto de maior código.
- **RF10 — Consultar altura:** o sistema deve informar a altura atual da árvore.
- **RF11 — Visualizar estrutura:** o sistema deve apresentar uma representação hierárquica da árvore.

## 3. Requisitos Não Funcionais (RNF)
- **RNF01 — Linguagem:** o sistema deve ser desenvolvido em Java.
- **RNF02 — Interface:** o sistema deve possuir interface desktop funcional, construída com Swing.
- **RNF03 — Implementação:** a BST deve ser implementada manualmente, com nós e referências para os filhos esquerdo e direito, sem utilizar coleções prontas como estrutura central.
- **RNF04 — Desempenho:** inserção, busca e remoção possuem custo O(h), em que h é a altura da árvore; em uma árvore balanceada, o custo é O(log n), e no pior caso, O(n). Percursos e cálculo da altura percorrem os nós em O(n).
- **RNF05 — Validação:** entradas inválidas, códigos duplicados e buscas ou remoções de chaves inexistentes devem ser tratados sem encerramento inesperado do programa.
- **RNF06 — Usabilidade:** a interface deve apresentar operações identificadas e mensagens de confirmação ou erro.
- **RNF07 — Portabilidade:** o programa deve executar em ambientes com JDK 17 ou superior e interface gráfica compatível com Swing.

## 4. Manual do Usuário

### 4.1 Executar
1. Instale o JDK 17 ou superior.
2. Abra o projeto em uma IDE Java.
3. Execute a classe `br.com.bstprodutos.Main`.

### 4.2 Cadastrar
1. Informe um código inteiro.
2. Informe o nome do produto.
3. Informe o preço, usando ponto ou vírgula como separador decimal.
4. Clique em **Cadastrar**.
5. O produto será incluído na árvore e a tabela será atualizada em ordem crescente.

### 4.3 Buscar
1. Informe o código no campo Código.
2. Clique em **Buscar**.
3. O sistema exibirá os dados do produto ou informará que não foi encontrado.

### 4.4 Remover
1. Informe o código do produto.
2. Clique em **Remover**.
3. O sistema removerá o nó e atualizará a visualização. Na remoção de nó com dois filhos, será utilizado o sucessor em-ordem.

### 4.5 Consultar percursos
Clique em **Pré-ordem**, **Em-ordem** ou **Pós-ordem** para visualizar a sequência correspondente.

### 4.6 Consultar mínimo, máximo e altura
- **Menor código:** apresenta o produto mais à esquerda da árvore.
- **Maior código:** apresenta o produto mais à direita da árvore.
- **Altura:** informa a quantidade de níveis. Árvore vazia tem altura 0 e árvore com apenas a raiz tem altura 1.

### 4.7 Visualizar árvore
A área à direita da janela apresenta os nós em formato hierárquico. A tabela apresenta os produtos em ordem crescente.

## 5. Plano básico de testes
1. Cadastrar códigos 50, 30 e 70; verificar a ordem crescente 30, 50, 70.
2. Tentar cadastrar novamente o código 50; verificar mensagem de duplicidade.
3. Buscar o código 30; verificar os dados apresentados.
4. Buscar um código inexistente; verificar mensagem de não encontrado.
5. Remover um nó folha.
6. Montar uma árvore em que o nó removido tenha apenas um filho e testar a remoção.
7. Montar uma árvore em que o nó removido tenha dois filhos e testar a substituição pelo sucessor em-ordem.
8. Conferir os três percursos, mínimo, máximo e altura.
9. Tentar cadastrar preço negativo, preço não numérico e nome vazio; verificar as validações.

## 6. Limitações
Os dados são armazenados somente na memória durante a execução. O fechamento do programa apaga os cadastros. A BST não é auto-balanceada; portanto, operações podem chegar a O(n) no pior caso.
