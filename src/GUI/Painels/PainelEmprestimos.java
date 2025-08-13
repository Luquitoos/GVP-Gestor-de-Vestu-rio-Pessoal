package GUI.Painels;

import GUI.MetodosComponentesLayout.JanelaPrincipal;
import Sistema.Gestores.GerenciadorVestuario;
import Sistema.vestimentas.ItemVestuarioAb;
import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class PainelEmprestimos extends JPanel {
    private static final long serialVersionUID = 1L;
    private GerenciadorVestuario gerenciador;
    
    public PainelEmprestimos(GerenciadorVestuario gerenciador) {
        this.gerenciador = gerenciador;
        configurarPainel();
        criarInterface();
    }
    
    private void configurarPainel() {
        setLayout(new BorderLayout());
        setBackground(JanelaPrincipal.getCorFundo());
    }
    
    private void criarInterface() {
        removeAll();
        JPanel cabecalho = new JPanel(new BorderLayout());
        cabecalho.setBackground(JanelaPrincipal.getCorPrimaria());
        cabecalho.setBorder(new EmptyBorder(30, 40, 30, 40));
        
        JLabel titulo = new JLabel("🤝 Empréstimos");
        Font fonteUnicode = new Font("Segoe UI Symbol", Font.BOLD, 28);
        if (!fonteUnicode.getFamily().equals("Segoe UI Symbol")) {
            fonteUnicode = new Font("Arial Unicode MS", Font.BOLD, 28);
            if (!fonteUnicode.getFamily().equals("Arial Unicode MS")) {
                fonteUnicode = new Font("Segoe UI Emoji", Font.BOLD, 28);
            }
        }
        titulo.setFont(fonteUnicode);
        titulo.setForeground(JanelaPrincipal.getBranco());
        cabecalho.add(titulo, BorderLayout.WEST);
        add(cabecalho, BorderLayout.NORTH);
        
        JPanel conteudo = new JPanel(new BorderLayout());
        conteudo.setBackground(JanelaPrincipal.getCorFundo());
        conteudo.setBorder(new EmptyBorder(20, 30, 20, 30));
        
        JPanel painelLista = criarPainelLista();
        conteudo.add(painelLista, BorderLayout.CENTER);
        add(conteudo, BorderLayout.CENTER);
    }
    
    public void atualizarInterface() {
        criarInterface();
        revalidate();
        repaint();
    }
    
    private JPanel criarPainelLista() {
        JPanel painel = new JPanel();
        painel.setLayout(new BoxLayout(painel, BoxLayout.Y_AXIS));
        painel.setBackground(JanelaPrincipal.getCorFundo());
        
        List<ItemVestuarioAb> itensEmprestados = gerenciador.listarItensEmprestados();
        
        if (itensEmprestados.isEmpty()) {
            JLabel mensagem = new JLabel("Nenhuma roupa emprestada no momento");
            mensagem.setFont(new Font("Segoe UI", Font.PLAIN, 16));
            mensagem.setForeground(JanelaPrincipal.getTextoEscuro());
            mensagem.setAlignmentX(Component.CENTER_ALIGNMENT);
            painel.add(Box.createVerticalGlue());
            painel.add(mensagem);
            painel.add(Box.createVerticalGlue());
        } else {
            for (ItemVestuarioAb item : itensEmprestados) {
                JPanel cardItem = criarCardEmprestimo(item);
                painel.add(cardItem);
                painel.add(Box.createVerticalStrut(10));
            }
        }
        
        JScrollPane scrollPane = new JScrollPane(painel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        
        JPanel container = new JPanel(new BorderLayout());
        container.add(scrollPane, BorderLayout.CENTER);
        
        return container;
    }
    
    private JPanel criarCardEmprestimo(ItemVestuarioAb item) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(JanelaPrincipal.getBranco());
        card.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(JanelaPrincipal.getCorFundoEscuro(), 1),new EmptyBorder(15, 20, 15, 20)));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));
        card.setPreferredSize(new Dimension(card.getPreferredSize().width, 100));
        
        JPanel painelInfo = new JPanel();
        painelInfo.setLayout(new BoxLayout(painelInfo, BoxLayout.Y_AXIS));
        painelInfo.setBackground(JanelaPrincipal.getBranco());
        
        String nomeItem;
        if (item.getNome() != null) {
            nomeItem = item.getNome();
        } else {
            nomeItem = item.getTipo();
        }
        JLabel labelItem = new JLabel(nomeItem);
        labelItem.setFont(new Font("Segoe UI", Font.BOLD, 16));
        labelItem.setForeground(JanelaPrincipal.getTextoEscuro());
        painelInfo.add(labelItem);
        
        JLabel labelEmprestario = new JLabel("Emprestado para: " + item.getNomeEmprestario());
        labelEmprestario.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        labelEmprestario.setForeground(JanelaPrincipal.getTextoEscuro());
        painelInfo.add(labelEmprestario);
        
        if (item.getDataEmprestimo() != null) {
            JLabel labelData = new JLabel("Data: " + item.getDataEmprestimo().toString());
            labelData.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            labelData.setForeground(JanelaPrincipal.getCorSecundaria());
            painelInfo.add(labelData);
        }
        
        card.add(painelInfo, BorderLayout.CENTER);
        
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 5));
        painelBotoes.setBackground(JanelaPrincipal.getBranco());
        painelBotoes.setBorder(new EmptyBorder(5, 10, 5, 10));
        
        JButton botaoDetalhes = JanelaPrincipal.criarBotaoEstilizado("☰ Detalhes", JanelaPrincipal.getAzul());
        botaoDetalhes.setPreferredSize(new Dimension(120, 35));
        botaoDetalhes.addActionListener(e -> mostrarDetalhesEmprestimo(item));
        painelBotoes.add(botaoDetalhes);
        
        JButton botaoDevolucao = JanelaPrincipal.criarBotaoEstilizado("↩ Devolução", JanelaPrincipal.getCorSecundaria());
        botaoDevolucao.setPreferredSize(new Dimension(130, 35));
        botaoDevolucao.addActionListener(e -> {
            String nomeConfirmacao;
            if (item.getNome() != null) {
                nomeConfirmacao = item.getNome();
            } else {
                nomeConfirmacao = item.getTipo();
            }
            int confirmacao = JOptionPane.showConfirmDialog(this,"Confirmar devolução da roupa: " + nomeConfirmacao + "?","Confirmar Devolução",JOptionPane.YES_NO_OPTION);
            
            if (confirmacao == JOptionPane.YES_OPTION) {
                if (item instanceof Sistema.Interfaces.IEmprestavel) {
                    ((Sistema.Interfaces.IEmprestavel) item).registrarDevolucao();
                    gerenciador.salvarAlteracoesItem(item);
                    
                    Container parent = card.getParent();
                    if (parent != null) {
                        parent.remove(card);
                        parent.revalidate();
                        parent.repaint();
                    }
                    JanelaPrincipal.atualizarPaineisGlobal(this);
                    JOptionPane.showMessageDialog(this, "Devolução registrada com sucesso", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });
        painelBotoes.add(botaoDevolucao);
        card.add(painelBotoes, BorderLayout.EAST);
        return card;
    }
    
    private void mostrarDetalhesEmprestimo(ItemVestuarioAb item) {
        JDialog dialogo = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Detalhes do Empréstimo", true);
        dialogo.setSize(500, 600);
        dialogo.setLocationRelativeTo(this);
        dialogo.setLayout(new BorderLayout());
        
        JPanel conteudo = new JPanel();
        conteudo.setLayout(new BoxLayout(conteudo, BoxLayout.Y_AXIS));
        conteudo.setBackground(JanelaPrincipal.getBranco());
        conteudo.setBorder(new EmptyBorder(25, 25, 25, 25));
        
        JLabel titulo = new JLabel("📤 Detalhes do Empréstimo");
        Font fonteUnicode = new Font("Segoe UI Symbol", Font.BOLD, 22);
        if (!fonteUnicode.getFamily().equals("Segoe UI Symbol")) {
            fonteUnicode = new Font("Arial Unicode MS", Font.BOLD, 22);
            if (!fonteUnicode.getFamily().equals("Arial Unicode MS")) {
                fonteUnicode = new Font("Segoe UI Emoji", Font.BOLD, 22);
            }
        }
        titulo.setFont(fonteUnicode);
        titulo.setForeground(JanelaPrincipal.getCorPrimaria());
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        conteudo.add(titulo);
        conteudo.add(Box.createVerticalStrut(20));
        
        JPanel painelRoupa = new JPanel();
        painelRoupa.setLayout(new BoxLayout(painelRoupa, BoxLayout.Y_AXIS));
        painelRoupa.setBackground(JanelaPrincipal.getBranco());
        painelRoupa.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(JanelaPrincipal.getCorFundoEscuro()),"Informações da Roupa",0, 0, new Font("Segoe UI", Font.BOLD, 14)));
        
        String nomeDetalhes;
        if (item.getNome() != null) {
            nomeDetalhes = item.getNome();
        } else {
            nomeDetalhes = item.getTipo();
        }
        adicionarInfoLabel(painelRoupa, "Nome:", nomeDetalhes);
        adicionarInfoLabel(painelRoupa, "Tipo:", item.getTipo());
        adicionarInfoLabel(painelRoupa, "Cor:", item.getCor());
        adicionarInfoLabel(painelRoupa, "Tamanho:", item.getTamanho());
        adicionarInfoLabel(painelRoupa, "Conservação:", item.getConservacao());
        conteudo.add(painelRoupa);
        conteudo.add(Box.createVerticalStrut(15));
        
        JPanel painelEmprestimo = new JPanel();
        painelEmprestimo.setLayout(new BoxLayout(painelEmprestimo, BoxLayout.Y_AXIS));
        painelEmprestimo.setBackground(JanelaPrincipal.getBranco());
        painelEmprestimo.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(JanelaPrincipal.getCorFundoEscuro()),"Informações do Empréstimo",0, 0, new Font("Segoe UI", Font.BOLD, 14)));
        
        adicionarInfoLabel(painelEmprestimo, "Emprestado para:", item.getNomeEmprestario());
        
        if (item.getDataEmprestimo() != null) {
            adicionarInfoLabel(painelEmprestimo, "Data do empréstimo:", item.getDataEmprestimo().toString());
            
            if (item instanceof Sistema.Interfaces.IEmprestavel) {
                int diasEmprestimo = ((Sistema.Interfaces.IEmprestavel) item).quantidadeDeDiasDesdeOEmprestimo();
                adicionarInfoLabel(painelEmprestimo, "Dias emprestado:", String.valueOf(diasEmprestimo));
            }
        }
        
        conteudo.add(painelEmprestimo);
        conteudo.add(Box.createVerticalStrut(15));
        
        if (item.getObservacoesEmprestimo() != null && !item.getObservacoesEmprestimo().trim().isEmpty()) {
            JPanel painelObservacoes = new JPanel(new BorderLayout());
            painelObservacoes.setBackground(JanelaPrincipal.getBranco());
            painelObservacoes.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(JanelaPrincipal.getCorFundoEscuro()),"Observações",0, 0, new Font("Segoe UI", Font.BOLD, 14)));
            
            JTextArea areaObservacoes = new JTextArea(item.getObservacoesEmprestimo());
            areaObservacoes.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            areaObservacoes.setForeground(JanelaPrincipal.getTextoEscuro());
            areaObservacoes.setBackground(JanelaPrincipal.getBranco());
            areaObservacoes.setEditable(false);
            areaObservacoes.setLineWrap(true);
            areaObservacoes.setWrapStyleWord(true);
            areaObservacoes.setBorder(new EmptyBorder(10, 10, 10, 10));
            
            JScrollPane scrollObservacoes = new JScrollPane(areaObservacoes);
            scrollObservacoes.setPreferredSize(new Dimension(400, 100));
            scrollObservacoes.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
            scrollObservacoes.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            
            painelObservacoes.add(scrollObservacoes, BorderLayout.CENTER);
            conteudo.add(painelObservacoes);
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
    
    private void adicionarInfoLabel(JPanel painel, String rotulo, String valor) {
        JPanel linha = new JPanel(new FlowLayout(FlowLayout.LEFT));
        linha.setBackground(JanelaPrincipal.getBranco());
        
        JLabel labelRotulo = new JLabel(rotulo);
        labelRotulo.setFont(new Font("Segoe UI", Font.BOLD, 13));
        labelRotulo.setForeground(JanelaPrincipal.getTextoEscuro());
        labelRotulo.setPreferredSize(new Dimension(150, 20));
        linha.add(labelRotulo);
        
        String textoValor;
        if (valor != null) {
            textoValor = valor;
        } else {
            textoValor = "Não informado";
        }
        JLabel labelValor = new JLabel(textoValor);
        labelValor.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        labelValor.setForeground(JanelaPrincipal.getTextoEscuro());
        linha.add(labelValor);
        
        painel.add(linha);
    }
}