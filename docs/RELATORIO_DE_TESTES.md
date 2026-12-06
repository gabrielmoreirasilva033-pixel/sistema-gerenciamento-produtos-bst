# Relatório de execução dos testes da BST

## 1. Identificação
**Projeto:** Sistema de Gerenciamento de Produtos — Árvore Binária de Busca (BST)  
**Tecnologia:** Java  
**Interface:** Java Swing

## 2. Resultado registrado
Na execução do arquivo `EXECUTAR_TESTES.bat`, a janela do Prompt de Comando apresentou **“Resultado: 31 verificações aprovadas”** e “Testes finalizados”. Este relatório registra o resultado mostrado na execução realizada pelo grupo; não substitui a repetição em outro ambiente.

## 3. Verificações legíveis na captura
A captura apresentada pelo grupo permite ler 26 descrições individuais:

| Nº | Verificação | Resultado |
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

**Transparência:** a captura informa 31 aprovações, mas permite ler somente 26 nomes de verificações. As outras cinco não são especificadas aqui para evitar inventar resultados.

## 4. Verificação visual da interface
Nas capturas fornecidas pelo grupo foi possível observar a janela principal, campos de código/nome/preço, botões de operações, tabela de produtos e representação hierárquica da BST. Também foi exibida mensagem de confirmação de cadastro. Essas imagens comprovam a abertura e a apresentação da interface, não todos os fluxos manuais possíveis.

## 5. Conclusão
Na execução registrada, o programa de testes informou 31 verificações aprovadas. As 26 descrições legíveis abrangem inserção, busca, percursos, mínimo, máximo, altura, remoção em diferentes situações e dados utilizados na visualização.

## 6. Limitações conhecidas
- Os dados ficam somente em memória e são perdidos ao encerrar a aplicação.
- A BST não realiza balanceamento automático.
- A captura não identifica individualmente cinco das 31 verificações aprovadas.

## 7. Evidências visuais

### Interface gráfica
![Interface do sistema](interface-sistema.png.webp)

### Execução dos testes automatizados
![Execução dos testes automatizados](testes-automatizados.png.webp)
