package GUI.Painels;

import GUI.Dialogo.DialogoAdicionarItem;
import GUI.Dialogo.DialogoEditarItem;
import GUI.Dialogo.DialogoEmprestimo;
import GUI.MetodosComponentesLayout.JanelaPrincipal;
import Sistema.Gestores.GerenciadorVestuario;
import Sistema.vestimentas.*;
import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class PainelItens extends JPanel {
    private static final long serialVersionUID = 1L;
    private GerenciadorVestuario gerenciador;
    private JTable tabela;
    private DefaultTableModel modeloTabela;
    private JTextField campoBusca;
    private PainelCatalogo painelCatalogo;
    private JPanel conteudoPrincipal;
    private JPanel painelBotoes;
    private boolean visualizacaoTabela = false;
    
    public PainelItens(GerenciadorVestuario gerenciador) {
        this.gerenciador = gerenciador;
        this.painelCatalogo = new PainelCatalogo(gerenciador);
        configurarPainel();
        criarTabela();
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
        
        conteudoPrincipal.add(painelCatalogo, BorderLayout.CENTER);
        painelCatalogo.atualizarCatalogo();
        
        painelBotoes = criarPainelBotoes();
        conteudoPrincipal.add(painelBotoes, BorderLayout.SOUTH);
        
        add(conteudoPrincipal, BorderLayout.CENTER);
    }
    
    private JPanel criarCabecalho() {
        JPanel cabecalho = new JPanel(new BorderLayout());
        cabecalho.setBackground(new Color(46, 125, 50));
        cabecalho.setBorder(new EmptyBorder(25, 30, 25, 30));
        
        JLabel titulo = new JLabel("👕 Gerenciamento de Roupas");
        titulo.setFont(JanelaPrincipal.criarFonteUnicode(Font.BOLD, 24));
        titulo.setForeground(JanelaPrincipal.getBranco());
        cabecalho.add(titulo, BorderLayout.WEST);
        
        return cabecalho;
    }
    
    private JPanel criarPainelControles() {
        JPanel painel = new JPanel(new BorderLayout());
        painel.setBackground(JanelaPrincipal.getCorFundo());
        painel.setBorder(new EmptyBorder(0, 0, 20, 0));
        
        JPanel painelBuscaFiltros = new JPanel();
        painelBuscaFiltros.setLayout(new BoxLayout(painelBuscaFiltros, BoxLayout.Y_AXIS));
        painelBuscaFiltros.setBackground(JanelaPrincipal.getCorFundo());
        
        JPanel linhaBusca = new JPanel(new FlowLayout(FlowLayout.LEFT));
        linhaBusca.setBackground(JanelaPrincipal.getCorFundo());
        
        JLabel labelBusca = new JLabel("🔍 Buscar:");
        labelBusca.setFont(JanelaPrincipal.criarFonteUnicode(Font.PLAIN, 14));
        labelBusca.setForeground(JanelaPrincipal.getTextoEscuro());
        linhaBusca.add(labelBusca);
        
        campoBusca = new JTextField(25);
        campoBusca.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        campoBusca.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(JanelaPrincipal.getCorFundoEscuro()),new EmptyBorder(8, 12, 8, 12)));
        linhaBusca.add(campoBusca);
        
        JButton botaoBuscar = JanelaPrincipal.criarBotaoEstilizado("Buscar", JanelaPrincipal.getCorSecundaria());
        botaoBuscar.addActionListener(event -> buscarItens());
        linhaBusca.add(botaoBuscar);
        
        JButton botaoLimpar = JanelaPrincipal.criarBotaoEstilizado("Limpar", JanelaPrincipal.getCorPrimaria());
        botaoLimpar.addActionListener(event -> limparFiltros());
        linhaBusca.add(botaoLimpar);
        painelBuscaFiltros.add(linhaBusca);
        
        JPanel linhaFiltros = new JPanel(new FlowLayout(FlowLayout.LEFT));
        linhaFiltros.setBackground(JanelaPrincipal.getCorFundo());
        
        JLabel labelFiltros = new JLabel("🔧 Filtros:");
        labelFiltros.setFont(JanelaPrincipal.criarFonteUnicode(Font.PLAIN, 14));
        labelFiltros.setForeground(JanelaPrincipal.getTextoEscuro());
        linhaFiltros.add(labelFiltros);
        
        JLabel labelTipo = new JLabel("Tipo:");
        labelTipo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        linhaFiltros.add(labelTipo);
        
        String[] tipos = {"Todos", "Camisa", "Calça", "Saia", "Casaco", "Vestido", "Sapato", "Chapéu", "Relógio", "Pulseira", "Colar", "Meia", "Calcinha", "Cueca"};
        JComboBox<String> filtroTipo = new JComboBox<>(tipos);
        filtroTipo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        linhaFiltros.add(filtroTipo);
        
        JLabel labelTamanho = new JLabel("Tamanho:");
        labelTamanho.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        linhaFiltros.add(labelTamanho);
        
        String[] tamanhos = {"Todos", "PP", "P", "M", "G", "GG", "XG", "XXG", "Único"};
        JComboBox<String> filtroTamanho = new JComboBox<>(tamanhos);
        filtroTamanho.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        linhaFiltros.add(filtroTamanho);
        
        JLabel labelEstado = new JLabel("Estado:");
        labelEstado.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        linhaFiltros.add(labelEstado);
        
        String[] estados = {"Todos", "Excelente", "Boa", "Regular", "Ruim"};
        JComboBox<String> filtroEstado = new JComboBox<>(estados);
        filtroEstado.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        linhaFiltros.add(filtroEstado);
        
        JButton botaoFiltrar = JanelaPrincipal.criarBotaoEstilizado("Aplicar Filtros", JanelaPrincipal.getAzul());
        botaoFiltrar.addActionListener(event -> aplicarFiltros(filtroTipo, filtroTamanho, filtroEstado));
        linhaFiltros.add(botaoFiltrar);
        painelBuscaFiltros.add(linhaFiltros);
        painel.add(painelBuscaFiltros, BorderLayout.WEST);
        
        JPanel painelVisualizacao = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        painelVisualizacao.setBackground(JanelaPrincipal.getCorFundo());
        
        String textoBotaoVisualizacao;
        if (visualizacaoTabela) {
            textoBotaoVisualizacao = "🖼️ Ver Catálogo";
        } else {
            textoBotaoVisualizacao = "📋 Ver Tabela";
        }
        JButton botaoAlternarVisualizacao = JanelaPrincipal.criarBotaoEstilizado(textoBotaoVisualizacao, JanelaPrincipal.getCorAccent());
        botaoAlternarVisualizacao.addActionListener(event -> alternarVisualizacao(botaoAlternarVisualizacao));
        painelVisualizacao.add(botaoAlternarVisualizacao);
        painel.add(painelVisualizacao, BorderLayout.EAST);
        
        return painel;
    }
    
    private void criarTabela() {
        String[] colunas = {"ID", "Nome", "Tipo", "Cor", "Tamanho", "Loja", "Conservação", "Usos", "Lavagens", "Emprestado"};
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
        
        JButton botaoAdicionar = JanelaPrincipal.criarBotaoEstilizado("➕ Adicionar Roupa", new Color(46, 125, 50));
        botaoAdicionar.addActionListener(event -> mostrarDialogoAdicionarItem());
        painel.add(botaoAdicionar);
        
        JButton botaoEditar = JanelaPrincipal.criarBotaoEstilizado("✏️ Editar Roupa", new Color(255, 152, 0));
        botaoEditar.addActionListener(event -> editarItemSelecionado());
        painel.add(botaoEditar);
        
        JButton botaoUsar = JanelaPrincipal.criarBotaoEstilizado("👔 Usar Roupa", new Color(156, 39, 176));
        botaoUsar.addActionListener(event -> usarRoupa());
        painel.add(botaoUsar);
        
        JButton botaoEmprestimo = JanelaPrincipal.criarBotaoEstilizado("📤 Empréstimo", new Color(33, 150, 243));
        botaoEmprestimo.addActionListener(event -> gerenciarEmprestimo());
        painel.add(botaoEmprestimo);
        
        JButton botaoLavagem = JanelaPrincipal.criarBotaoEstilizado("🧺 Lavagem", new Color(76, 175, 80));
        botaoLavagem.addActionListener(event -> adicionarLavagem());
        painel.add(botaoLavagem);
        
        JButton botaoExcluir = JanelaPrincipal.criarBotaoEstilizado("🗑️ Excluir Roupa", JanelaPrincipal.getVermelho());
        botaoExcluir.addActionListener(event -> excluirItemSelecionado());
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
        Component[] componentes = conteudoPrincipal.getComponents();
        for (Component comp : componentes) {
            if (comp != painelBotoes && (comp instanceof JScrollPane || comp == painelCatalogo)) {
                conteudoPrincipal.remove(comp);
                break;
            }
        }
        
        if (visualizacaoTabela) {
            JScrollPane scrollPane = new JScrollPane(tabela);
            conteudoPrincipal.add(scrollPane, BorderLayout.CENTER);
            atualizarTabela();
        } else {
            conteudoPrincipal.add(painelCatalogo, BorderLayout.CENTER);
            painelCatalogo.atualizarCatalogo();
        }
        
        conteudoPrincipal.revalidate();
        conteudoPrincipal.repaint();
    }
    
    private void buscarItens() {
        String textoBusca = campoBusca.getText().trim();
        if (textoBusca.isEmpty()) {
            if (visualizacaoTabela) {
                atualizarTabela();
            } else {
                painelCatalogo.atualizarCatalogo();
            }
            return;
        }
        
        if (visualizacaoTabela) {
            modeloTabela.setRowCount(0);
            List<ItemVestuarioAb> todosItens = gerenciador.listarTodosItens();
            
            for (ItemVestuarioAb item : todosItens) {
                if ((item.getNome() != null && item.getNome().toLowerCase().contains(textoBusca.toLowerCase())) ||
                    item.getTipo().toLowerCase().contains(textoBusca.toLowerCase()) ||
                    item.getCor().toLowerCase().contains(textoBusca.toLowerCase()) ||
                    item.getTamanho().toLowerCase().contains(textoBusca.toLowerCase())) {
                    adicionarItemNaTabela(item);
                }
            }
        } else {
            painelCatalogo.buscarItens(textoBusca);
        }
    }
    
    private void atualizarTabela() {
        modeloTabela.setRowCount(0);
        List<ItemVestuarioAb> itens = gerenciador.listarTodosItens();
        for (ItemVestuarioAb item : itens) {
            adicionarItemNaTabela(item);
        }
    }
    
    private void adicionarItemNaTabela(ItemVestuarioAb item) {
        String nomeExibir;
        if (item.getNome() != null && !item.getNome().trim().isEmpty()) {
            nomeExibir = item.getNome();
        } else {
            nomeExibir = item.getTipo();
        }
        
        String emprestadoTexto;
        if (item.isEmprestado()) {
            emprestadoTexto = "Sim";
        } else {
            emprestadoTexto = "Não";
        }
        
        Object[] linha = {item.getId(), nomeExibir, item.getTipo(), item.getCor(), item.getTamanho(), item.getLojaOrigem(), item.getConservacao(), item.getQuantidadeUsos(), item.getQuantidadeLavagens(), emprestadoTexto};
        modeloTabela.addRow(linha);
    }
    
    private void mostrarDialogoAdicionarItem() {
        Frame parentFrame = (Frame) SwingUtilities.getWindowAncestor(this);
        DialogoAdicionarItem dialogo = new DialogoAdicionarItem(parentFrame, gerenciador);
        dialogo.setVisible(true);
        
        if (dialogo.isItemAdicionado()) {
            if (visualizacaoTabela) {
                atualizarTabela();
            } else {
                painelCatalogo.atualizarCatalogo();
            }
        }
    }

    private ItemVestuarioAb obterItemSelecionado() {
        if (visualizacaoTabela) {
            int linhaSelecionada = tabela.getSelectedRow();
            if (linhaSelecionada == -1) {
                return null;
            }
            int idItem = (Integer) modeloTabela.getValueAt(linhaSelecionada, 0);
            return gerenciador.buscarItemPorId(idItem);
        } else {
            return painelCatalogo.getItemSelecionado();
        }
    }
    
    private void editarItemSelecionado() {
        ItemVestuarioAb item = obterItemSelecionado();
        
        if (item == null) {
            JOptionPane.showMessageDialog(this, "Selecione um item para editar", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        Frame parentFrame = (Frame) SwingUtilities.getWindowAncestor(this);
        DialogoEditarItem dialogo = new DialogoEditarItem(parentFrame, gerenciador, item);
        dialogo.setVisible(true);
        
        if (dialogo.isItemEditado()) {
            if (visualizacaoTabela) {
                atualizarTabela();
            } else {
                painelCatalogo.atualizarCatalogo();
            }
        }
    }
    
    private void gerenciarEmprestimo() {
        ItemVestuarioAb item = obterItemSelecionado();
        
        if (item == null) {
            JOptionPane.showMessageDialog(this, "Selecione um item para gerenciar empréstimo", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        Frame parentFrame = (Frame) SwingUtilities.getWindowAncestor(this);
        DialogoEmprestimo dialogo = new DialogoEmprestimo(parentFrame, gerenciador, item);
        dialogo.setVisible(true);
        
        if (dialogo.isEmprestimoRealizado()) {
            if (visualizacaoTabela) {
                atualizarTabela();
            } else {
                painelCatalogo.atualizarCatalogo();
            }
        }
    }
    
    private void excluirItemSelecionado() {
        ItemVestuarioAb item = obterItemSelecionado();
        
        if (item == null) {
            JOptionPane.showMessageDialog(this, "Selecione um item para excluir", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int confirmacao = JOptionPane.showConfirmDialog(this, "Tem certeza que deseja excluir este item?", "Confirmar Exclusão", JOptionPane.YES_NO_OPTION);
        
        if (confirmacao == JOptionPane.YES_OPTION) {
            if (gerenciador.excluirItem(item.getId())) {
                if (visualizacaoTabela) {
                    atualizarTabela();
                } else {
                    painelCatalogo.atualizarCatalogo();
                }
                JOptionPane.showMessageDialog(this, "Item excluído com sucesso", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Não foi possível excluir o item. Verifique se não está emprestado.", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void aplicarFiltros(JComboBox<String> filtroTipo, JComboBox<String> filtroTamanho, JComboBox<String> filtroEstado) {
        String tipoSelecionado = (String) filtroTipo.getSelectedItem();
        String tamanhoSelecionado = (String) filtroTamanho.getSelectedItem();
        String estadoSelecionado = (String) filtroEstado.getSelectedItem();
        
        if (visualizacaoTabela) {
            modeloTabela.setRowCount(0);
            List<ItemVestuarioAb> todosItens = gerenciador.listarTodosItens();
            
            for (ItemVestuarioAb item : todosItens) {
                boolean passaTipo = tipoSelecionado.equals("Todos") || item.getTipo().equals(tipoSelecionado);
                boolean passaTamanho = tamanhoSelecionado.equals("Todos") || item.getTamanho().equals(tamanhoSelecionado);
                boolean passaEstado = estadoSelecionado.equals("Todos") || item.getConservacao().equals(estadoSelecionado);
                
                if (passaTipo && passaTamanho && passaEstado) {
                    adicionarItemNaTabela(item);
                }
            }
        } else {
            painelCatalogo.aplicarFiltros(tipoSelecionado, tamanhoSelecionado, estadoSelecionado);
        }
    }
    
    private void limparFiltros() {
        campoBusca.setText("");
        if (visualizacaoTabela) {
            atualizarTabela();
        } else {
            painelCatalogo.atualizarCatalogo();
        }
    }
    
    private void usarRoupa() {
        ItemVestuarioAb item = obterItemSelecionado();
        
        if (item == null) {
            JOptionPane.showMessageDialog(this, "Selecione uma roupa para usar", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if (item.isEmprestado()) {
            JOptionPane.showMessageDialog(this, "Esta roupa está emprestada e não pode ser usada", "Roupa Emprestada", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String nomeItem;
        if (item.getNome() != null) {
            nomeItem = item.getNome();
        } else {
            nomeItem = item.getTipo();
        }
        int confirmacao = JOptionPane.showConfirmDialog(this, "Registrar uso da roupa: " + nomeItem + "?", "Confirmar Uso", JOptionPane.YES_NO_OPTION);
        
        if (confirmacao == JOptionPane.YES_OPTION) {
            item.registrarUso();
            
            if (gerenciador.salvarAlteracoesItem(item)) {
                JOptionPane.showMessageDialog(this, "Uso da roupa registrado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                if (visualizacaoTabela) {
                    atualizarTabela();
                } else {
                    painelCatalogo.atualizarCatalogo();
                }
                JanelaPrincipal.atualizarPaineisGlobal(this);
            } else {
                JOptionPane.showMessageDialog(this, "Erro ao registrar uso da roupa!", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void adicionarLavagem() {
        Container parent = getParent();
        while (parent != null && !(parent instanceof JanelaPrincipal)) {
            parent = parent.getParent();
        }
        
        if (parent instanceof JanelaPrincipal) {
            JanelaPrincipal janela = (JanelaPrincipal) parent;
            janela.mostrarPainel("LAVAGEM");
        }
    }
}