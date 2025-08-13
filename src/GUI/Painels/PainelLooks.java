package GUI.Painels;

import GUI.MetodosComponentesLayout.CatalogoComPaginacao;
import GUI.MetodosComponentesLayout.JanelaPrincipal;
import Sistema.ConceitosVerbos.Look;
import Sistema.Gestores.GerenciadorLooks;
import Sistema.Gestores.GerenciadorVestuario;
import Sistema.vestimentas.ItemVestuarioAb;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class PainelLooks extends JPanel {
    private static final long serialVersionUID = 1L;
    private GerenciadorLooks gerenciadorLooks;
    private GerenciadorVestuario gerenciadorVestuario;
    private JTable tabela;
    private DefaultTableModel modeloTabela;
    private JTextField campoBusca;
    private JPanel conteudoPrincipal;
    private JPanel painelBotoes;
    private boolean visualizacaoTabela = false;
    private Look lookSelecionado = null;
        
    public PainelLooks(GerenciadorLooks gerenciadorLooks, GerenciadorVestuario gerenciadorVestuario) {
        this.gerenciadorLooks = gerenciadorLooks;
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
        
        JPanel painelCatalogo = criarCatalogoLooks();
        conteudoPrincipal.add(painelCatalogo, BorderLayout.CENTER);
        painelBotoes = criarPainelBotoes();
        conteudoPrincipal.add(painelBotoes, BorderLayout.SOUTH);
        
        add(conteudoPrincipal, BorderLayout.CENTER);
    }
    
    private JPanel criarCabecalho() {
        JPanel cabecalho = new JPanel(new BorderLayout());
        cabecalho.setBackground(JanelaPrincipal.getAzul());
        cabecalho.setBorder(new EmptyBorder(25, 30, 25, 30));
        
        JLabel titulo = new JLabel("✨ Gerenciamento de Looks");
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
        
        JButton botaoBuscar = JanelaPrincipal.criarBotaoEstilizado("Buscar", JanelaPrincipal.getAzul());
        botaoBuscar.addActionListener(e -> buscarLooks());
        painelBusca.add(botaoBuscar);
        
        JButton botaoLimpar = JanelaPrincipal.criarBotaoEstilizado("Limpar", JanelaPrincipal.getCorPrimaria());
        botaoLimpar.addActionListener(e -> limparBusca());
        painelBusca.add(botaoLimpar);
        painel.add(painelBusca, BorderLayout.WEST);
    
        JPanel painelVisualizacao = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        painelVisualizacao.setBackground(JanelaPrincipal.getCorFundo());
        
        String textoBotao;
        if (visualizacaoTabela) {
            textoBotao = "🖼️ Ver Catálogo";
        } else {
            textoBotao = "📋 Ver Tabela";
        }
        JButton botaoAlternarVisualizacao = JanelaPrincipal.criarBotaoEstilizado(textoBotao, JanelaPrincipal.getCorAccent());
        botaoAlternarVisualizacao.addActionListener(e -> alternarVisualizacao(botaoAlternarVisualizacao));
        painelVisualizacao.add(botaoAlternarVisualizacao);
        painel.add(painelVisualizacao, BorderLayout.EAST);
        
        return painel;
    }
    
    private void criarTabela() {
        String[] colunas = {"ID", "Nome", "Descrição", "Data Criação", "Usos", "Completo", "Último Uso", "Ocasião", "Período"};
        modeloTabela = new DefaultTableModel(colunas, 0) {
            private static final long serialVersionUID = 1L;
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        tabela = new JTable(modeloTabela);
        tabela.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tabela.setRowHeight(35);
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabela.getTableHeader().setBackground(JanelaPrincipal.getCorFundoEscuro());
        tabela.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        tabela.setGridColor(JanelaPrincipal.getCorFundoEscuro());
        tabela.setSelectionBackground(JanelaPrincipal.getCorAccent());
        tabela.getColumnModel().getColumn(0).setPreferredWidth(40);  
        tabela.getColumnModel().getColumn(1).setPreferredWidth(120); 
        tabela.getColumnModel().getColumn(2).setPreferredWidth(150); 
        tabela.getColumnModel().getColumn(3).setPreferredWidth(100); 
        tabela.getColumnModel().getColumn(4).setPreferredWidth(50);  
        tabela.getColumnModel().getColumn(5).setPreferredWidth(70);  
        tabela.getColumnModel().getColumn(6).setPreferredWidth(100); 
        tabela.getColumnModel().getColumn(7).setPreferredWidth(120); 
        tabela.getColumnModel().getColumn(8).setPreferredWidth(80); 
    }
    
    private JPanel criarPainelBotoes() {
        JPanel painel = new JPanel(new FlowLayout());
        painel.setBackground(JanelaPrincipal.getCorFundo());
        painel.setBorder(new EmptyBorder(20, 0, 0, 0));
        
        JButton botaoCriar = JanelaPrincipal.criarBotaoEstilizado("➕ Criar Look", JanelaPrincipal.getAzul());
        botaoCriar.addActionListener(e -> criarNovoLook());
        painel.add(botaoCriar);
        
        JButton botaoEditar = JanelaPrincipal.criarBotaoEstilizado("✏ Editar Look", new Color(46, 125, 50));
        botaoEditar.addActionListener(e -> editarLookSelecionado());
        painel.add(botaoEditar);
        
        JButton botaoModificarPeca = JanelaPrincipal.criarBotaoEstilizado("🔄 Modificar Peça", new Color(46, 125, 50));
        botaoModificarPeca.addActionListener(e -> modificarPecaLook());
        painel.add(botaoModificarPeca);
        
        JButton botaoVisualizar = JanelaPrincipal.criarBotaoEstilizado("👁 Visualizar", new Color(46, 125, 50));
        botaoVisualizar.addActionListener(e -> visualizarLook());
        painel.add(botaoVisualizar);
        
        JButton botaoUsar = JanelaPrincipal.criarBotaoEstilizado("📝 Registrar Uso", JanelaPrincipal.getLaranja());
        botaoUsar.addActionListener(e -> registrarUsoLook());
        painel.add(botaoUsar);
        
        JButton botaoHistorico = JanelaPrincipal.criarBotaoEstilizado("📋 Histórico de Uso", new Color(156, 39, 176));
        botaoHistorico.addActionListener(e -> visualizarHistoricoUso());
        painel.add(botaoHistorico);
        
        JButton botaoExcluir = JanelaPrincipal.criarBotaoEstilizado("🗑️ Excluir Look", JanelaPrincipal.getVermelho());
        botaoExcluir.addActionListener(e -> excluirLookSelecionado());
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
            JPanel painelCatalogo = criarCatalogoLooks();
            conteudoPrincipal.add(painelCatalogo, BorderLayout.CENTER);
        }
        conteudoPrincipal.revalidate();
        conteudoPrincipal.repaint();
    }
    
    private JPanel criarCatalogoLooks() {
        CatalogoComPaginacao<Look> catalogoPaginado = new CatalogoComPaginacao<>(this::criarCardLookPaginado, "✨", "Nenhum Look");
        List<Look> looks = gerenciadorLooks.listarTodosLooks();
        catalogoPaginado.atualizarItens(looks);
        return catalogoPaginado;
    }
    
    private JPanel criarCardLookPaginado(Look look) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(JanelaPrincipal.getBranco());
        card.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(JanelaPrincipal.getCorFundoEscuro(), 1),new EmptyBorder(10, 10, 10, 10)));
        card.setPreferredSize(new Dimension(200, 380));
        card.setMinimumSize(new Dimension(200, 380));
        card.setMaximumSize(new Dimension(200, 380));
        card.addMouseListener(new MouseAdapter() {
        public void mouseEntered(MouseEvent e) {
            if (lookSelecionado != look) {
                card.setBackground(JanelaPrincipal.getCorFundo());
            }
            card.setCursor(new Cursor(Cursor.HAND_CURSOR));
        }
            
        public void mouseExited(MouseEvent e) {
            if (lookSelecionado != look) {
                card.setBackground(JanelaPrincipal.getBranco());
            }
            card.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
        }
            
        public void mouseClicked(MouseEvent e) {
            selecionarLook(look, card);
            }
        }
        );
        
        JPanel painelIcone = new JPanel();
        painelIcone.setLayout(new BoxLayout(painelIcone, BoxLayout.Y_AXIS));
        painelIcone.setBackground(card.getBackground());
        painelIcone.setBorder(new EmptyBorder(5, 5, 5, 5));
        
        JLabel icone = new JLabel("✨");
        icone.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 24));
        icone.setAlignmentX(Component.CENTER_ALIGNMENT);
        painelIcone.add(icone);
        
        String statusTexto;
        Color statusCor;
        if (look.isCompleto()) {
            statusTexto = "Completo";
            statusCor = new Color(46, 125, 50);
        } else {
            statusTexto = "Incompleto";
            statusCor = JanelaPrincipal.getVermelho();
        }
        JLabel statusLabel = new JLabel(statusTexto);
        statusLabel.setFont(new Font("Segoe UI", Font.BOLD, 10));
        statusLabel.setForeground(statusCor);
        statusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        painelIcone.add(statusLabel);
        card.add(painelIcone, BorderLayout.NORTH);
        
        JPanel painelInfo = new JPanel();
        painelInfo.setLayout(new BoxLayout(painelInfo, BoxLayout.Y_AXIS));
        painelInfo.setBackground(card.getBackground());
        painelInfo.setBorder(new EmptyBorder(5, 5, 5, 5));
        
        String nomeTexto = look.getNome().length() > 16 ? look.getNome().substring(0, 16) + "..." : look.getNome();
        JLabel labelNome = new JLabel("<html><center>" + nomeTexto + "</center></html>");
        labelNome.setFont(new Font("Segoe UI", Font.BOLD, 12));
        labelNome.setForeground(JanelaPrincipal.getTextoEscuro());
        labelNome.setAlignmentX(Component.CENTER_ALIGNMENT);
        painelInfo.add(labelNome);
        painelInfo.add(Box.createVerticalStrut(5));
        
        JPanel painelImagens = criarPainelImagensPecas(look);
        painelInfo.add(painelImagens);
        painelInfo.add(Box.createVerticalStrut(5));
        int pecasDefinidas = 0;
        if (look.getCabeca() != null) pecasDefinidas++;
        if (look.getParteSuperior() != null) pecasDefinidas++;
        if (look.getParteInferior() != null) pecasDefinidas++;
        if (look.getPes() != null) pecasDefinidas++;
        
        if (look.getRoupaIntima() != null && !look.getRoupaIntima().isEmpty()) {
            pecasDefinidas++;
        }
    
        if (look.getAcessorios() != null && !look.getAcessorios().isEmpty()) {
            pecasDefinidas++;
        }
        JLabel labelPecas = new JLabel("👕 " + pecasDefinidas + "/6");
        labelPecas.setFont(JanelaPrincipal.criarFonteUnicode(Font.PLAIN, 11));
        labelPecas.setForeground(JanelaPrincipal.getTextoEscuro());
        labelPecas.setAlignmentX(Component.CENTER_ALIGNMENT);
        painelInfo.add(labelPecas);
        painelInfo.add(Box.createVerticalStrut(3));
        
        JLabel labelUsos = new JLabel("📊 " + look.getQuantidadeUsos() + " uso(s)");
        labelUsos.setFont(JanelaPrincipal.criarFonteUnicode(Font.BOLD, 11));
        labelUsos.setForeground(JanelaPrincipal.getAzul());
        labelUsos.setAlignmentX(Component.CENTER_ALIGNMENT);
        painelInfo.add(labelUsos);
        card.add(painelInfo, BorderLayout.CENTER);
        
        return card;
    }
    
    private JPanel criarPainelImagensPecas(Look look) {
        JPanel painelImagens = new JPanel();
        painelImagens.setLayout(new BoxLayout(painelImagens, BoxLayout.Y_AXIS));
        painelImagens.setBackground(JanelaPrincipal.getBranco());
        painelImagens.setAlignmentX(Component.CENTER_ALIGNMENT);
        java.util.List<ItemVestuarioAb> todasPecas = new java.util.ArrayList<>();
        if (look.getCabeca() != null) todasPecas.add(look.getCabeca());
        if (look.getParteSuperior() != null) todasPecas.add(look.getParteSuperior());
        if (look.getRoupaIntima() != null && !look.getRoupaIntima().isEmpty()) todasPecas.addAll(look.getRoupaIntima());
        if (look.getParteInferior() != null) todasPecas.add(look.getParteInferior());
        if (look.getPes() != null) todasPecas.add(look.getPes());
        if (look.getAcessorios() != null && !look.getAcessorios().isEmpty()) todasPecas.addAll(look.getAcessorios());
        
        for (ItemVestuarioAb peca : todasPecas) {
            if (peca != null) {
                JLabel imagemPeca = new JLabel();
                imagemPeca.setHorizontalAlignment(SwingConstants.CENTER);
                imagemPeca.setAlignmentX(Component.CENTER_ALIGNMENT);
                imagemPeca.setPreferredSize(new Dimension(140, 35));
                imagemPeca.setMaximumSize(new Dimension(140, 35));
            
                if (peca.getFoto() != null && !peca.getFoto().isEmpty()) {
                    try {
                        ImageIcon imagemOriginal = new ImageIcon(peca.getFoto());
                        Image imagemRedimensionada = imagemOriginal.getImage().getScaledInstance(110, 30, Image.SCALE_SMOOTH);
                        imagemPeca.setIcon(new ImageIcon(imagemRedimensionada));
                    } catch (Exception e) {
                        imagemPeca.setText(obterIconePeca(peca.getTipo()));
                        imagemPeca.setFont(new Font("Segoe UI", Font.PLAIN, 8));

                        imagemPeca.setForeground(JanelaPrincipal.getTextoEscuro());
                    }
                } else {
                    String texto = obterIconePeca(peca.getTipo()) + " " + (peca.getCor().length() > 6 ? peca.getCor().substring(0, 6) : peca.getCor());
                    imagemPeca.setText(texto);
                    imagemPeca.setFont(new Font("Segoe UI", Font.PLAIN, 8));
                    imagemPeca.setForeground(JanelaPrincipal.getTextoEscuro());
                }
                painelImagens.add(imagemPeca);
                painelImagens.add(Box.createVerticalStrut(2));
            }
        }
        return painelImagens;
    }
    
    private String obterIconePeca(String tipo) {
        if ("Chapéu".equals(tipo)) {
            return "👒";
        } else if ("Camisa".equals(tipo)) {
            return "👔";
        } else if ("Casaco".equals(tipo)) {
            return "🧥";
        } else if ("Vestido".equals(tipo)) {
            return "👗";
        } else if ("Calça".equals(tipo)) {
            return "👖";
        } else if ("Saia".equals(tipo)) {
            return "👗";
        } else if ("Sapato".equals(tipo)) {
            return "👞";
        } else if ("Meia".equals(tipo)) {
            return "🧦";
        } else if ("Calcinha".equals(tipo)) {
            return "🩲";
        } else if ("Cueca".equals(tipo)) {
            return "🩲";
        } else if ("Colar".equals(tipo)) {
            return "📿";
        } else if ("Pulseira".equals(tipo)) {
            return "💍";
        } else if ("Relogio".equals(tipo)) {
            return "⌚";
        } else {
            return "👕";
        }
    }
    
    private void selecionarLook(Look look, JPanel card) {
        if (lookSelecionado == look) {
            lookSelecionado = null;
            card.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(JanelaPrincipal.getCorFundoEscuro(), 1),new EmptyBorder(10, 10, 10, 10)));
            return;
        }
        if (lookSelecionado != null) {
            Container parent = card.getParent();
            if (parent != null) {
                resetarTodosCards(parent);
            }
        }
        lookSelecionado = look;
        card.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Color.BLUE, 3),new EmptyBorder(7, 7, 7, 7)));
    }
    
    private void resetarTodosCards(Container parent) {
        for (Component comp : parent.getComponents()) {
            if (comp instanceof JPanel) {
                JPanel panel = (JPanel) comp;
                panel.setBackground(JanelaPrincipal.getBranco());
                panel.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(JanelaPrincipal.getCorFundoEscuro(), 1),new EmptyBorder(10, 10, 10, 10)));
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
    
    private Look obterLookSelecionado() {
        if (visualizacaoTabela) {
            int linhaSelecionada = tabela.getSelectedRow();
            if (linhaSelecionada == -1) {
                return null;
            }
            int idLook = (Integer) modeloTabela.getValueAt(linhaSelecionada, 0);
            return gerenciadorLooks.buscarLookPorId(idLook);
        } else {
            return lookSelecionado;
        }
    }
    
    private void buscarLooks() {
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
            List<Look> resultados = gerenciadorLooks.buscarLooksPorNome(textoBusca);
            
            for (Look look : resultados) {
                adicionarLookNaTabela(look);
            }
        } else {
            Component componenteCentral = ((BorderLayout) conteudoPrincipal.getLayout()).getLayoutComponent(BorderLayout.CENTER);
            if (componenteCentral != null) {
                conteudoPrincipal.remove(componenteCentral);
            }
            
            JPanel painelCatalogo = criarCatalogoLooksFiltrado(textoBusca);
            conteudoPrincipal.add(painelCatalogo, BorderLayout.CENTER);
            conteudoPrincipal.revalidate();
            conteudoPrincipal.repaint();
        }
    }
    
    private JPanel criarCatalogoLooksFiltrado(String filtro) {
        List<Look> resultados = gerenciadorLooks.buscarLooksPorNome(filtro);
        CatalogoComPaginacao<Look> catalogoPaginado = new CatalogoComPaginacao<>(this::criarCardLookPaginado, "✨", "Nenhum Look");
        catalogoPaginado.atualizarItens(resultados);
        return catalogoPaginado;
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
            JPanel painelCatalogo = criarCatalogoLooks();
            conteudoPrincipal.add(painelCatalogo, BorderLayout.CENTER);
            conteudoPrincipal.revalidate();
            conteudoPrincipal.repaint();
        }
    }
    
    private void atualizarTabela() {
        modeloTabela.setRowCount(0);
        List<Look> looks = gerenciadorLooks.listarTodosLooks();
        for (Look look : looks) {
            adicionarLookNaTabela(look);
        }
    }
    
    private void adicionarLookNaTabela(Look look) {
        Sistema.ConceitosVerbos.UtilizacaoLook ultimaUtilizacao = obterUltimaUtilizacao(look);
        String dataUltimoUso = "-";
        String ocasiao = "-";
        String periodo = "-";
        
        if (ultimaUtilizacao != null) {
            if (ultimaUtilizacao.getDataUtilizacao() != null) {
                java.text.SimpleDateFormat formato = new java.text.SimpleDateFormat("dd/MM/yyyy");
                dataUltimoUso = formato.format(ultimaUtilizacao.getDataUtilizacao());
            }
            
            if (ultimaUtilizacao.getOcasiao() != null && !ultimaUtilizacao.getOcasiao().trim().isEmpty()) {
                ocasiao = ultimaUtilizacao.getOcasiao();
                if (ocasiao.length() > 15) {
                    ocasiao = ocasiao.substring(0, 15) + "...";
                }
            }
            
            if (ultimaUtilizacao.getPeriodo() != null && !ultimaUtilizacao.getPeriodo().trim().isEmpty()) {
                periodo = ultimaUtilizacao.getPeriodo();
            }
        }
        
        Object[] linha = {look.getId(), look.getNome(), look.getDescricao(), formatarDataCriacao(look.getDataCriacao()), look.getQuantidadeUsos(), look.isCompleto() ? "Sim" : "Não",dataUltimoUso,ocasiao,periodo};
        modeloTabela.addRow(linha);
    }
    
    private Sistema.ConceitosVerbos.UtilizacaoLook obterUltimaUtilizacao(Look look) {
        List<Sistema.ConceitosVerbos.UtilizacaoLook> utilizacoes = look.getHistoricoUtilizacoes();
        if (utilizacoes == null || utilizacoes.isEmpty()) {
            return null;
        }
        Sistema.ConceitosVerbos.UtilizacaoLook maisRecente = null;
        for (Sistema.ConceitosVerbos.UtilizacaoLook utilizacao : utilizacoes) {
            if (maisRecente == null || 
                (utilizacao.getDataUtilizacao() != null && 
                 maisRecente.getDataUtilizacao() != null &&
                 utilizacao.getDataUtilizacao().after(maisRecente.getDataUtilizacao()))) {
                maisRecente = utilizacao;
            }
        }
        return maisRecente;
    }

    private String formatarDataCriacao(java.util.Date data) {
        if (data == null) {
            return "-";
        }
        java.text.SimpleDateFormat formato = new java.text.SimpleDateFormat("dd/MM/yyyy");
        return formato.format(data);
    }
    
    private void criarNovoLook() {
        JDialog dialogo = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Criar Novo Look", true);
        dialogo.setSize(500, 600);
        dialogo.setLocationRelativeTo(this);
        dialogo.setLayout(new BorderLayout());
        
        JPanel painelFormulario = new JPanel(new GridBagLayout());
        painelFormulario.setBackground(JanelaPrincipal.getBranco());
        painelFormulario.setBorder(new EmptyBorder(25, 25, 25, 25));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;
        
        JTextField campoNome = new JTextField(20);
        campoNome.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        
        JTextArea campoDescricao = new JTextArea(3, 20);
        campoDescricao.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        campoDescricao.setLineWrap(true);
        campoDescricao.setWrapStyleWord(true);
        JScrollPane scrollDescricao = new JScrollPane(campoDescricao);
        List<ItemVestuarioAb> todosItens = gerenciadorVestuario.listarTodosItens();
        
        JComboBox<ItemVestuarioAb> comboCabeca = criarComboItens(todosItens, "Chapéu");
        JComboBox<ItemVestuarioAb> comboSuperior = criarComboItens(todosItens, "Camisa", "Casaco", "Vestido");
        JComboBox<ItemVestuarioAb> comboInferior = criarComboItens(todosItens, "Calça", "Saia");
        JComboBox<ItemVestuarioAb> comboPes = criarComboItens(todosItens, "Sapato", "Meia");
        JComboBox<ItemVestuarioAb> comboRoupaIntima = criarComboItens(todosItens, "Calcinha", "Cueca");
        JComboBox<ItemVestuarioAb> comboAcessorios = criarComboItens(todosItens, "Colar", "Pulseira", "Relogio");
        
        gbc.gridx = 0; gbc.gridy = 0;
        painelFormulario.add(new JLabel("Nome:"), gbc);
        gbc.gridx = 1;
        painelFormulario.add(campoNome, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        painelFormulario.add(new JLabel("Descrição:"), gbc);
        gbc.gridx = 1;
        painelFormulario.add(scrollDescricao, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        painelFormulario.add(new JLabel("Cabeça:"), gbc);
        gbc.gridx = 1;
        painelFormulario.add(comboCabeca, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        painelFormulario.add(new JLabel("Parte Superior:"), gbc);
        gbc.gridx = 1;
        painelFormulario.add(comboSuperior, gbc);
        
        gbc.gridx = 0; gbc.gridy = 4;
        painelFormulario.add(new JLabel("Roupa Íntima:"), gbc);
        gbc.gridx = 1;
        painelFormulario.add(comboRoupaIntima, gbc);
        
        gbc.gridx = 0; gbc.gridy = 5;
        painelFormulario.add(new JLabel("Parte Inferior:"), gbc);
        gbc.gridx = 1;
        painelFormulario.add(comboInferior, gbc);
        
        gbc.gridx = 0; gbc.gridy = 6;
        painelFormulario.add(new JLabel("Pés:"), gbc);
        gbc.gridx = 1;
        painelFormulario.add(comboPes, gbc);
        
        gbc.gridx = 0; gbc.gridy = 7;
        painelFormulario.add(new JLabel("Acessórios:"), gbc);
        gbc.gridx = 1;
        painelFormulario.add(comboAcessorios, gbc);
        dialogo.add(painelFormulario, BorderLayout.CENTER);
        
        JPanel painelBotoesDialog = new JPanel(new FlowLayout());
        painelBotoesDialog.setBackground(JanelaPrincipal.getBranco());
        
        JButton botaoSalvar = JanelaPrincipal.criarBotaoEstilizado("💾 Criar", JanelaPrincipal.getAzul());
        botaoSalvar.addActionListener(e -> {
            String nome = campoNome.getText().trim();
            String descricao = campoDescricao.getText().trim();
            
            if (nome.isEmpty()) {
                JOptionPane.showMessageDialog(dialogo, "Nome é obrigatório!", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            Look look = gerenciadorLooks.criarLook(nome, descricao);
            ItemVestuarioAb cabeca = (ItemVestuarioAb) comboCabeca.getSelectedItem();
            ItemVestuarioAb superior = (ItemVestuarioAb) comboSuperior.getSelectedItem();
            ItemVestuarioAb inferior = (ItemVestuarioAb) comboInferior.getSelectedItem();
            ItemVestuarioAb pes = (ItemVestuarioAb) comboPes.getSelectedItem();
            ItemVestuarioAb roupaIntima = (ItemVestuarioAb) comboRoupaIntima.getSelectedItem();
            ItemVestuarioAb acessorio = (ItemVestuarioAb) comboAcessorios.getSelectedItem();
            
            boolean temPecas = cabeca != null || superior != null || inferior != null || pes != null || roupaIntima != null || acessorio != null;
            
            if (!temPecas) {
                JOptionPane.showMessageDialog(dialogo, "É necessário selecionar pelo menos uma peça para criar o look!", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            look.setCabeca(cabeca);
            look.setParteSuperior(superior);
            look.setParteInferior(inferior);
            look.setPes(pes);
            
            if (roupaIntima != null) {
                look.adicionarRoupaIntima(roupaIntima);
            }
            
            if (acessorio != null) {
                look.adicionarAcessorio(acessorio);
            }
            boolean salvou = gerenciadorLooks.salvarAlteracoesLook(look);
            
            if (salvou) {
                if (visualizacaoTabela) {
                    atualizarTabela();
                } else {
                    limparBusca();
                }
                JanelaPrincipal.atualizarPaineisGlobal(PainelLooks.this);
                dialogo.dispose();
                JOptionPane.showMessageDialog(PainelLooks.this, "Look criado com sucesso", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(dialogo, "Erro ao salvar o look", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        JButton botaoCancelar = JanelaPrincipal.criarBotaoEstilizado("❌ Cancelar", JanelaPrincipal.getVermelho());
        botaoCancelar.addActionListener(e -> dialogo.dispose());
        
        painelBotoesDialog.add(botaoSalvar);
        painelBotoesDialog.add(botaoCancelar);
        dialogo.add(painelBotoesDialog, BorderLayout.SOUTH);
        dialogo.setVisible(true);
    }
    
    private JComboBox<ItemVestuarioAb> criarComboItens(List<ItemVestuarioAb> todosItens, String... tipos) {
        JComboBox<ItemVestuarioAb> combo = new JComboBox<>();
        combo.addItem(null);
        combo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        
        for (ItemVestuarioAb item : todosItens) {
            for (String tipo : tipos) {
                if (item.getTipo().equals(tipo) && !item.isEmprestado()) {
                    combo.addItem(item);
                    break;
                }
            }
        }
        
        combo.setRenderer(new DefaultListCellRenderer() {
            private static final long serialVersionUID = 1L;
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value == null) {
                    setText("(Nenhum)");
                } else {
                    ItemVestuarioAb item = (ItemVestuarioAb) value;
                    String nome = item.getNome() != null && !item.getNome().trim().isEmpty() ? item.getNome() : "Sem nome"; setText(nome + " - " + item.getTipo() + " - " + item.getCor());
                }
                return this;
            }
        });
        return combo;
    }

    private void editarLookSelecionado() {
        Look look = obterLookSelecionado();
        
        if (look == null) {
            JOptionPane.showMessageDialog(this, "Selecione um look para editar!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String novoNome = JOptionPane.showInputDialog(this, "Novo nome:", look.getNome());
        if (novoNome != null && !novoNome.trim().isEmpty()) {
            String novaDescricao = JOptionPane.showInputDialog(this, "Nova descrição:", look.getDescricao());
            if (novaDescricao != null) {
                if (gerenciadorLooks.modificarLook(look.getId(), novoNome, novaDescricao)) {
                    if (visualizacaoTabela) {
                        atualizarTabela();
                    } else {
                        limparBusca();
                    }
                    JOptionPane.showMessageDialog(this, "Look editado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        }
    }
    
    private void visualizarLook() {
        Look look = obterLookSelecionado();
        
        if (look == null) {
            JOptionPane.showMessageDialog(this, "Selecione um look para visualizar", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        JDialog dialogo = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Visualizar Look", true);
        dialogo.setSize(450, 500);
        dialogo.setLocationRelativeTo(this);
        dialogo.setLayout(new BorderLayout());
        
        JPanel conteudo = new JPanel();
        conteudo.setLayout(new BoxLayout(conteudo, BoxLayout.Y_AXIS));
        conteudo.setBackground(JanelaPrincipal.getBranco());
        conteudo.setBorder(new EmptyBorder(25, 25, 25, 25));
        
        JLabel titulo = new JLabel(look.getNome());
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titulo.setForeground(JanelaPrincipal.getAzul());
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        conteudo.add(titulo);
        conteudo.add(Box.createVerticalStrut(15));
        
        JLabel descricao = new JLabel("<html><center>" + look.getDescricao() + "</center></html>");
        descricao.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        descricao.setAlignmentX(Component.CENTER_ALIGNMENT);
        conteudo.add(descricao);
        conteudo.add(Box.createVerticalStrut(25));
        adicionarInfoItem(conteudo, "👤 Cabeça:", look.getCabeca());
        adicionarInfoItem(conteudo, "👕 Parte Superior:", look.getParteSuperior());
        
        if (look.getRoupaIntima() != null && !look.getRoupaIntima().isEmpty()) {
            for (ItemVestuarioAb roupaIntima : look.getRoupaIntima()) {
                adicionarInfoItem(conteudo, "🩲 Roupa Íntima:", roupaIntima);
                break;
            }
        } else {
            adicionarInfoItem(conteudo, "🩲 Roupa Íntima:", null);
        }
        adicionarInfoItem(conteudo, "👖 Parte Inferior:", look.getParteInferior());
        adicionarInfoItem(conteudo, "👟 Pés:", look.getPes());
        
        if (look.getAcessorios() != null && !look.getAcessorios().isEmpty()) {
            for (ItemVestuarioAb acessorio : look.getAcessorios()) {
                adicionarInfoItem(conteudo, "💍 Acessórios:", acessorio);
                break;
            }
        } else {
            adicionarInfoItem(conteudo, "💍 Acessórios:", null);
        }

        conteudo.add(Box.createVerticalStrut(20));
        JLabel usos = new JLabel("📊 Utilizações: " + look.getQuantidadeUsos());
        usos.setFont(JanelaPrincipal.criarFonteUnicode(Font.BOLD, 14));
        usos.setAlignmentX(Component.CENTER_ALIGNMENT);
        conteudo.add(usos);
        dialogo.add(new JScrollPane(conteudo), BorderLayout.CENTER);
        
        JPanel painelBotao = new JPanel(new FlowLayout());
        painelBotao.setBackground(JanelaPrincipal.getBranco());
        JButton botaoFechar = JanelaPrincipal.criarBotaoEstilizado("Fechar", JanelaPrincipal.getCorPrimaria());
        botaoFechar.addActionListener(e -> dialogo.dispose());
        painelBotao.add(botaoFechar);
        dialogo.add(painelBotao, BorderLayout.SOUTH);
        dialogo.setVisible(true);
    }
    
    private void adicionarInfoItem(JPanel painel, String label, ItemVestuarioAb item) {
        JLabel labelTitulo = new JLabel(label);
        labelTitulo.setFont(JanelaPrincipal.criarFonteUnicode(Font.BOLD, 14));
        labelTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        painel.add(labelTitulo);
        
        if (item != null) {
            String nome = item.getNome() != null && !item.getNome().trim().isEmpty() ? item.getNome() : "Sem nome";
            JLabel labelItem = new JLabel("  " + nome + " - " + item.getTipo() + " - " + item.getCor());
            labelItem.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            labelItem.setAlignmentX(Component.CENTER_ALIGNMENT);
            painel.add(labelItem);
        } else {
            JLabel labelItem = new JLabel("  (Nenhum item)");
            labelItem.setFont(new Font("Segoe UI", Font.ITALIC, 12));
            labelItem.setForeground(Color.GRAY);
            labelItem.setAlignmentX(Component.CENTER_ALIGNMENT);
            painel.add(labelItem);
        }
        painel.add(Box.createVerticalStrut(10));
    }
    
    private void registrarUsoLook() {
        Look look = obterLookSelecionado();
        
        if (look == null) {
            JOptionPane.showMessageDialog(this, "Selecione um look para registrar uso", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String ocasiao = JOptionPane.showInputDialog(this, "Ocasião:");
        if (ocasiao != null && !ocasiao.trim().isEmpty()) {
            String[] periodos = {"Manhã", "Tarde", "Noite", "Madrugada"};
            String periodo = (String) JOptionPane.showInputDialog(this, "Período:", "Registrar Uso", JOptionPane.QUESTION_MESSAGE, null, periodos, periodos[0]);
            if (periodo != null) {
                look.registrarUtilizacao(ocasiao, periodo);
                boolean salvou = gerenciadorLooks.salvarAlteracoesLook(look);
                
                if (salvou) {
                    if (visualizacaoTabela) {
                        atualizarTabela();
                    } else {
                        limparBusca();
                    }
                    JanelaPrincipal.atualizarPaineisGlobal(this);
                    JOptionPane.showMessageDialog(this, "Uso registrado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, "Erro ao salvar o uso do look!", "Erro", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }
    
    private void excluirLookSelecionado() {
        Look look = obterLookSelecionado();
        
        if (look == null) {
            JOptionPane.showMessageDialog(this, "Selecione um look para excluir!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int confirmacao = JOptionPane.showConfirmDialog(this, "Tem certeza que deseja excluir este look?", "Confirmar Exclusão", JOptionPane.YES_NO_OPTION);
        
        if (confirmacao == JOptionPane.YES_OPTION) {
            if (gerenciadorLooks.excluirLook(look.getId())) {
                if (visualizacaoTabela) {
                    atualizarTabela();
                } else {
                    limparBusca();
                }
                JanelaPrincipal.atualizarPaineisGlobal(this);
                lookSelecionado = null;
                JOptionPane.showMessageDialog(this, "Look excluído com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Não foi possível excluir o look.", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void modificarPecaLook() {
        Look look = obterLookSelecionado();
        
        if (look == null) {
            JOptionPane.showMessageDialog(this, "Selecione um look para modificar", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        JDialog dialogo = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Modificar Peça do Look", true);
        dialogo.setSize(500, 400);
        dialogo.setLocationRelativeTo(this);
        dialogo.setLayout(new BorderLayout());
        
        JPanel painelFormulario = new JPanel(new GridBagLayout());
        painelFormulario.setBackground(JanelaPrincipal.getBranco());
        painelFormulario.setBorder(new EmptyBorder(25, 25, 25, 25));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;
        
        JLabel infoLabel = new JLabel("<html><b>Look:</b> " + look.getNome() + "<br><b>Descrição:</b> " + look.getDescricao() + "</html>");
        infoLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        painelFormulario.add(infoLabel, gbc);
        
        gbc.gridwidth = 1;
        gbc.gridy = 1;
        painelFormulario.add(new JLabel(" "), gbc);
        
        List<ItemVestuarioAb> todosItens = gerenciadorVestuario.listarTodosItens();
        
        JLabel instrucaoLabel = new JLabel("Selecione a nova peça (o sistema detectará automaticamente onde substituir):");
        instrucaoLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        painelFormulario.add(instrucaoLabel, gbc);
        
        JComboBox<ItemVestuarioAb> comboNovaPeca = new JComboBox<>();
        comboNovaPeca.addItem(null);
        comboNovaPeca.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        
        for (ItemVestuarioAb item : todosItens) {
            if (!item.isEmprestado()) {
                comboNovaPeca.addItem(item);
            }
        }
        
        comboNovaPeca.setRenderer(new DefaultListCellRenderer() {
            private static final long serialVersionUID = 1L;
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value == null) {
                    setText("(Selecione uma peça)");
                } else {
                    ItemVestuarioAb item = (ItemVestuarioAb) value;
                    String nome = item.getNome() != null && !item.getNome().trim().isEmpty() ? item.getNome() : "Sem nome";
                    setText(nome + " - " + item.getTipo() + " - " + item.getCor());
                }
                return this;
            }
        });
        
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 1;
        painelFormulario.add(new JLabel("Nova Peça:"), gbc);
        gbc.gridx = 1;
        painelFormulario.add(comboNovaPeca, gbc);
        dialogo.add(painelFormulario, BorderLayout.CENTER);
    
        JPanel painelBotoesDialog = new JPanel(new FlowLayout());
        painelBotoesDialog.setBackground(JanelaPrincipal.getBranco());
        
        JButton botaoModificar = JanelaPrincipal.criarBotaoEstilizado("🔄 Modificar", JanelaPrincipal.getCorSecundaria());
        botaoModificar.addActionListener(e -> {
            ItemVestuarioAb novaPeca = (ItemVestuarioAb) comboNovaPeca.getSelectedItem();
            
            if (novaPeca == null) {
                JOptionPane.showMessageDialog(dialogo, "Selecione uma peça!", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }
            String tipoPeca = novaPeca.getTipo();
            boolean modificado = false;
            
            if (tipoPeca.equals("Camisa") || tipoPeca.equals("Casaco") || tipoPeca.equals("Vestido")) {
                look.setParteSuperior(novaPeca);
                modificado = true;
            } else if (tipoPeca.equals("Calça") || tipoPeca.equals("Saia")) {
                look.setParteInferior(novaPeca);
                modificado = true;
            } else if (tipoPeca.equals("Chapéu")) {
                look.setCabeca(novaPeca);
                modificado = true;
            } else if (tipoPeca.equals("Sapato") || tipoPeca.equals("Meia")) {
                look.setPes(novaPeca);
                modificado = true;
            } else if (tipoPeca.equals("Calcinha") || tipoPeca.equals("Cueca")) {
                look.adicionarRoupaIntima(novaPeca);
                modificado = true;
            } else {
                look.adicionarAcessorio(novaPeca);
                modificado = true;
            }
            
            if (modificado) {
                boolean salvou = gerenciadorLooks.salvarAlteracoesLook(look);
                
                if (salvou) {
                    if (visualizacaoTabela) {
                        atualizarTabela();
                    } else {
                        limparBusca();
                    }
                    JanelaPrincipal.atualizarPaineisGlobal(PainelLooks.this);
                    
                    dialogo.dispose();
                    JOptionPane.showMessageDialog(PainelLooks.this, 
                            "Peça modificada com sucesso!\nTipo: " + tipoPeca + 
                            "\nLocalização: " + obterLocalizacaoPeca(tipoPeca), 
                            "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(dialogo, "Erro ao salvar as modificações", "Erro", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(dialogo, "Não foi possível modificar a peça", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        JButton botaoCancelar = JanelaPrincipal.criarBotaoEstilizado("❌ Cancelar", JanelaPrincipal.getVermelho());
        botaoCancelar.addActionListener(e -> dialogo.dispose());
        painelBotoesDialog.add(botaoModificar);
        painelBotoesDialog.add(botaoCancelar);
        dialogo.add(painelBotoesDialog, BorderLayout.SOUTH);
        dialogo.setVisible(true);
    }
    
    private String obterLocalizacaoPeca(String tipoPeca) {
        if (tipoPeca.equals("Camisa") || tipoPeca.equals("Casaco") || tipoPeca.equals("Vestido")) {
            return "Parte Superior";
        } else if (tipoPeca.equals("Calça") || tipoPeca.equals("Saia")) {
            return "Parte Inferior";
        } else if (tipoPeca.equals("Chapéu")) {
            return "Cabeça";
        } else if (tipoPeca.equals("Sapato") || tipoPeca.equals("Meia")) {
            return "Pés";
        } else if (tipoPeca.equals("Calcinha") || tipoPeca.equals("Cueca")) {
            return "Roupa Íntima";
        } else {
            return "Acessórios";
        }
    }
    
    private void visualizarHistoricoUso() {
        Look look = obterLookSelecionado();
        
        if (look == null) {
            JOptionPane.showMessageDialog(this, "Selecione um look para visualizar o histórico", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        List<Sistema.ConceitosVerbos.UtilizacaoLook> historico = look.getHistoricoUtilizacoes();
        
        if (historico == null || historico.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Este look ainda não foi utilizado", "Histórico Vazio", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        JDialog dialogo = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Histórico de Uso - " + look.getNome(), true);
        dialogo.setSize(600, 500);
        dialogo.setLocationRelativeTo(this);
        dialogo.setLayout(new BorderLayout());
        
        JPanel cabecalho = new JPanel(new BorderLayout());
        cabecalho.setBackground(new Color(156, 39, 176));
        cabecalho.setBorder(new EmptyBorder(20, 25, 20, 25));
        
        JLabel titulo = new JLabel("📋 Histórico de Uso");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titulo.setForeground(Color.WHITE);
        cabecalho.add(titulo, BorderLayout.WEST);
        
        JLabel infoLook = new JLabel(look.getNome() + " (" + historico.size() + " uso(s))");
        infoLook.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        infoLook.setForeground(Color.WHITE);
        cabecalho.add(infoLook, BorderLayout.EAST);
        
        dialogo.add(cabecalho, BorderLayout.NORTH);
        
        String[] colunas = {"Data", "Ocasião", "Período"};
        DefaultTableModel modeloHistorico = new DefaultTableModel(colunas, 0) {
            private static final long serialVersionUID = 1L;
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        JTable tabelaHistorico = new JTable(modeloHistorico);
        tabelaHistorico.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tabelaHistorico.setRowHeight(30);
        tabelaHistorico.getTableHeader().setBackground(JanelaPrincipal.getCorFundoEscuro());
        tabelaHistorico.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        tabelaHistorico.setGridColor(JanelaPrincipal.getCorFundoEscuro());
        tabelaHistorico.setSelectionBackground(new Color(156, 39, 176, 100));
        
        tabelaHistorico.getColumnModel().getColumn(0).setPreferredWidth(150); // Data
        tabelaHistorico.getColumnModel().getColumn(1).setPreferredWidth(250); // Ocasião
        tabelaHistorico.getColumnModel().getColumn(2).setPreferredWidth(150); // Período

        historico.sort((u1, u2) -> {
            if (u1.getDataUtilizacao() == null && u2.getDataUtilizacao() == null) return 0;
            if (u1.getDataUtilizacao() == null) return 1;
            if (u2.getDataUtilizacao() == null) return -1;
            return u2.getDataUtilizacao().compareTo(u1.getDataUtilizacao());
        });
        
        java.text.SimpleDateFormat formato = new java.text.SimpleDateFormat("dd/MM/yyyy HH:mm");
        for (Sistema.ConceitosVerbos.UtilizacaoLook utilizacao : historico) {
            String data = utilizacao.getDataUtilizacao() != null ? 
                         formato.format(utilizacao.getDataUtilizacao()) : "-";
            String ocasiao = utilizacao.getOcasiao() != null ? utilizacao.getOcasiao() : "-";
            String periodo = utilizacao.getPeriodo() != null ? utilizacao.getPeriodo() : "-";
            
            modeloHistorico.addRow(new Object[]{data, ocasiao, periodo});
        }
        
        JScrollPane scrollPane = new JScrollPane(tabelaHistorico);
        scrollPane.setBackground(JanelaPrincipal.getBranco());
        scrollPane.getViewport().setBackground(JanelaPrincipal.getBranco());
        scrollPane.setBorder(new EmptyBorder(20, 25, 20, 25));
        dialogo.add(scrollPane, BorderLayout.CENTER);
        
        JPanel painelEstatisticas = new JPanel(new FlowLayout());
        painelEstatisticas.setBackground(JanelaPrincipal.getCorFundo());
        painelEstatisticas.setBorder(new EmptyBorder(10, 25, 10, 25));
        
        java.util.Map<String, Integer> usosPorPeriodo = new java.util.HashMap<>();
        java.util.Map<String, Integer> usosPorMes = new java.util.HashMap<>();
        
        for (Sistema.ConceitosVerbos.UtilizacaoLook utilizacao : historico) {
            String periodo = utilizacao.getPeriodo() != null ? utilizacao.getPeriodo() : "Não informado";
            usosPorPeriodo.put(periodo, usosPorPeriodo.getOrDefault(periodo, 0) + 1);
            
            if (utilizacao.getDataUtilizacao() != null) {
                java.text.SimpleDateFormat formatoMes = new java.text.SimpleDateFormat("MM/yyyy");
                String mes = formatoMes.format(utilizacao.getDataUtilizacao());
                usosPorMes.put(mes, usosPorMes.getOrDefault(mes, 0) + 1);
            }
        }

        String periodoMaisUsado = usosPorPeriodo.entrySet().stream().max(java.util.Map.Entry.comparingByValue()).map(java.util.Map.Entry::getKey).orElse("Nenhum");
        
        JLabel labelEstatisticas = new JLabel("📊 Período mais usado: " + periodoMaisUsado + " | Total de usos: " + historico.size());labelEstatisticas.setFont(new Font("Segoe UI", Font.BOLD, 12));
        labelEstatisticas.setForeground(JanelaPrincipal.getTextoEscuro());
        painelEstatisticas.add(labelEstatisticas);
        
        JPanel painelInferior = new JPanel(new BorderLayout());
        painelInferior.setBackground(JanelaPrincipal.getCorFundo());
        painelInferior.add(painelEstatisticas, BorderLayout.CENTER);
        
        JPanel painelBotao = new JPanel(new FlowLayout());
        painelBotao.setBackground(JanelaPrincipal.getCorFundo());
        painelBotao.setBorder(new EmptyBorder(10, 0, 15, 0));
        
        JButton botaoFechar = JanelaPrincipal.criarBotaoEstilizado("Fechar", JanelaPrincipal.getCorPrimaria());
        botaoFechar.addActionListener(e -> dialogo.dispose());
        painelBotao.add(botaoFechar);
        
        painelInferior.add(painelBotao, BorderLayout.SOUTH);
        dialogo.add(painelInferior, BorderLayout.SOUTH);
        
        dialogo.setVisible(true);
    }
}







