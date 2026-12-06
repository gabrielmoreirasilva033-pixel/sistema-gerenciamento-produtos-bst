package br.com.bstprodutos.ui;

import br.com.bstprodutos.estrutura.ArvoreBST;
import br.com.bstprodutos.model.Produto;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.NumberFormat;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Locale;

public class TelaPrincipal extends JFrame {
    private final ArvoreBST arvore = new ArvoreBST();
    private final JTextField campoCodigo = new JTextField(8);
    private final JTextField campoNome = new JTextField(16);
    private final JTextField campoPreco = new JTextField(8);
    private final DefaultTableModel modelo = new DefaultTableModel(
            new Object[]{"Código", "Nome", "Preço (R$)"}, 0) {
        @Override public boolean isCellEditable(int row, int column) { return false; }
    };
    private final JTable tabela = new JTable(modelo);
    private final PainelArvore areaArvore = new PainelArvore();
    private final JLabel status = new JLabel("Informe os dados para cadastrar um produto.");

    public TelaPrincipal() {
        super("Sistema de Produtos - Árvore Binária de Busca (BST)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 570);
        setMinimumSize(new Dimension(760, 500));
        setLocationRelativeTo(null);
        montarInterface();
        atualizarVisualizacao();
    }

    private void montarInterface() {
        JPanel principal = new JPanel(new BorderLayout(10, 10));
        principal.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        setContentPane(principal);

        JLabel titulo = new JLabel("GERENCIAMENTO DE PRODUTOS — BST");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 20));
        principal.add(titulo, BorderLayout.NORTH);

        JPanel centro = new JPanel(new GridLayout(1, 2, 10, 0));
        principal.add(centro, BorderLayout.CENTER);

        JPanel esquerda = new JPanel(new BorderLayout(6, 6));
        esquerda.setBorder(BorderFactory.createTitledBorder("Cadastro e operações"));
        centro.add(esquerda);

        JPanel formulario = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 4, 4, 4);
        c.anchor = GridBagConstraints.WEST;
        adicionarCampo(formulario, c, 0, "Código:", campoCodigo);
        adicionarCampo(formulario, c, 1, "Nome:", campoNome);
        adicionarCampo(formulario, c, 2, "Preço:", campoPreco);

        JPanel botoes = new JPanel(new GridLayout(0, 2, 6, 6));
        JButton inserir = new JButton("Cadastrar");
        JButton buscar = new JButton("Buscar");
        JButton remover = new JButton("Remover");
        JButton minimo = new JButton("Menor código");
        JButton maximo = new JButton("Maior código");
        JButton altura = new JButton("Altura");
        JButton pre = new JButton("Pré-ordem");
        JButton em = new JButton("Em-ordem");
        JButton pos = new JButton("Pós-ordem");
        JButton limpar = new JButton("Limpar campos");

        inserir.addActionListener(e -> cadastrar());
        buscar.addActionListener(e -> buscar());
        remover.addActionListener(e -> remover());
        minimo.addActionListener(e -> mostrarExtremo(true));
        maximo.addActionListener(e -> mostrarExtremo(false));
        altura.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "Altura atual da árvore: " + arvore.altura(), "Altura", JOptionPane.INFORMATION_MESSAGE));
        pre.addActionListener(e -> mostrarPercurso("Pré-ordem", arvore.preOrdem()));
        em.addActionListener(e -> mostrarPercurso("Em-ordem", arvore.emOrdem()));
        pos.addActionListener(e -> mostrarPercurso("Pós-ordem", arvore.posOrdem()));
        limpar.addActionListener(e -> limparCampos());

        for (JButton b : new JButton[]{inserir, buscar, remover, minimo, maximo, altura, pre, em, pos, limpar}) {
            botoes.add(b);
        }

        JPanel topoEsquerda = new JPanel(new BorderLayout());
        topoEsquerda.add(formulario, BorderLayout.NORTH);
        topoEsquerda.add(botoes, BorderLayout.CENTER);
        esquerda.add(topoEsquerda, BorderLayout.NORTH);

        tabela.setFillsViewportHeight(true);
        esquerda.add(new JScrollPane(tabela), BorderLayout.CENTER);

        JPanel direita = new JPanel(new BorderLayout(6, 6));
        direita.setBorder(BorderFactory.createTitledBorder("Visualização hierárquica da BST"));
        centro.add(direita);
        areaArvore.setBackground(Color.WHITE);
        direita.add(new JScrollPane(areaArvore), BorderLayout.CENTER);

        status.setBorder(BorderFactory.createEmptyBorder(5, 2, 0, 2));
        principal.add(status, BorderLayout.SOUTH);
    }

    private void adicionarCampo(JPanel painel, GridBagConstraints c, int linha, String rotulo, JTextField campo) {
        c.gridx = 0; c.gridy = linha;
        painel.add(new JLabel(rotulo), c);
        c.gridx = 1;
        painel.add(campo, c);
    }

    private int lerCodigo() {
        try {
            return Integer.parseInt(campoCodigo.getText().trim());
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Informe um código inteiro válido.");
        }
    }

    private void cadastrar() {
        try {
            int codigo = lerCodigo();
            String nome = campoNome.getText().trim();
            if (nome.isEmpty()) throw new IllegalArgumentException("Informe o nome do produto.");
            double preco = Double.parseDouble(campoPreco.getText().trim().replace(",", "."));
            if (!Double.isFinite(preco) || preco < 0) throw new IllegalArgumentException("O preço deve ser um número válido e não negativo.");
            if (!arvore.inserir(new Produto(codigo, nome, preco))) {
                throw new IllegalArgumentException("Já existe um produto com esse código.");
            }
            atualizarVisualizacao();
            status.setText("Produto cadastrado com sucesso.");
            limparCampos();
        } catch (IllegalArgumentException ex) {
            erro(ex.getMessage());
        }
    }

    private void buscar() {
        try {
            Produto p = arvore.buscar(lerCodigo());
            if (p == null) {
                status.setText("Produto não encontrado.");
                JOptionPane.showMessageDialog(this, "Nenhum produto encontrado para esse código.");
            } else {
                status.setText("Produto encontrado: " + p.getNome());
                JOptionPane.showMessageDialog(this, detalhes(p), "Resultado da busca", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (IllegalArgumentException ex) { erro(ex.getMessage()); }
    }

    private void remover() {
        try {
            int codigo = lerCodigo();
            if (arvore.remover(codigo)) {
                atualizarVisualizacao();
                status.setText("Produto removido com sucesso.");
            } else {
                status.setText("Produto não encontrado para remoção.");
                JOptionPane.showMessageDialog(this, "Não existe produto com esse código.");
            }
        } catch (IllegalArgumentException ex) { erro(ex.getMessage()); }
    }

    private void mostrarExtremo(boolean menor) {
        Produto p = menor ? arvore.consultarMinimo() : arvore.consultarMaximo();
        if (p == null) {
            JOptionPane.showMessageDialog(this, "A árvore está vazia.");
        } else {
            JOptionPane.showMessageDialog(this, detalhes(p),
                    menor ? "Menor código" : "Maior código", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void mostrarPercurso(String nome, List<Produto> produtos) {
        if (produtos.isEmpty()) {
            JOptionPane.showMessageDialog(this, "A árvore está vazia.");
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (Produto p : produtos) sb.append(p.getCodigo()).append(" - ").append(p.getNome()).append('\n');
        JTextArea area = new JTextArea(sb.toString(), 12, 32);
        area.setEditable(false);
        JOptionPane.showMessageDialog(this, new JScrollPane(area), nome, JOptionPane.INFORMATION_MESSAGE);
    }

    private String detalhes(Produto p) {
        NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
        return "Código: " + p.getCodigo() + "\nNome: " + p.getNome() + "\nPreço: " + nf.format(p.getPreco());
    }

    private void atualizarVisualizacao() {
        modelo.setRowCount(0);
        NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
        for (Produto p : arvore.emOrdem()) {
            modelo.addRow(new Object[]{p.getCodigo(), p.getNome(), nf.format(p.getPreco())});
        }
        areaArvore.setNos(arvore.obterNosVisualizacao());
    }

    private void limparCampos() {
        campoCodigo.setText("");
        campoNome.setText("");
        campoPreco.setText("");
        campoCodigo.requestFocus();
    }

    private void erro(String mensagem) {
        status.setText("Erro: " + mensagem);
        JOptionPane.showMessageDialog(this, mensagem, "Entrada inválida", JOptionPane.WARNING_MESSAGE);
    }

    /** Painel que desenha os nós e as ligações da BST, sem alterar sua lógica. */
    private static class PainelArvore extends JPanel {
        private List<ArvoreBST.NoVisual> nos = new ArrayList<>();
        private final int raio = 23;
        private final int espacamentoX = 76;
        private final int espacamentoY = 92;
        private final int margem = 45;

        PainelArvore() {
            setBackground(Color.WHITE);
            setPreferredSize(new Dimension(650, 430));
        }

        void setNos(List<ArvoreBST.NoVisual> novosNos) {
            nos = new ArrayList<>(novosNos);
            int largura = Math.max(650, margem * 2 + Math.max(1, nos.size()) * espacamentoX);
            int altura = Math.max(430, margem * 2 + (arvoreAltura() + 1) * espacamentoY);
            setPreferredSize(new Dimension(largura, altura));
            revalidate();
            repaint();
        }

        private int arvoreAltura() {
            int maior = 0;
            for (ArvoreBST.NoVisual no : nos) maior = Math.max(maior, no.profundidade);
            return maior;
        }

        private Point ponto(ArvoreBST.NoVisual no) {
            int total = Math.max(1, nos.size());
            int x = margem + (no.ordemEmOrdem + 1) * Math.max(espacamentoX, (getWidth() - 2*margem)/(total+1));
            int y = margem + raio + no.profundidade * espacamentoY;
            return new Point(x, y);
        }

        @Override protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            if (nos.isEmpty()) {
                g2.setColor(new Color(120, 130, 145));
                String msg = "Árvore vazia — cadastre um produto para começar";
                FontMetrics fm = g2.getFontMetrics();
                g2.drawString(msg, Math.max(15, (getWidth()-fm.stringWidth(msg))/2), getHeight()/2);
                g2.dispose();
                return;
            }

            Map<Integer, ArvoreBST.NoVisual> porCodigo = new HashMap<>();
            for (ArvoreBST.NoVisual no : nos) porCodigo.put(no.codigo, no);

            // Desenha primeiro as conexões para que fiquem atrás dos nós.
            g2.setStroke(new BasicStroke(2.0f));
            g2.setColor(new Color(150, 164, 180));
            for (ArvoreBST.NoVisual no : nos) {
                if (no.codigoPai != null) {
                    ArvoreBST.NoVisual pai = porCodigo.get(no.codigoPai);
                    if (pai != null) {
                        Point a = ponto(pai), b = ponto(no);
                        g2.drawLine(a.x, a.y, b.x, b.y);
                    }
                }
            }

            for (ArvoreBST.NoVisual no : nos) {
                Point p = ponto(no);
                g2.setColor(new Color(36, 112, 190));
                g2.fillOval(p.x-raio, p.y-raio, raio*2, raio*2);
                g2.setColor(new Color(20, 76, 135));
                g2.setStroke(new BasicStroke(1.5f));
                g2.drawOval(p.x-raio, p.y-raio, raio*2, raio*2);
                g2.setColor(Color.WHITE);
                g2.setFont(new Font("SansSerif", Font.BOLD, 14));
                String codigo = String.valueOf(no.codigo);
                FontMetrics fm = g2.getFontMetrics();
                g2.drawString(codigo, p.x-fm.stringWidth(codigo)/2, p.y+5);

                g2.setColor(new Color(55, 65, 80));
                g2.setFont(new Font("SansSerif", Font.PLAIN, 12));
                String nome = no.nome;
                int max = 15;
                if (nome.length() > max) nome = nome.substring(0, max-1) + "…";
                fm = g2.getFontMetrics();
                g2.drawString(nome, p.x-fm.stringWidth(nome)/2, p.y+raio+17);
            }
            g2.dispose();
        }
    }

}
