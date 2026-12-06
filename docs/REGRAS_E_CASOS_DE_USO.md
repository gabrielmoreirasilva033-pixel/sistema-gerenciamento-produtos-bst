# Regras de negócio e casos de uso

## 1. Objetivo
Este documento complementa `DOCUMENTACAO.md`, detalhando regras observáveis e cenários de utilização do Sistema de Gerenciamento de Produtos — BST.

## 2. Ator
**Usuário:** pessoa que utiliza a interface para cadastrar, consultar, remover produtos e visualizar a árvore.

## 3. Dados do produto
- **Código:** número inteiro e chave de ordenação.
- **Nome:** texto de identificação.
- **Preço:** valor numérico não negativo.

## 4. Regras de negócio
| Código | Regra |
|---|---|
| RN01 | O código deve ser um número inteiro válido. |
| RN02 | Não são permitidos códigos duplicados. |
| RN03 | O nome não pode ficar vazio. |
| RN04 | O preço deve ser numérico, finito e não negativo. |
| RN05 | Códigos menores ficam na subárvore esquerda. |
| RN06 | Códigos maiores ficam na subárvore direita. |
| RN07 | Busca e remoção utilizam o código. |
| RN08 | O percurso em-ordem apresenta códigos crescentes. |
| RN09 | Na remoção de nó com dois filhos, utiliza-se o sucessor em-ordem. |
| RN10 | Os dados ficam na memória durante a execução. |

## 5. Casos de uso

### UC01 — Cadastrar produto
**Pré-condição:** aplicação aberta.
1. Usuário informa código, nome e preço.
2. Seleciona **Cadastrar**.
3. Sistema valida os campos e tenta inserir o produto.
4. Se aceito, atualiza tabela e visualização e informa o cadastro.

**Alternativas:** código inválido, nome vazio, preço inválido/negativo ou código duplicado devem ser tratados com mensagem, sem cadastrar o produto.

### UC02 — Buscar produto
1. Usuário informa o código e seleciona **Buscar**.
2. Sistema procura na BST.
3. Se encontrar, apresenta os dados; caso contrário, informa que não encontrou.

### UC03 — Remover produto
1. Usuário informa o código e seleciona **Remover**.
2. Sistema procura e remove o produto.
3. Se removido, atualiza tabela e visualização.
4. Se não existir, informa que não há produto para remover.

### UC04 — Consultar menor, maior e altura
Usuário seleciona **Menor código**, **Maior código** ou **Altura**. O sistema apresenta o resultado da árvore atual. Para árvore vazia, informa ausência de elementos nas consultas de mínimo e máximo.

### UC05 — Visualizar percursos
Usuário seleciona **Pré-ordem**, **Em-ordem** ou **Pós-ordem**. O sistema apresenta a sequência correspondente.

### UC06 — Limpar campos
Ao selecionar **Limpar campos**, o sistema apaga os campos de entrada e devolve o foco ao campo de código, conforme comportamento implementado.

## 6. Critérios de aceitação
- Cadastro válido é incluído e aparece na tabela.
- Código duplicado é recusado.
- Busca existente apresenta o produto; busca inexistente informa ausência.
- Remoção atualiza a árvore e a interface.
- Percurso em-ordem apresenta códigos crescentes.
- Os três percursos e as consultas de mínimo, máximo e altura refletem a árvore atual.

## 7. Relação com a documentação principal
Os requisitos funcionais, não funcionais e o manual resumido estão em `DOCUMENTACAO.md`. Este arquivo complementa esse material e não declara funcionalidades que não estejam implementadas.
