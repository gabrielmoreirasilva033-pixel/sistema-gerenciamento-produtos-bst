# Especificação complementar: regras e casos de uso

## 1. Objetivo

Este documento complementa `DOCUMENTACAO.md`, detalhando as regras observáveis do Sistema de Gerenciamento de Produtos — BST e os principais cenários de uso da aplicação.

## 2. Atores

**Usuário:** pessoa que utiliza a interface gráfica para cadastrar, consultar e remover produtos e visualizar a árvore.

## 3. Dados de um produto

Cada produto possui:

- **Código:** número inteiro utilizado como chave na árvore;
- **Nome:** texto que identifica o produto;
- **Preço:** número decimal não negativo.

O código é único dentro da árvore e determina a posição do produto na BST.

## 4. Regras de negócio

| Código | Regra |
|---|---|
| RN01 | O código informado deve ser um número inteiro válido. |
| RN02 | Não é permitido cadastrar dois produtos com o mesmo código. |
| RN03 | O nome do produto não pode ficar vazio. |
| RN04 | O preço deve ser numérico, finito e maior ou igual a zero. |
| RN05 | Códigos menores que o código de um nó devem ser posicionados na subárvore esquerda. |
| RN06 | Códigos maiores que o código de um nó devem ser posicionados na subárvore direita. |
| RN07 | A busca e a remoção são realizadas pelo código do produto. |
| RN08 | A listagem em-ordem deve apresentar os produtos em ordem crescente de código. |
| RN09 | Ao remover um nó com dois filhos, a implementação utiliza o sucessor em-ordem. |
| RN10 | Os dados permanecem somente na memória durante a execução da aplicação. |

## 5. Casos de uso

### UC01 — Cadastrar produto

**Ator:** Usuário.

**Pré-condição:** a aplicação está aberta.

**Fluxo principal:**
1. O usuário informa código, nome e preço.
2. O usuário seleciona **Cadastrar**.
3. A aplicação valida os campos.
4. A árvore tenta inserir o produto usando o código como chave.
5. Se a inserção for aceita, a tabela e a visualização hierárquica são atualizadas.
6. A aplicação informa que o cadastro foi realizado.

**Fluxos alternativos:**
- Se o código não for inteiro, a aplicação informa que o código é inválido.
- Se o nome estiver vazio, a aplicação solicita o preenchimento.
- Se o preço não for numérico, não for finito ou for negativo, a aplicação informa o erro.
- Se o código já existir, o cadastro é recusado e a aplicação informa a duplicidade.

**Pós-condição:** o produto válido passa a fazer parte da árvore.

### UC02 — Buscar produto

**Ator:** Usuário.

**Fluxo principal:**
1. O usuário informa o código.
2. Seleciona **Buscar**.
3. A aplicação procura o código na BST.
4. Se encontrar, apresenta código, nome e preço.

**Fluxo alternativo:** se o código não existir, a aplicação informa que nenhum produto foi encontrado.

### UC03 — Remover produto

**Ator:** Usuário.

**Fluxo principal:**
1. O usuário informa o código.
2. Seleciona **Remover**.
3. A aplicação procura e remove o produto.
4. Se a remoção ocorrer, atualiza a tabela e a visualização da árvore.

**Fluxo alternativo:** se o código não existir, a aplicação informa que não há produto para remover.

### UC04 — Consultar informações da árvore

**Ator:** Usuário.

O usuário pode selecionar **Menor código**, **Maior código** ou **Altura**. A aplicação apresenta o resultado correspondente. Quando a árvore está vazia, informa que não há produto cadastrado para as consultas de mínimo e máximo.

### UC05 — Visualizar percursos

**Ator:** Usuário.

O usuário seleciona **Pré-ordem**, **Em-ordem** ou **Pós-ordem**. A aplicação apresenta a sequência de códigos e nomes na ordem correspondente. Se a árvore estiver vazia, informa que não há elementos para exibir.

### UC06 — Limpar campos

**Ator:** Usuário.

Ao selecionar **Limpar campos**, a aplicação apaga o conteúdo dos campos de código, nome e preço e devolve o foco ao campo de código.

## 6. Critérios de aceitação

- Um produto com dados válidos pode ser cadastrado.
- Um código duplicado é recusado.
- A busca de um código existente apresenta o produto correspondente.
- A busca de um código inexistente informa que não houve resultado.
- A remoção atualiza a estrutura e a visualização.
- A listagem em-ordem apresenta os códigos em ordem crescente.
- Os botões de percursos apresentam as sequências correspondentes.
- As consultas de menor código, maior código e altura retornam os resultados da árvore atual.

## 7. Relação com a documentação existente

Este arquivo complementa os requisitos funcionais, requisitos não funcionais e manual resumidos em `DOCUMENTACAO.md`. Não substitui o código-fonte nem afirma a existência de funcionalidades que não estejam implementadas.
