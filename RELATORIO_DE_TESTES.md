# Relatório de execução dos testes da BST

## 1. Identificação

**Projeto:** Sistema de Gerenciamento de Produtos — Árvore Binária de Busca (BST)  
**Tecnologia:** Java  
**Interface:** Java Swing  
**Estrutura avaliada:** Árvore Binária de Busca implementada no projeto.

## 2. Evidência da execução

Na execução do arquivo de testes automatizados `EXECUTAR_TESTES.bat`, a janela do Prompt de Comando apresentou a mensagem:

**“Resultado: 31 verificações aprovadas.”**

A tela também apresentou a mensagem “Testes finalizados”. Este relatório registra o resultado mostrado na execução realizada pelo grupo. Ele não substitui a repetição dos testes em outro computador nem representa, por si só, um teste formal de usabilidade.

## 3. Verificações aprovadas exibidas no terminal

A captura da execução apresentou as verificações abaixo como aprovadas:

| Nº | Verificação exibida | Resultado |
|---:|---|---|
| 1 | Insere primeira raiz | Aprovado |
| 2 | Insere nós à esquerda e à direita | Aprovado |
| 3 | Rejeita código duplicado | Aprovado |
| 4 | Busca retorna produto correto | Aprovado |
| 5 | Busca inexistente retorna null | Aprovado |
| 6 | Inserção null é rejeitada | Aprovado |
| 7 | Percurso em-ordem crescente | Aprovado |
| 8 | Percurso pré-ordem | Aprovado |
| 9 | Percurso pós-ordem | Aprovado |
| 10 | Consulta menor código | Aprovado |
| 11 | Consulta maior código | Aprovado |
| 12 | Altura de árvore com três níveis | Aprovado |
| 13 | Remove nó folha | Aprovado |
| 14 | BST permanece ordenada após remover folha | Aprovado |
| 15 | Não remove novamente código ausente | Aprovado |
| 16 | Remove nó com um filho | Aprovado |
| 17 | Filho é religado corretamente | Aprovado |
| 18 | Remove nó com dois filhos | Aprovado |
| 19 | Sucessor em-ordem substitui nó removido | Aprovado |
| 20 | Chave removida ausente e sucessor preservado | Aprovado |
| 21 | Remove raiz única | Aprovado |
| 22 | Árvore fica vazia após remover raiz única | Aprovado |
| 23 | Visualização contém todos os nós | Aprovado |
| 24 | Raiz da visualização não possui pai | Aprovado |
| 25 | Visualização identifica pai do filho esquerdo | Aprovado |
| 26 | Visualização identifica pai do filho direito | Aprovado |

**Atenção:** a captura disponibilizada permite ler 26 descrições individuais e informa o total de 31 verificações aprovadas. As cinco verificações restantes não foram identificadas individualmente neste registro e, por isso, não foram inventadas.

## 4. Resultado geral

**Resultado exibido pelo programa: 31 verificações aprovadas.**

As verificações legíveis na captura abrangem inserção, rejeição de duplicidade, busca, percursos, consultas de mínimo e máximo, altura, remoção de nós em diferentes situações e dados usados pela visualização da árvore.

## 5. Verificação manual complementar da interface

A aplicação gráfica também foi aberta pelo grupo. Nas capturas disponibilizadas, foi possível observar:

- janela principal com campos de código, nome e preço;
- botões para cadastro, busca, remoção e consultas;
- tabela com código, nome e preço;
- área de visualização hierárquica da BST;
- mensagem de confirmação após o cadastro;
- árvore desenhada com raiz, filhos e ligações.

As capturas comprovam a abertura da interface e a exibição de uma árvore com produtos. Não devem ser interpretadas como comprovação de que todos os fluxos manuais foram testados individualmente.

## 6. Conclusão

Na execução registrada, o programa de testes informou 31 verificações aprovadas. As verificações legíveis indicam que as operações centrais da BST e os dados utilizados pela visualização passaram pelos respectivos testes automatizados. A interface gráfica também foi aberta e apresentou a tabela e a representação hierárquica dos produtos.

## 7. Limitações observadas

- Os dados dos produtos ficam em memória durante a execução; não há persistência em arquivo ou banco de dados.
- A BST não realiza balanceamento automático.
- A captura do terminal não permite identificar individualmente cinco das 31 verificações aprovadas.
