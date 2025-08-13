package GUI.Painels;

import GUI.MetodosComponentesLayout.CatalogoComPaginacao;
import GUI.MetodosComponentesLayout.JanelaPrincipal;
import Sistema.ConceitosVerbos.Lavagem;
import Sistema.Gestores.GerenciadorLavagem;
import Sistema.Gestores.GerenciadorVestuario;
import Sistema.vestimentas.ItemVestuarioAb;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class PainelLavagem extends JPanel {
    private static final long serialVersionUID = 1L;
    private GerenciadorLavagem gerenciadorLavagem;
    private GerenciadorVestuario gerenciadorVestuario;
    private JTable tabela;
    private DefaultTableModel modeloTabela;
    private JPanel conteudoPrincipal;
    private JPanel painelBotoes;
    private boolean visualizacaoTabela = false;
    private Lavagem lavagemSelecionada = null;
    private JTextField campoBusca;
    
    public PainelLavagem(GerenciadorLavagem gerenciadorLavagem, GerenciadorVestuario gerenciadorVestuario) {
        this.gerenciadorLavagem = gerenciadorLavagem;
        this.gerenciadorVestuario = gerenciadorVestuario;
        configurarPainel();
        criarInterface();
        atualizarTabela();
    }
    
    private void configurarPainel() {
        setLayout(new BorderLayout());
        setBackground(JanelaPrincipal.getCorFundo());
    }
    
    private void criarInterface() {
        JPanel cabecalho = criarCabecalho();
        add(cabecalho, BorderLayout.NORTH);
        conteudoPrincipal = new JPanel(new BorderLayout());
        conteudoPrincipal.setBackground(JanelaPrincipal.getCorFundo());
        conteudoPrincipal.setBorder(new EmptyBorder(20, 30, 20, 30));
        
        JPanel painelControles = criarPainelControles();
        conteudoPrincipal.add(painelControles, BorderLayout.NORTH);
        criarTabela();
        JPanel painelCatalogo = criarCatalogoLavagens();
        conteudoPrincipal.add(painelCatalogo, BorderLayout.CENTER);
        painelBotoes = criarPainelBotoes();
        conteudoPrincipal.add(painelBotoes, BorderLayout.SOUTH);
        add(conteudoPrincipal, BorderLayout.CENTER);
    }
    
    private JPanel criarCabecalho() {
        JPanel cabecalho = new JPanel(new BorderLayout());
        cabecalho.setBackground(JanelaPrincipal.getLaranja());
        cabecalho.setBorder(new EmptyBorder(25, 30, 25, 30));
        
        JLabel titulo = new JLabel("🧺 Controle de Lavagem");
        titulo.setFont(JanelaPrincipal.criarFonteUnicode(Font.BOLD, 24));
        titulo.setForeground(JanelaPrincipal.getBranco());
        cabecalho.add(titulo, BorderLayout.WEST);
        
        return cabecalho;
    }
    
    private JPanel criarPainelControles() {
        JPanel painel = new JPanel(new BorderLayout());
        painel.setBackground(JanelaPrincipal.getCorFundo());
        painel.setBorder(new EmptyBorder(0, 0, 20, 0));
        
        JPanel painelBusca = new JPanel(new FlowLayout(FlowLayout.LEFT));
        painelBusca.setBackground(JanelaPrincipal.getCorFundo());
        
        JLabel labelBusca = new JLabel("🔍 Buscar:");
        labelBusca.setFont(JanelaPrincipal.criarFonteUnicode(Font.PLAIN, 14));
        labelBusca.setForeground(JanelaPrincipal.getTextoEscuro());
        painelBusca.add(labelBusca);
        
        campoBusca = new JTextField(25);
        campoBusca.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        campoBusca.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(JanelaPrincipal.getCorFundoEscuro()),new EmptyBorder(8, 12, 8, 12)));
        painelBusca.add(campoBusca);
        
        JButton botaoBuscar = JanelaPrincipal.criarBotaoEstilizado("Buscar", JanelaPrincipal.getLaranja());
        botaoBuscar.addActionListener(e -> buscarLavagens());
        painelBusca.add(botaoBuscar);
        
        JButton botaoLimpar = JanelaPrincipal.criarBotaoEstilizado("Limpar", JanelaPrincipal.getCorPrimaria());
        botaoLimpar.addActionListener(e -> limparBusca());
        painelBusca.add(botaoLimpar);
        painel.add(painelBusca, BorderLayout.WEST);

        JPanel painelVisualizacao = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        painelVisualizacao.setBackground(JanelaPrincipal.getCorFundo());
        
        String textoBotaoVisualizacao;
        if (visualizacaoTabela) {
            textoBotaoVisualizacao = "🖼️ Ver Catálogo";
        } else {
            textoBotaoVisualizacao = "📋 Ver Tabela";
        }
        JButton botaoAlternarVisualizacao = JanelaPrincipal.criarBotaoEstilizado(textoBotaoVisualizacao, JanelaPrincipal.getCorAccent());
        botaoAlternarVisualizacao.addActionListener(e -> alternarVisualizacao(botaoAlternarVisualizacao));
        painelVisualizacao.add(botaoAlternarVisualizacao);
        painel.add(painelVisualizacao, BorderLayout.EAST);
        
        return painel;
    }
    
    private void criarTabela() {
        String[] colunas = {"ID", "Data", "Quantidade de Roupas", "Observações"};
        modeloTabela = new DefaultTableModel(colunas, 0) {
            private static final long serialVersionUID = 1L;
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        tabela = new JTable(modeloTabela);
        tabela.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tabela.setRowHeight(30);
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabela.getTableHeader().setBackground(JanelaPrincipal.getCorFundoEscuro());
        tabela.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        tabela.setGridColor(JanelaPrincipal.getCorFundoEscuro());
        tabela.setSelectionBackground(JanelaPrincipal.getCorAccent());
    }
    
    private JPanel criarPainelBotoes() {
        JPanel painel = new JPanel(new FlowLayout());
        painel.setBackground(JanelaPrincipal.getCorFundo());
        painel.setBorder(new EmptyBorder(20, 0, 0, 0));
        
        JButton botaoNova = JanelaPrincipal.criarBotaoEstilizado("➕ Nova Lavagem", JanelaPrincipal.getLaranja());
        botaoNova.addActionListener(e -> criarNovaLavagem());
        painel.add(botaoNova);
        
        JButton botaoVisualizar = JanelaPrincipal.criarBotaoEstilizado("👁 Visualizar Roupas", new Color(46, 125, 50));
        botaoVisualizar.addActionListener(e -> visualizarLavagem());
        painel.add(botaoVisualizar);
        
        JButton botaoExcluir = JanelaPrincipal.criarBotaoEstilizado("🗑️ Excluir Lavagem", JanelaPrincipal.getVermelho());
        botaoExcluir.addActionListener(e -> excluirLavagemSelecionada());
        painel.add(botaoExcluir);
        
        return painel;
    }
    
    private void alternarVisualizacao(JButton botao) {
        visualizacaoTabela = !visualizacaoTabela;
        if (visualizacaoTabela) {
            botao.setText("🖼️ Ver Catálogo");
        } else {
            botao.setText("📋 Ver Tabela");
        }
        Component componenteCentral = ((BorderLayout) conteudoPrincipal.getLayout()).getLayoutComponent(BorderLayout.CENTER);
        if (componenteCentral != null) {
            conteudoPrincipal.remove(componenteCentral);
        }
        
        if (visualizacaoTabela) {
            JScrollPane scrollPane = new JScrollPane(tabela);
            scrollPane.setBackground(JanelaPrincipal.getBranco());
            scrollPane.getViewport().setBackground(JanelaPrincipal.getBranco());
            scrollPane.setBorder(BorderFactory.createLineBorder(JanelaPrincipal.getCorFundoEscuro()));
            conteudoPrincipal.add(scrollPane, BorderLayout.CENTER);
            atualizarTabela();
        } else {
            JPanel painelCatalogo = criarCatalogoLavagens();
            conteudoPrincipal.add(painelCatalogo, BorderLayout.CENTER);
        }
        conteudoPrincipal.revalidate();
        conteudoPrincipal.repaint();
    }
    
    private JPanel criarCatalogoLavagens() {
        CatalogoComPaginacao<Lavagem> catalogoPaginado = new CatalogoComPaginacao<>(this::criarCardLavagemPaginado, "🧺", "Nenhuma lavagem");
        List<Lavagem> lavagens = gerenciadorLavagem.listarTodasLavagens();
        catalogoPaginado.atualizarItens(lavagens);
        return catalogoPaginado;
    }
    
    private JPanel criarCardLavagemPaginado(Lavagem lavagem) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(JanelaPrincipal.getBranco());
        card.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(JanelaPrincipal.getCorFundoEscuro(), 1),new EmptyBorder(15, 15, 15, 15)));
        card.setPreferredSize(new Dimension(350, 100));
        card.setMinimumSize(new Dimension(350, 100));
        card.setMaximumSize(new Dimension(350, 100));
        
        card.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                if (lavagemSelecionada != lavagem) {
                    card.setBackground(JanelaPrincipal.getCorFundo());
                }
                card.setCursor(new Cursor(Cursor.HAND_CURSOR));
            }
            

            public void mouseExited(MouseEvent e) {
                if (lavagemSelecionada != lavagem) {
                    card.setBackground(JanelaPrincipal.getBranco());
                }
                card.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
            }
            

            public void mouseClicked(MouseEvent e) {
                selecionarLavagem(lavagem, card);
            }
        });
        
        JPanel painelIcone = new JPanel();
        painelIcone.setLayout(new BoxLayout(painelIcone, BoxLayout.Y_AXIS));
        painelIcone.setBackground(card.getBackground());
        painelIcone.setBorder(new EmptyBorder(5, 5, 5, 5));
        
        JLabel icone = new JLabel("🧺");
        icone.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 45));
        icone.setAlignmentX(Component.CENTER_ALIGNMENT);
        painelIcone.add(icone);
        
        JLabel idLabel = new JLabel("#" + lavagem.getId());
        idLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
        idLabel.setForeground(JanelaPrincipal.getLaranja());
        idLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        painelIcone.add(idLabel);
        card.add(painelIcone, BorderLayout.WEST);
        

        JPanel painelInfo = new JPanel();
        painelInfo.setLayout(new BoxLayout(painelInfo, BoxLayout.Y_AXIS));
        painelInfo.setBackground(card.getBackground());
        painelInfo.setBorder(new EmptyBorder(8, 8, 8, 8));
        
        String dataTexto;
        if (lavagem.getDataLavagem() != null) {
            dataTexto = lavagem.getDataLavagem().toString().substring(0, 10);
        } else {
            dataTexto = "Sem data";
        }
        
        String nomeRoupa = "";
        if (!lavagem.getRoupasLavadas().isEmpty()) {
            ItemVestuarioAb primeiraRoupa = lavagem.getRoupasLavadas().get(0);
            if (primeiraRoupa.getNome() != null && !primeiraRoupa.getNome().trim().isEmpty()) {
                nomeRoupa = primeiraRoupa.getNome();
            } else {
                nomeRoupa = primeiraRoupa.getTipo();
            }
            if (nomeRoupa.length() > 15) {
                nomeRoupa = nomeRoupa.substring(0, 15) + "...";
            }
        }
        
        JLabel labelData = new JLabel("📅 " + dataTexto + (nomeRoupa.isEmpty() ? "" : " • " + nomeRoupa));
        labelData.setFont(JanelaPrincipal.criarFonteUnicode(Font.BOLD, 13));
        labelData.setForeground(JanelaPrincipal.getTextoEscuro());
        labelData.setAlignmentX(Component.LEFT_ALIGNMENT);
        painelInfo.add(labelData);
        painelInfo.add(Box.createVerticalStrut(6));
        int qtdRoupas = lavagem.getRoupasLavadas().size();
        JLabel labelQuantidade = new JLabel("👕 " + qtdRoupas + " roupa" + (qtdRoupas > 1 ? "s" : ""));
        labelQuantidade.setFont(JanelaPrincipal.criarFonteUnicode(Font.PLAIN, 12));
        labelQuantidade.setForeground(JanelaPrincipal.getTextoEscuro());
        labelQuantidade.setAlignmentX(Component.LEFT_ALIGNMENT);
        painelInfo.add(labelQuantidade);
        
        if (lavagem.getObservacoes() != null && !lavagem.getObservacoes().trim().isEmpty()) {
            painelInfo.add(Box.createVerticalStrut(4));
            String obsTexto = lavagem.getObservacoes().length() > 20 ? lavagem.getObservacoes().substring(0, 20) + "..." : lavagem.getObservacoes();
            JLabel labelObs = new JLabel("📝 " + obsTexto);
            labelObs.setFont(JanelaPrincipal.criarFonteUnicode(Font.ITALIC, 11));
            labelObs.setForeground(new Color(100, 100, 100));
            labelObs.setAlignmentX(Component.LEFT_ALIGNMENT);
            painelInfo.add(labelObs);
        }
        card.add(painelInfo, BorderLayout.CENTER);
        
        return card;
    }
    
    private JPanel criarCardLavagem(Lavagem lavagem) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(JanelaPrincipal.getBranco());
        card.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(JanelaPrincipal.getCorFundoEscuro(), 1),new EmptyBorder(20, 25, 20, 25)
        ));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 180));
        card.setPreferredSize(new Dimension(card.getPreferredSize().width, 180));
        card.addMouseListener(new MouseAdapter() {

            public void mouseEntered(MouseEvent e) {
                if (lavagemSelecionada != lavagem) {
                    card.setBackground(JanelaPrincipal.getCorFundo());
                }
                card.setCursor(new Cursor(Cursor.HAND_CURSOR));
            }
            

            public void mouseExited(MouseEvent e) {
                if (lavagemSelecionada != lavagem) {
                    card.setBackground(JanelaPrincipal.getBranco());
                }
                card.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
            }
            

            public void mouseClicked(MouseEvent e) {
                selecionarLavagem(lavagem, card);
            }
        });
    
        JPanel painelIcone = new JPanel();
        painelIcone.setLayout(new BoxLayout(painelIcone, BoxLayout.Y_AXIS));
        painelIcone.setBackground(card.getBackground());
        painelIcone.setBorder(new EmptyBorder(10, 10, 10, 10));
        
        JLabel icone = new JLabel("🧺");
        icone.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 40));
        icone.setAlignmentX(Component.CENTER_ALIGNMENT);
        painelIcone.add(icone);
        
        JLabel idLabel = new JLabel("#" + lavagem.getId());
        idLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        idLabel.setForeground(JanelaPrincipal.getLaranja());
        idLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        painelIcone.add(idLabel);
        card.add(painelIcone, BorderLayout.WEST);
        
        JPanel painelInfo = new JPanel();
        painelInfo.setLayout(new BoxLayout(painelInfo, BoxLayout.Y_AXIS));
        painelInfo.setBackground(card.getBackground());
        painelInfo.setBorder(new EmptyBorder(5, 15, 5, 15));
        
        JLabel labelData = new JLabel("📅 " + (lavagem.getDataLavagem() != null ? lavagem.getDataLavagem().toString() : "Data não informada"));
        labelData.setFont(JanelaPrincipal.criarFonteUnicode(Font.BOLD, 16));
        labelData.setForeground(JanelaPrincipal.getTextoEscuro());
        painelInfo.add(labelData);
        painelInfo.add(Box.createVerticalStrut(8));
        
        int qtdRoupas = lavagem.getRoupasLavadas().size();
        JLabel labelQuantidade = new JLabel("👕 " + qtdRoupas + " roupa" + (qtdRoupas > 1 ? "s" : "") + " lavada" + (qtdRoupas > 1 ? "s" : ""));
        labelQuantidade.setFont(JanelaPrincipal.criarFonteUnicode(Font.PLAIN, 14));
        labelQuantidade.setForeground(JanelaPrincipal.getTextoEscuro());
        painelInfo.add(labelQuantidade);
        painelInfo.add(Box.createVerticalStrut(8));
        
        JPanel painelRoupas = new JPanel();
        painelRoupas.setLayout(new BoxLayout(painelRoupas, BoxLayout.Y_AXIS));
        painelRoupas.setBackground(card.getBackground());
        
        List<ItemVestuarioAb> roupas = lavagem.getRoupasLavadas();
        int maxRoupas = Math.min(3, roupas.size());
        
        for (int i = 0; i < maxRoupas; i++) {
            ItemVestuarioAb roupa = roupas.get(i);
            String nomeRoupa = roupa.getNome() != null && !roupa.getNome().trim().isEmpty() ? roupa.getNome() : roupa.getTipo();
            JLabel labelRoupa = new JLabel("• " + nomeRoupa + " - " + roupa.getCor() + " - " + roupa.getTamanho());
            labelRoupa.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            labelRoupa.setForeground(Color.GRAY);
            painelRoupas.add(labelRoupa);
        }
        
        if (roupas.size() > 3) {
            JLabel labelMais = new JLabel("• ... e mais " + (roupas.size() - 3) + " roupa" + (roupas.size() - 3 > 1 ? "s" : ""));
            labelMais.setFont(new Font("Segoe UI", Font.ITALIC, 12));
            labelMais.setForeground(Color.GRAY);
            painelRoupas.add(labelMais);
        }
        painelInfo.add(painelRoupas);
        
        if (lavagem.getObservacoes() != null && !lavagem.getObservacoes().trim().isEmpty()) {
            painelInfo.add(Box.createVerticalStrut(8));
            String obsTexto = lavagem.getObservacoes().length() > 50 ? lavagem.getObservacoes().substring(0, 50) + "..." : lavagem.getObservacoes();
            JLabel labelObs = new JLabel("📝 " + obsTexto);
            labelObs.setFont(JanelaPrincipal.criarFonteUnicode(Font.ITALIC, 11));
            labelObs.setForeground(new Color(100, 100, 100));
            painelInfo.add(labelObs);
        }
        card.add(painelInfo, BorderLayout.CENTER);
        
        return card;
    }
    
    private void selecionarLavagem(Lavagem lavagem, JPanel card) {
        if (lavagemSelecionada == lavagem) {
            return;
        }
        
        if (lavagemSelecionada != null) {
            Container parent = card.getParent();
            if (parent != null) {
                resetarBordasCards(parent);
            }
        }
        
        lavagemSelecionada = lavagem;
        card.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Color.BLUE, 3),new EmptyBorder(12, 12, 12, 12)));
    }
    
    private void resetarBordasCards(Container parent) {
        for (Component comp : parent.getComponents()) {
            if (comp instanceof JPanel) {
                JPanel panel = (JPanel) comp;
                panel.setBackground(JanelaPrincipal.getBranco());
                panel.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(JanelaPrincipal.getCorFundoEscuro(), 1),new EmptyBorder(15, 15, 15, 15)));
                atualizarCorComponentes(panel, JanelaPrincipal.getBranco());
            }
        }
    }
    
    private void atualizarCorComponentes(Container container, Color cor) {
        for (Component comp : container.getComponents()) {
            if (comp instanceof JPanel) {
                comp.setBackground(cor);
                if (comp instanceof Container) {
                    atualizarCorComponentes((Container) comp, cor);
                }
            }
        }
    }
    
    private Lavagem obterLavagemSelecionada() {
        if (visualizacaoTabela) {
            int linhaSelecionada = tabela.getSelectedRow();
            if (linhaSelecionada == -1) {
                return null;
            }
            int idLavagem = (Integer) modeloTabela.getValueAt(linhaSelecionada, 0);
            return gerenciadorLavagem.buscarLavagemPorId(idLavagem);
        } else {
            return lavagemSelecionada;
        }
    }
    
    private void buscarLavagens() {
        String textoBusca = campoBusca.getText().trim();
        if (textoBusca.isEmpty()) {
            if (visualizacaoTabela) {
                atualizarTabela();
            } else {
                limparBusca();
            }
            return;
        }
        
        if (visualizacaoTabela) {
            modeloTabela.setRowCount(0);
            List<Lavagem> todasLavagens = gerenciadorLavagem.listarTodasLavagens();
            
            for (Lavagem lavagem : todasLavagens) {
                boolean encontrou = false;
                
                if (lavagem.getObservacoes() != null && 
                    lavagem.getObservacoes().toLowerCase().contains(textoBusca.toLowerCase())) {
                    encontrou = true;
                }
                
                if (!encontrou) {
                    for (ItemVestuarioAb roupa : lavagem.getRoupasLavadas()) {
                        String nomeRoupa = roupa.getNome() != null ? roupa.getNome() : roupa.getTipo();
                        if (nomeRoupa.toLowerCase().contains(textoBusca.toLowerCase()) ||
                            roupa.getCor().toLowerCase().contains(textoBusca.toLowerCase()) ||
                            roupa.getTamanho().toLowerCase().contains(textoBusca.toLowerCase())) {
                            encontrou = true;
                            break;
                        }
                    }
                }
                
                if (encontrou) {
                    adicionarLavagemNaTabela(lavagem);
                }
            }
        } else {
            Component componenteCentral = ((BorderLayout) conteudoPrincipal.getLayout()).getLayoutComponent(BorderLayout.CENTER);
            if (componenteCentral != null) {
                conteudoPrincipal.remove(componenteCentral);
            }
            
            JPanel painelCatalogo = criarCatalogoLavagensFiltrado(textoBusca);
            conteudoPrincipal.add(painelCatalogo, BorderLayout.CENTER);
            conteudoPrincipal.revalidate();
            conteudoPrincipal.repaint();
        }
    }
    
    private JPanel criarCatalogoLavagensFiltrado(String filtro) {
        JPanel catalogo = new JPanel();
        catalogo.setLayout(new BoxLayout(catalogo, BoxLayout.Y_AXIS));
        catalogo.setBackground(JanelaPrincipal.getCorFundo());
        
        List<Lavagem> todasLavagens = gerenciadorLavagem.listarTodasLavagens();
        List<Lavagem> lavagensFiltradas = new ArrayList<>();
        
        for (Lavagem lavagem : todasLavagens) {
            boolean encontrou = false;
            
            if (lavagem.getObservacoes() != null && 
                lavagem.getObservacoes().toLowerCase().contains(filtro.toLowerCase())) {
                encontrou = true;
            }
            
            if (!encontrou) {
                for (ItemVestuarioAb roupa : lavagem.getRoupasLavadas()) {
                    String nomeRoupa = roupa.getNome() != null ? roupa.getNome() : roupa.getTipo();
                    if (nomeRoupa.toLowerCase().contains(filtro.toLowerCase()) ||
                        roupa.getCor().toLowerCase().contains(filtro.toLowerCase()) ||
                        roupa.getTamanho().toLowerCase().contains(filtro.toLowerCase())) {
                        encontrou = true;
                        break;
                    }
                }
            }
            
            if (encontrou) {
                lavagensFiltradas.add(lavagem);
            }
        }
        
        if (lavagensFiltradas.isEmpty()) {
            JLabel mensagem = new JLabel("Nenhuma lavagem encontrada para: \"" + filtro + "\"");
            mensagem.setFont(new Font("Segoe UI", Font.PLAIN, 16));
            mensagem.setForeground(JanelaPrincipal.getTextoEscuro());
            mensagem.setAlignmentX(Component.CENTER_ALIGNMENT);
            catalogo.add(Box.createVerticalGlue());
            catalogo.add(mensagem);
            catalogo.add(Box.createVerticalGlue());
        } else {
            for (Lavagem lavagem : lavagensFiltradas) {
                JPanel cardLavagem = criarCardLavagem(lavagem);
                catalogo.add(cardLavagem);
                catalogo.add(Box.createVerticalStrut(15));
            }
        }
        
        JScrollPane scrollPane = new JScrollPane(catalogo);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.setBackground(JanelaPrincipal.getCorFundo());
        scrollPane.getViewport().setBackground(JanelaPrincipal.getCorFundo());
        scrollPane.setBorder(null);
        
        JPanel container = new JPanel(new BorderLayout());
        container.setBackground(JanelaPrincipal.getCorFundo());
        container.add(scrollPane, BorderLayout.CENTER);
        
        return container;
    }
    
    private void limparBusca() {
        campoBusca.setText("");
        if (visualizacaoTabela) {
            atualizarTabela();
        } else {
            Component componenteCentral = ((BorderLayout) conteudoPrincipal.getLayout()).getLayoutComponent(BorderLayout.CENTER);
            if (componenteCentral != null) {
                conteudoPrincipal.remove(componenteCentral);
            }
            
            JPanel painelCatalogo = criarCatalogoLavagens();
            conteudoPrincipal.add(painelCatalogo, BorderLayout.CENTER);
            conteudoPrincipal.revalidate();
            conteudoPrincipal.repaint();
        }
    }
    
    private void atualizarTabela() {
        modeloTabela.setRowCount(0);
        List<Lavagem> lavagens = gerenciadorLavagem.listarTodasLavagens();
        for (Lavagem lavagem : lavagens) {
            adicionarLavagemNaTabela(lavagem);
        }
    }
    
    private void adicionarLavagemNaTabela(Lavagem lavagem) {
        Object[] linha = {
            lavagem.getId(),
            lavagem.getDataLavagem(),
            lavagem.getRoupasLavadas().size(),
            lavagem.getObservacoes()
        };
        modeloTabela.addRow(linha);
    }
    
    private void criarNovaLavagem() {
        JDialog dialogo = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Nova Lavagem", true);
        dialogo.setSize(700, 600);
        dialogo.setLocationRelativeTo(this);
        dialogo.setLayout(new BorderLayout());
        
        JPanel painelPrincipal = new JPanel(new BorderLayout());
        painelPrincipal.setBackground(JanelaPrincipal.getBranco());
        painelPrincipal.setBorder(new EmptyBorder(25, 25, 25, 25));
        
        JPanel painelTopo = new JPanel(new GridBagLayout());
        painelTopo.setBackground(JanelaPrincipal.getBranco());
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;
        
        JTextArea campoObservacoes = new JTextArea(3, 40);
        campoObservacoes.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        campoObservacoes.setLineWrap(true);
        campoObservacoes.setWrapStyleWord(true);
        campoObservacoes.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(JanelaPrincipal.getCorFundoEscuro()),new EmptyBorder(8, 8, 8, 8)));
        JScrollPane scrollObs = new JScrollPane(campoObservacoes);
        
        gbc.gridx = 0; gbc.gridy = 0;
        painelTopo.add(new JLabel("📝 Observações:"), gbc);
        gbc.gridx = 1;
        painelTopo.add(scrollObs, gbc);
        
        painelPrincipal.add(painelTopo, BorderLayout.NORTH);
        
        JPanel painelItens = new JPanel(new BorderLayout());
        painelItens.setBackground(JanelaPrincipal.getBranco());
        painelItens.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(JanelaPrincipal.getCorFundoEscuro()),"Selecionar Roupas Laváveis",0, 0, new Font("Segoe UI", Font.BOLD, 14)));
        
        List<ItemVestuarioAb> roupasDisponiveis = new ArrayList<>();
        for (ItemVestuarioAb roupa : gerenciadorVestuario.listarTodosItens()) {
            if (roupa.isLavavel() && !roupa.isEmprestado()) {
                roupasDisponiveis.add(roupa);
            }
        }
        
        DefaultListModel<ItemVestuarioAb> modeloDisponivel = new DefaultListModel<>();
        for (ItemVestuarioAb roupa : roupasDisponiveis) {
            modeloDisponivel.addElement(roupa);
        }
        
        JList<ItemVestuarioAb> listaDisponivel = new JList<>(modeloDisponivel);
        listaDisponivel.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        listaDisponivel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        listaDisponivel.setCellRenderer(new DefaultListCellRenderer() {
            private static final long serialVersionUID = 1L;
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof ItemVestuarioAb) {
                    ItemVestuarioAb roupa = (ItemVestuarioAb) value;
                    String nome = roupa.getNome() != null && !roupa.getNome().trim().isEmpty() ? roupa.getNome() : roupa.getTipo(); setText(nome + " - " + roupa.getCor() + " - " + roupa.getTamanho());
                }
                return this;
            }
        });
        
        JScrollPane scrollDisponivel = new JScrollPane(listaDisponivel);
        scrollDisponivel.setPreferredSize(new Dimension(280, 250));
        
        DefaultListModel<ItemVestuarioAb> modeloSelecionado = new DefaultListModel<>();
        JList<ItemVestuarioAb> listaSelecionada = new JList<>(modeloSelecionado);
        listaSelecionada.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        listaSelecionada.setCellRenderer(listaDisponivel.getCellRenderer());
        
        JScrollPane scrollSelecionado = new JScrollPane(listaSelecionada);
        scrollSelecionado.setPreferredSize(new Dimension(280, 250));
        
        JPanel painelBotoesMover = new JPanel();
        painelBotoesMover.setLayout(new BoxLayout(painelBotoesMover, BoxLayout.Y_AXIS));
        painelBotoesMover.setBackground(JanelaPrincipal.getBranco());
        
        JButton botaoAdicionar = JanelaPrincipal.criarBotaoEstilizado("➡️", JanelaPrincipal.getLaranja());
        botaoAdicionar.addActionListener(e -> {
            List<ItemVestuarioAb> selecionados = listaDisponivel.getSelectedValuesList();
            for (ItemVestuarioAb item : selecionados) {
                if (!modeloSelecionado.contains(item)) {
                    modeloSelecionado.addElement(item);
                }
            }
        });
        
        JButton botaoRemover = JanelaPrincipal.criarBotaoEstilizado("⬅️", JanelaPrincipal.getVermelho());
        botaoRemover.addActionListener(e -> {
            List<ItemVestuarioAb> selecionados = listaSelecionada.getSelectedValuesList();
            for (ItemVestuarioAb item : selecionados) {
                modeloSelecionado.removeElement(item);
            }
        });
        
        painelBotoesMover.add(Box.createVerticalGlue());
        painelBotoesMover.add(botaoAdicionar);
        painelBotoesMover.add(Box.createVerticalStrut(15));
        painelBotoesMover.add(botaoRemover);
        painelBotoesMover.add(Box.createVerticalGlue());
        
        JPanel painelListas = new JPanel(new BorderLayout());
        painelListas.setBackground(JanelaPrincipal.getBranco());
        
        JPanel painelEsquerda = new JPanel(new BorderLayout());
        painelEsquerda.setBackground(JanelaPrincipal.getBranco());
        painelEsquerda.add(new JLabel("📋 Roupas Disponíveis:"), BorderLayout.NORTH);
        painelEsquerda.add(scrollDisponivel, BorderLayout.CENTER);
        
        JPanel painelDireita = new JPanel(new BorderLayout());
        painelDireita.setBackground(JanelaPrincipal.getBranco());
        painelDireita.add(new JLabel("✅ Roupas Selecionadas:"), BorderLayout.NORTH);
        painelDireita.add(scrollSelecionado, BorderLayout.CENTER);
        
        painelListas.add(painelEsquerda, BorderLayout.WEST);
        painelListas.add(painelBotoesMover, BorderLayout.CENTER);
        painelListas.add(painelDireita, BorderLayout.EAST);
        
        painelItens.add(painelListas, BorderLayout.CENTER);
        painelPrincipal.add(painelItens, BorderLayout.CENTER);
        dialogo.add(painelPrincipal, BorderLayout.CENTER);
        
        JPanel painelBotoesDialogo = new JPanel(new FlowLayout());
        painelBotoesDialogo.setBackground(JanelaPrincipal.getBranco());
        
        JButton botaoSalvar = JanelaPrincipal.criarBotaoEstilizado("💾 Registrar Lavagem", JanelaPrincipal.getLaranja());
        botaoSalvar.addActionListener(e -> {
            if (modeloSelecionado.isEmpty()) {
                JOptionPane.showMessageDialog(dialogo, "Selecione pelo menos um item para lavar!", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            List<ItemVestuarioAb> itensParaLavar = new ArrayList<>();
            for (int i = 0; i < modeloSelecionado.size(); i++) {
                itensParaLavar.add(modeloSelecionado.getElementAt(i));
            }
            
            String observacoes = campoObservacoes.getText().trim();
            
            Lavagem lavagem = gerenciadorLavagem.criarLavagem(itensParaLavar, observacoes);
            if (lavagem != null) {
                if (visualizacaoTabela) {
                    atualizarTabela();
                } else {
                    limparBusca();
                }
                dialogo.dispose();
                JOptionPane.showMessageDialog(PainelLavagem.this, "Lavagem registrada com sucesso", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                JanelaPrincipal.atualizarPaineisGlobal(PainelLavagem.this);
            } else {
                JOptionPane.showMessageDialog(dialogo, "Erro ao registrar lavagem!", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        JButton botaoCancelar = JanelaPrincipal.criarBotaoEstilizado("❌ Cancelar", JanelaPrincipal.getVermelho());
        botaoCancelar.addActionListener(e -> dialogo.dispose());
        painelBotoesDialogo.add(botaoSalvar);
        painelBotoesDialogo.add(botaoCancelar);
        dialogo.add(painelBotoesDialogo, BorderLayout.SOUTH);
        dialogo.setVisible(true);
    }
    
    private void visualizarLavagem() {
        Lavagem lavagem = obterLavagemSelecionada();
        
        if (lavagem == null) {
            JOptionPane.showMessageDialog(this, "Selecione uma lavagem para visualizar", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        JDialog dialogo = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Detalhes da Lavagem", true);
        dialogo.setSize(500, 600);
        dialogo.setLocationRelativeTo(this);
        dialogo.setLayout(new BorderLayout());
        
        JPanel conteudo = new JPanel();
        conteudo.setLayout(new BoxLayout(conteudo, BoxLayout.Y_AXIS));
        conteudo.setBackground(JanelaPrincipal.getBranco());
        conteudo.setBorder(new EmptyBorder(25, 25, 25, 25));
        
        JLabel titulo = new JLabel("🧺 Lavagem #" + lavagem.getId());
        titulo.setFont(JanelaPrincipal.criarFonteUnicode(Font.BOLD, 22));
        titulo.setForeground(JanelaPrincipal.getLaranja());
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        conteudo.add(titulo);
        
        conteudo.add(Box.createVerticalStrut(15));
        
        JLabel data = new JLabel("📅 Data: " + lavagem.getDataLavagem());
        data.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        data.setAlignmentX(Component.CENTER_ALIGNMENT);
        conteudo.add(data);
        conteudo.add(Box.createVerticalStrut(10));
        
        if (!lavagem.getObservacoes().isEmpty()) {
            JLabel obs = new JLabel("📝 Observações: " + lavagem.getObservacoes());
            obs.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            obs.setAlignmentX(Component.CENTER_ALIGNMENT);
            conteudo.add(obs);
            conteudo.add(Box.createVerticalStrut(10));
        }
        conteudo.add(Box.createVerticalStrut(25));
        
        JLabel labelRoupas = new JLabel("👕 Roupas Lavadas:");
        labelRoupas.setFont(new Font("Segoe UI", Font.BOLD, 16));
        labelRoupas.setAlignmentX(Component.CENTER_ALIGNMENT);
        conteudo.add(labelRoupas);
        
        conteudo.add(Box.createVerticalStrut(15));
        
        for (ItemVestuarioAb roupa : lavagem.getRoupasLavadas()) {
            String nomeRoupa = roupa.getNome() != null && !roupa.getNome().trim().isEmpty() ? roupa.getNome() : roupa.getTipo();
            JLabel labelRoupa = new JLabel("• " + nomeRoupa + " - " + roupa.getCor() + " - " + roupa.getTamanho());
            labelRoupa.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            labelRoupa.setAlignmentX(Component.CENTER_ALIGNMENT);
            conteudo.add(labelRoupa);
        }
        dialogo.add(new JScrollPane(conteudo), BorderLayout.CENTER);
        
        JPanel painelBotao = new JPanel(new FlowLayout());
        painelBotao.setBackground(JanelaPrincipal.getBranco());
        JButton botaoFechar = JanelaPrincipal.criarBotaoEstilizado("Fechar", JanelaPrincipal.getCorPrimaria());
        botaoFechar.addActionListener(e -> dialogo.dispose());
        painelBotao.add(botaoFechar);
        dialogo.add(painelBotao, BorderLayout.SOUTH);
        
        dialogo.setVisible(true);
    }
    
    private void excluirLavagemSelecionada() {
        Lavagem lavagem = obterLavagemSelecionada();
        
        if (lavagem == null) {
            JOptionPane.showMessageDialog(this, "Selecione uma lavagem para excluir!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int confirmacao = JOptionPane.showConfirmDialog(this, "Tem certeza que deseja excluir esta lavagem?", "Confirmar Exclusão", JOptionPane.YES_NO_OPTION);
        
        if (confirmacao == JOptionPane.YES_OPTION) {
            if (gerenciadorLavagem.excluirLavagem(lavagem.getId())) {
                if (visualizacaoTabela) {
                    atualizarTabela();
                } else {
                    limparBusca();
                }
                lavagemSelecionada = null;
                JOptionPane.showMessageDialog(this, "Lavagem excluída com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Não foi possível excluir a lavagem.", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
