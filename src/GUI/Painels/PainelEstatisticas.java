package GUI.Painels;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import GUI.MetodosComponentesLayout.JanelaPrincipal;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import Sistema.ConceitosVerbos.Look;
import Sistema.Gestores.GerenciadorEstatisticas;
import Sistema.vestimentas.ItemVestuarioAb;

public class PainelEstatisticas extends JPanel {
    private static final long serialVersionUID = 1L;
    private GerenciadorEstatisticas gerenciador;
    private JLabel labelTotalRoupas;
    private JLabel labelTotalLooks;
    private JLabel labelRoupasEmprestadas;
    private JLabel labelTotalLavagens;
    private DefaultTableModel modeloRoupasMaisUsadas;
    private DefaultTableModel modeloRoupasMenosUsadas;
    private DefaultTableModel modeloLooksMaisUsados;
    private DefaultTableModel modeloLooksMenosUsados;
    private DefaultTableModel modeloEmprestimos;
    
    public PainelEstatisticas(GerenciadorEstatisticas gerenciador) {
        this.gerenciador = gerenciador;
        configurarPainel();
        criarInterface();
    }
    
    private void configurarPainel() {
        setLayout(new BorderLayout());
        setBackground(JanelaPrincipal.getCorFundo());
    }
    
    private void criarInterface() {
        JPanel cabecalho = criarCabecalho();
        add(cabecalho, BorderLayout.NORTH);
        
        JTabbedPane abas = new JTabbedPane();
        abas.setBackground(JanelaPrincipal.getCorFundo());
        abas.setFont(JanelaPrincipal.criarFonteUnicode(Font.PLAIN, 14));
        abas.addTab("📊 Visão Geral", criarPainelVisaoGeral());
        abas.addTab("👕 Estatísticas de Roupas", criarPainelEstatisticasRoupas());
        abas.addTab("✨ Estatísticas de Looks", criarPainelEstatisticasLooks());
        abas.addTab("🤝 Empréstimos", criarPainelEmprestimos());
        add(abas, BorderLayout.CENTER);
    }
    
    private JPanel criarCabecalho() {
        JPanel cabecalho = new JPanel(new BorderLayout());
        cabecalho.setBackground(JanelaPrincipal.getVermelho());
        cabecalho.setBorder(new EmptyBorder(25, 30, 25, 30));
        
        JLabel titulo = new JLabel("📊 Estatísticas do Vestuário");
        titulo.setFont(JanelaPrincipal.criarFonteUnicode(Font.BOLD, 24));
        titulo.setForeground(JanelaPrincipal.getBranco());
        cabecalho.add(titulo, BorderLayout.WEST);
        
        return cabecalho;
    }
    
    private JPanel criarPainelVisaoGeral() {
        JPanel painel = new JPanel();
        painel.setLayout(new BoxLayout(painel, BoxLayout.Y_AXIS));
        painel.setBackground(JanelaPrincipal.getCorFundo());
        painel.setBorder(new EmptyBorder(30, 30, 30, 30));

        JPanel painelCards = new JPanel(new GridLayout(2, 2, 25, 25));
        painelCards.setBackground(JanelaPrincipal.getCorFundo());
        painelCards.setMaximumSize(new Dimension(900, 350));
        
        int totalRoupas = gerenciador.getTotalRoupas();
        painelCards.add(criarCardEstatistica("Total de Roupas", String.valueOf(totalRoupas), "👕", JanelaPrincipal.getCorSecundaria(), true));
        
        int totalLooks = gerenciador.getTotalLooks();
        painelCards.add(criarCardEstatistica("Total de Looks", String.valueOf(totalLooks), "✨", JanelaPrincipal.getAzul(), false));
        
        int roupasEmprestadas = gerenciador.getRoupasEmprestadas().size();
        painelCards.add(criarCardEstatistica("Roupas Emprestadas", String.valueOf(roupasEmprestadas), "🤝", JanelaPrincipal.getLaranja(), false));

        int totalLavagens = gerenciador.getTotalLavagens();
        painelCards.add(criarCardEstatistica("Total de Lavagens", String.valueOf(totalLavagens), "🧺", JanelaPrincipal.getVermelho(), false));
        
        painel.add(painelCards);
        painel.add(Box.createVerticalGlue());
        
        return painel;
    }
    
    private JPanel criarCardEstatistica(String titulo, String valor, String icone, Color cor, boolean isRoupas) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(JanelaPrincipal.getBranco());
        card.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(JanelaPrincipal.getCorFundoEscuro(), 1),new EmptyBorder(25, 25, 25, 25)));
        
        card.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                card.setBackground(JanelaPrincipal.getCorFundo());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                card.setBackground(JanelaPrincipal.getBranco());
            }
        }
        );
        
        JLabel labelIcone = new JLabel(icone);
        labelIcone.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 40));
        labelIcone.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(labelIcone);
        card.add(Box.createVerticalStrut(15));
        
        JLabel labelValor = new JLabel(valor);
        labelValor.setFont(new Font("Segoe UI", Font.BOLD, 32));
        labelValor.setForeground(cor);
        labelValor.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(labelValor);
        
        if (isRoupas) {
            labelTotalRoupas = labelValor;
        } else if ("Total de Looks".equals(titulo)) {
            labelTotalLooks = labelValor;
        } else if ("Roupas Emprestadas".equals(titulo)) {
            labelRoupasEmprestadas = labelValor;
        } else if ("Total de Lavagens".equals(titulo)) {
            labelTotalLavagens = labelValor;
        }
        
        card.add(Box.createVerticalStrut(8));
        
        JLabel labelTitulo = new JLabel(titulo);
        labelTitulo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        labelTitulo.setForeground(JanelaPrincipal.getTextoEscuro());
        labelTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(labelTitulo);
        
        return card;
    }
    
    private JPanel criarPainelEstatisticasRoupas() {
        JPanel painel = new JPanel(new BorderLayout());
        painel.setBackground(JanelaPrincipal.getCorFundo());
        painel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        JPanel painelControles = new JPanel(new FlowLayout(FlowLayout.LEFT));
        painelControles.setBackground(JanelaPrincipal.getCorFundo());
        
        JLabel labelLimite = new JLabel("Mostrar top:");
        labelLimite.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        painelControles.add(labelLimite);
        
        JSpinner spinnerLimite = new JSpinner(new SpinnerNumberModel(10, 1, 50, 1));
        spinnerLimite.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        painelControles.add(spinnerLimite);
        
        JButton botaoAtualizar = JanelaPrincipal.criarBotaoEstilizado("🔄 Atualizar", JanelaPrincipal.getCorSecundaria());
        painelControles.add(botaoAtualizar);
        painel.add(painelControles, BorderLayout.NORTH);
        
        JPanel painelTabelas = new JPanel(new GridLayout(1, 2, 15, 0));
        painelTabelas.setBackground(JanelaPrincipal.getCorFundo());
        
        JPanel painelMaisUsados = new JPanel(new BorderLayout());
        painelMaisUsados.setBackground(JanelaPrincipal.getBranco());
        painelMaisUsados.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(JanelaPrincipal.getCorFundoEscuro()),"🏆 Roupas Mais Usadas",0, 0, JanelaPrincipal.criarFonteUnicode(Font.BOLD, 14)
        ));
        
        String[] colunas = {"ID", "Tipo", "Cor", "Usos"};
        modeloRoupasMaisUsadas = new DefaultTableModel(colunas, 0) {
            private static final long serialVersionUID = 1L;
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable tabelaMaisUsados = new JTable(modeloRoupasMaisUsadas);
        estilizarTabela(tabelaMaisUsados);
        
        painelMaisUsados.add(new JScrollPane(tabelaMaisUsados), BorderLayout.CENTER);
        painelTabelas.add(painelMaisUsados);
        JPanel painelMenosUsados = new JPanel(new BorderLayout());
        painelMenosUsados.setBackground(JanelaPrincipal.getBranco());
        painelMenosUsados.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(JanelaPrincipal.getCorFundoEscuro()),"📉 Roupas Menos Usadas",0, 0, JanelaPrincipal.criarFonteUnicode(Font.BOLD, 14)));
        
        modeloRoupasMenosUsadas = new DefaultTableModel(colunas, 0) {
            private static final long serialVersionUID = 1L;
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable tabelaMenosUsados = new JTable(modeloRoupasMenosUsadas);
        estilizarTabela(tabelaMenosUsados);
        
        painelMenosUsados.add(new JScrollPane(tabelaMenosUsados), BorderLayout.CENTER);
        painelTabelas.add(painelMenosUsados);
        painel.add(painelTabelas, BorderLayout.CENTER);
        
        botaoAtualizar.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {
                atualizarTabelasRoupas((Integer) spinnerLimite.getValue());
            }
        });
        botaoAtualizar.doClick();
        return painel;
    }
    
    private JPanel criarPainelEstatisticasLooks() {
        JPanel painel = new JPanel(new BorderLayout());
        painel.setBackground(JanelaPrincipal.getCorFundo());
        painel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        JPanel painelControles = new JPanel(new FlowLayout(FlowLayout.LEFT));
        painelControles.setBackground(JanelaPrincipal.getCorFundo());
        
        JLabel labelLimite = new JLabel("Mostrar top:");
        labelLimite.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        painelControles.add(labelLimite);
        
        JSpinner spinnerLimite = new JSpinner(new SpinnerNumberModel(10, 1, 50, 1));
        spinnerLimite.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        painelControles.add(spinnerLimite);
        
        JButton botaoAtualizar = JanelaPrincipal.criarBotaoEstilizado("🔄 Atualizar", JanelaPrincipal.getAzul());
        painelControles.add(botaoAtualizar);
        painel.add(painelControles, BorderLayout.NORTH);
        
        JPanel painelTabelas = new JPanel(new GridLayout(1, 2, 15, 0));
        painelTabelas.setBackground(JanelaPrincipal.getCorFundo());
        
        JPanel painelMaisUsados = new JPanel(new BorderLayout());
        painelMaisUsados.setBackground(JanelaPrincipal.getBranco());
        painelMaisUsados.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(JanelaPrincipal.getCorFundoEscuro()),"🏆 Looks Mais Usados",0, 0, JanelaPrincipal.criarFonteUnicode(Font.BOLD, 14)));
        
        String[] colunas = {"ID", "Nome", "Descrição", "Usos"};
        modeloLooksMaisUsados = new DefaultTableModel(colunas, 0) {
            private static final long serialVersionUID = 1L;
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable tabelaMaisUsados = new JTable(modeloLooksMaisUsados);
        estilizarTabela(tabelaMaisUsados);
        
        painelMaisUsados.add(new JScrollPane(tabelaMaisUsados), BorderLayout.CENTER);
        painelTabelas.add(painelMaisUsados);
        
        JPanel painelMenosUsados = new JPanel(new BorderLayout());
        painelMenosUsados.setBackground(JanelaPrincipal.getBranco());
        painelMenosUsados.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(JanelaPrincipal.getCorFundoEscuro()),"📉 Looks Menos Usados",0, 0, JanelaPrincipal.criarFonteUnicode(Font.BOLD, 14)));
        
        modeloLooksMenosUsados = new DefaultTableModel(colunas, 0) {
            private static final long serialVersionUID = 1L;
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable tabelaMenosUsados = new JTable(modeloLooksMenosUsados);
        estilizarTabela(tabelaMenosUsados);
        painelMenosUsados.add(new JScrollPane(tabelaMenosUsados), BorderLayout.CENTER);
        painelTabelas.add(painelMenosUsados);
        painel.add(painelTabelas, BorderLayout.CENTER);
        
        botaoAtualizar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                atualizarTabelasLooks((Integer) spinnerLimite.getValue());
            }
        });
        botaoAtualizar.doClick();
        return painel;
    }
    
    private JPanel criarPainelEmprestimos() {
        JPanel painel = new JPanel(new BorderLayout());
        painel.setBackground(JanelaPrincipal.getCorFundo());
        painel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        JLabel titulo = new JLabel("🤝 Roupas Emprestadas");
        titulo.setFont(JanelaPrincipal.criarFonteUnicode(Font.BOLD, 18));
        titulo.setForeground(JanelaPrincipal.getLaranja());
        titulo.setBorder(new EmptyBorder(0, 0, 20, 0));
        painel.add(titulo, BorderLayout.NORTH);
        
        String[] colunas = {"ID", "Tipo", "Cor", "Emprestado Para", "Data Empréstimo"};
        modeloEmprestimos = new DefaultTableModel(colunas, 0) {
            private static final long serialVersionUID = 1L;
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable tabelaEmprestimos = new JTable(modeloEmprestimos);
        estilizarTabela(tabelaEmprestimos);
        
        JScrollPane scrollPane = new JScrollPane(tabelaEmprestimos);
        scrollPane.setBackground(JanelaPrincipal.getBranco());
        scrollPane.getViewport().setBackground(JanelaPrincipal.getBranco());
        scrollPane.setBorder(BorderFactory.createLineBorder(JanelaPrincipal.getCorFundoEscuro()));
        painel.add(scrollPane, BorderLayout.CENTER);
        
        JPanel painelBotao = new JPanel(new FlowLayout());
        painelBotao.setBackground(JanelaPrincipal.getCorFundo());
        
        JButton botaoAtualizar = JanelaPrincipal.criarBotaoEstilizado("🔄 Atualizar", JanelaPrincipal.getLaranja());
        botaoAtualizar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                atualizarTabelaEmprestimos();
            }
        });
        
        painelBotao.add(botaoAtualizar);
        painel.add(painelBotao, BorderLayout.SOUTH);
        botaoAtualizar.doClick();
        return painel;
    }
    
    private void estilizarTabela(JTable tabela) {
        tabela.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tabela.setRowHeight(28);
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabela.getTableHeader().setBackground(JanelaPrincipal.getCorFundoEscuro());
        tabela.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        tabela.setGridColor(JanelaPrincipal.getCorFundoEscuro());
        tabela.setSelectionBackground(JanelaPrincipal.getCorAccent());
    }

    public void atualizarEstatisticas() {
        if (labelTotalRoupas != null) {
            labelTotalRoupas.setText(String.valueOf(gerenciador.getTotalRoupas()));
        }
        if (labelTotalLooks != null) {
            labelTotalLooks.setText(String.valueOf(gerenciador.getTotalLooks()));
        }
        if (labelRoupasEmprestadas != null) {
            labelRoupasEmprestadas.setText(String.valueOf(gerenciador.getRoupasEmprestadas().size()));
        }
        if (labelTotalLavagens != null) {
            labelTotalLavagens.setText(String.valueOf(gerenciador.getTotalLavagens()));
        }
        atualizarTabelasRoupas(10);
        atualizarTabelasLooks(10);
        atualizarTabelaEmprestimos();
    }
    
    private void atualizarTabelasRoupas(int limite) {
        if (modeloRoupasMaisUsadas != null) {
            modeloRoupasMaisUsadas.setRowCount(0);
            List<ItemVestuarioAb> maisUsados = gerenciador.getRoupasMaisUsadas(limite);
            for (ItemVestuarioAb roupa : maisUsados) {
                Object[] linha = {roupa.getId(), roupa.getTipo(), roupa.getCor(), roupa.getQuantidadeUsos()};
                modeloRoupasMaisUsadas.addRow(linha);
            }
        }
        
        if (modeloRoupasMenosUsadas != null) {
            modeloRoupasMenosUsadas.setRowCount(0);
            List<ItemVestuarioAb> menosUsados = gerenciador.getRoupasMenosUsadas(limite);
            for (ItemVestuarioAb roupa : menosUsados) {
                Object[] linha = {roupa.getId(), roupa.getTipo(), roupa.getCor(), roupa.getQuantidadeUsos()};
                modeloRoupasMenosUsadas.addRow(linha);
            }
        }
    }
    
    private void atualizarTabelasLooks(int limite) {
        if (modeloLooksMaisUsados != null) {
            modeloLooksMaisUsados.setRowCount(0);
            List<Look> maisUsados = gerenciador.getLooksMaisUsados(limite);
            for (Look look : maisUsados) {
                Object[] linha = {look.getId(), look.getNome(), look.getDescricao(), look.getQuantidadeUsos()};
                modeloLooksMaisUsados.addRow(linha);
            }
        }
        
        if (modeloLooksMenosUsados != null) {
            modeloLooksMenosUsados.setRowCount(0);
            List<Look> menosUsados = gerenciador.getLooksMenosUsados(limite);
            for (Look look : menosUsados) {
                Object[] linha = {look.getId(), look.getNome(), look.getDescricao(), look.getQuantidadeUsos()};
                modeloLooksMenosUsados.addRow(linha);
            }
        }
    }
    
    private void atualizarTabelaEmprestimos() {
        if (modeloEmprestimos != null) {
            modeloEmprestimos.setRowCount(0);
            List<ItemVestuarioAb> roupasEmprestadas = gerenciador.getRoupasEmprestadas();
            for (ItemVestuarioAb roupa : roupasEmprestadas) {
                Object[] linha = {
                    roupa.getId(),
                    roupa.getTipo(),
                    roupa.getCor(),
                    roupa.getNomeEmprestario(),
                    roupa.getDataEmprestimo()
                };
                modeloEmprestimos.addRow(linha);
            }
        }
    }
}