package GUI.Painels;

import GUI.Dialogo.DialogoEditarItem;
import GUI.MetodosComponentesLayout.CatalogoComPaginacao;
import GUI.MetodosComponentesLayout.JanelaPrincipal;
import Sistema.Gestores.GerenciadorVestuario;
import Sistema.vestimentas.ItemVestuarioAb;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.List;
import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class PainelCatalogo extends JPanel {
    private static final long serialVersionUID = 1L;
    private GerenciadorVestuario gerenciador;
    private CatalogoComPaginacao<ItemVestuarioAb> catalogoPaginado;
    private ItemVestuarioAb itemSelecionado;
    private JPanel cartaoSelecionado;
    
    public PainelCatalogo(GerenciadorVestuario gerenciador) {
        this.gerenciador = gerenciador;
        configurarPainel();
        criarInterface();
        atualizarCatalogo();
    }
    
        
    public ItemVestuarioAb getItemSelecionado() {
        return itemSelecionado;
    }
    
    private void configurarPainel() {
        setLayout(new BorderLayout());
        setBackground(JanelaPrincipal.getCorFundo());
    }
    
    private void criarInterface() {
        catalogoPaginado = new CatalogoComPaginacao<>(this::criarCartaoItem);
        JPanel conteudo = new JPanel(new BorderLayout());
        conteudo.setBackground(JanelaPrincipal.getCorFundo());
        conteudo.setBorder(new EmptyBorder(20, 30, 20, 30));     
        conteudo.add(catalogoPaginado, BorderLayout.CENTER);
        add(conteudo, BorderLayout.CENTER);
    }
        
    public void buscarItens(String textoBusca) {
        if (textoBusca == null || textoBusca.trim().isEmpty()) {
            atualizarCatalogo();
            return;
        }
        
        List<ItemVestuarioAb> todosItens = gerenciador.listarTodosItens();
        List<ItemVestuarioAb> itensFiltrados = new java.util.ArrayList<>();
        
        for (ItemVestuarioAb item : todosItens) {
            if ((item.getNome() != null && item.getNome().toLowerCase().contains(textoBusca.toLowerCase())) ||
                item.getTipo().toLowerCase().contains(textoBusca.toLowerCase()) ||
                item.getCor().toLowerCase().contains(textoBusca.toLowerCase()) ||
                item.getTamanho().toLowerCase().contains(textoBusca.toLowerCase())) {
                itensFiltrados.add(item);
            }
        }
        catalogoPaginado.atualizarItens(itensFiltrados);
    }
    
    public void atualizarCatalogo() {
        List<ItemVestuarioAb> itens = gerenciador.listarTodosItens();
        catalogoPaginado.atualizarItens(itens);
    }
    
    public void aplicarFiltros(String tipo, String tamanho, String estado) {
        List<ItemVestuarioAb> todosItens = gerenciador.listarTodosItens();
        List<ItemVestuarioAb> itensFiltrados = new java.util.ArrayList<>();
        
        for (ItemVestuarioAb item : todosItens) {
            boolean passaTipo = tipo.equals("Todos") || item.getTipo().equals(tipo);
            boolean passaTamanho = tamanho.equals("Todos") || item.getTamanho().equals(tamanho);
            boolean passaEstado = estado.equals("Todos") || item.getConservacao().equals(estado);
            
            if (passaTipo && passaTamanho && passaEstado) {
                itensFiltrados.add(item);
            }
        }
        catalogoPaginado.atualizarItens(itensFiltrados);
    }
    
    private JPanel criarCartaoItem(ItemVestuarioAb item) {
        JPanel cartao = new JPanel();
        cartao.setLayout(new BorderLayout());
        cartao.setBackground(Color.WHITE);
        cartao.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Color.BLACK, 2), new EmptyBorder(8, 8, 8, 8)));
        cartao.setPreferredSize(new Dimension(150, 220));
        cartao.setMinimumSize(new Dimension(150, 220));
        cartao.setMaximumSize(new Dimension(150, 220));
        
        JPanel painelImagem = new JPanel();
        painelImagem.setLayout(new BorderLayout());
        painelImagem.setBackground(JanelaPrincipal.getCorFundoEscuro());
        painelImagem.setPreferredSize(new Dimension(134, 90));
        painelImagem.setMinimumSize(new Dimension(134, 90));
        painelImagem.setMaximumSize(new Dimension(134, 90));
        
        JLabel labelImagem = criarLabelImagem(item);
        painelImagem.add(labelImagem, BorderLayout.CENTER);
        cartao.add(painelImagem, BorderLayout.NORTH);
        
        JPanel painelInfo = new JPanel();
        painelInfo.setLayout(new BoxLayout(painelInfo, BoxLayout.Y_AXIS));
        painelInfo.setBackground(Color.WHITE);
        painelInfo.setBorder(new EmptyBorder(8, 4, 4, 4));
        
        String nomeExibir;
        if (item.getNome() != null && !item.getNome().trim().isEmpty()) {
            nomeExibir = item.getNome();
        } else {
            nomeExibir = item.getTipo();
        }
        JLabel labelNome = new JLabel(nomeExibir);
        labelNome.setFont(new Font("Segoe UI", Font.BOLD, 16));
        labelNome.setForeground(JanelaPrincipal.getCorSecundaria());
        labelNome.setAlignmentX(Component.CENTER_ALIGNMENT);
        painelInfo.add(labelNome);
        
        JLabel labelTipo = new JLabel("Tipo: " + item.getTipo());
        labelTipo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        labelTipo.setForeground(JanelaPrincipal.getTextoEscuro());
        labelTipo.setAlignmentX(Component.CENTER_ALIGNMENT);
        painelInfo.add(labelTipo);
        
        painelInfo.add(Box.createVerticalStrut(2));
        
        JLabel labelCor = new JLabel("Cor: " + item.getCor());
        labelCor.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        labelCor.setForeground(JanelaPrincipal.getTextoEscuro());
        labelCor.setAlignmentX(Component.CENTER_ALIGNMENT);
        painelInfo.add(labelCor);
        
        JLabel labelTamanho = new JLabel("Tamanho: " + item.getTamanho());
        labelTamanho.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        labelTamanho.setForeground(JanelaPrincipal.getTextoEscuro());
        labelTamanho.setAlignmentX(Component.CENTER_ALIGNMENT);
        painelInfo.add(labelTamanho);
        
        JLabel labelConservacao = new JLabel("Estado: " + item.getConservacao());
        labelConservacao.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        labelConservacao.setForeground(getCorConservacao(item.getConservacao()));
        labelConservacao.setAlignmentX(Component.CENTER_ALIGNMENT);
        painelInfo.add(labelConservacao);
        painelInfo.add(Box.createVerticalStrut(4));
        
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));
        painelBotoes.setBackground(Color.WHITE);
        
        JButton botaoEditar = criarBotaoIcone("✏", "Editar", JanelaPrincipal.getCorAccent());
        botaoEditar.addActionListener(event -> editarItem(item));
        painelBotoes.add(botaoEditar);
        
        JButton botaoExcluir = criarBotaoIcone("🗑", "Excluir", JanelaPrincipal.getVermelho());
        botaoExcluir.addActionListener(event -> excluirItem(item));
        painelBotoes.add(botaoExcluir);
        painelInfo.add(painelBotoes);
        cartao.add(painelInfo, BorderLayout.CENTER);
        
        MouseAdapter seletorItem = new MouseAdapter() {
        public void mouseClicked(MouseEvent e) {
            selecionarItem(item, cartao);
        }
            
        public void mouseEntered(MouseEvent e) {
            if (cartao != cartaoSelecionado) {
                cartao.setBackground(JanelaPrincipal.getCorFundoEscuro());
                cartao.setCursor(new Cursor(Cursor.HAND_CURSOR));
            }
        }
            
        public void mouseExited(MouseEvent e) {
            if (cartao != cartaoSelecionado) {
                cartao.setBackground(Color.WHITE);
                cartao.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
            }
        }
        };
        cartao.addMouseListener(seletorItem);
        painelImagem.addMouseListener(seletorItem);
        painelInfo.addMouseListener(seletorItem);
        return cartao;
    }
    
    private void selecionarItem(ItemVestuarioAb item, JPanel cartao) {
        if (cartaoSelecionado != null) {
            cartaoSelecionado.setBackground(Color.WHITE);
            cartaoSelecionado.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(Color.BLACK, 2),new EmptyBorder(8, 8, 8, 8)));
        }
        
        itemSelecionado = item;
        cartaoSelecionado = cartao;
        cartao.setBackground(JanelaPrincipal.getCorAccent().brighter());
        cartao.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(JanelaPrincipal.getCorAccent(), 3),new EmptyBorder(7, 7, 7, 7)));
        cartao.revalidate();
        cartao.repaint();
    }
    
    private JLabel criarLabelImagem(ItemVestuarioAb item) {
        JLabel label = new JLabel();
        label.setHorizontalAlignment(SwingConstants.CENTER);
        label.setVerticalAlignment(SwingConstants.CENTER);
        
        if (item.getFoto() != null && !item.getFoto().trim().isEmpty()) {
            try {
                File arquivoImagem = new File(item.getFoto());
                if (arquivoImagem.exists()) {
                    BufferedImage imagemOriginal = ImageIO.read(arquivoImagem);
                    Image imagemRedimensionada = imagemOriginal.getScaledInstance(134, 90, Image.SCALE_SMOOTH);
                    label.setIcon(new ImageIcon(imagemRedimensionada));
                } else {
                    label.setText("📷");
                    label.setFont(new Font("Segoe UI", Font.PLAIN, 30));
                    label.setForeground(Color.BLACK);
                }
            } catch (Exception e) {
                label.setText("📷");
                label.setFont(new Font("Segoe UI", Font.PLAIN, 30));
                label.setForeground(Color.BLACK);
            }
        } else {
            label.setText("📷");
            label.setFont(new Font("Segoe UI", Font.PLAIN, 30));
            label.setForeground(Color.BLACK);
        }
        return label;
    }
    
    private JButton criarBotaoIcone(String icone, String tooltip, Color cor) {
        JButton botao = new JButton(icone);
        botao.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        botao.setForeground(JanelaPrincipal.getBranco());
        botao.setBackground(cor);
        botao.setBorder(BorderFactory.createEmptyBorder(6, 12, 6, 12));
        botao.setFocusPainted(false);
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
        botao.setToolTipText(tooltip);
        botao.setPreferredSize(new Dimension(60, 28));
        
        botao.addMouseListener(new java.awt.event.MouseAdapter() {
            Color corOriginal = cor;
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                botao.setBackground(corOriginal.darker());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                botao.setBackground(corOriginal);
            }
        });
        return botao;
    }
    
    private Color getCorConservacao(String conservacao) {
        if ("Excelente".equals(conservacao)) {
            return new Color(34, 139, 34);
        } else if ("Boa".equals(conservacao)) {
            return new Color(255, 165, 0);
        } else if ("Regular".equals(conservacao)) {
            return new Color(255, 140, 0);
        } else if ("Ruim".equals(conservacao)) {
            return new Color(220, 20, 60);
        } else {
            return JanelaPrincipal.getTextoEscuro();
        }
    }
    
    private void editarItem(ItemVestuarioAb item) {
        Frame parentFrame = (Frame) SwingUtilities.getWindowAncestor(this);
        DialogoEditarItem dialogo = new DialogoEditarItem(parentFrame, gerenciador, item);
        dialogo.setVisible(true);
        
        if (dialogo.isItemEditado()) {
            atualizarCatalogo();
        }
    }
    
    private void excluirItem(ItemVestuarioAb item) {
        int confirmacao = JOptionPane.showConfirmDialog(this, "Tem certeza que deseja excluir este item?\n" + item.getTipo() + " - " + item.getCor(), "Confirmar Exclusão", JOptionPane.YES_NO_OPTION);
        
        if (confirmacao == JOptionPane.YES_OPTION) {
            if (gerenciador.excluirItem(item.getId())) {
                atualizarCatalogo();
                JOptionPane.showMessageDialog(this, "Item excluído", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Não foi possível excluir o item. Verifique se não está emprestado.", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}