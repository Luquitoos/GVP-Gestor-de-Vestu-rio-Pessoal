package GUI.MetodosComponentesLayout;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class CatalogoComPaginacao<T> extends JPanel {
    private static final long serialVersionUID = 1L;
    private static final int ITENS_POR_PAGINA = 1000;
    private JPanel painelItens;
    private JPanel painelPaginacao;
    private JLabel labelPagina;
    private JButton botaoAnterior;
    private JButton botaoProximo;
    private List<T> todosItens;
    private int paginaAtual = 0;
    private int totalPaginas = 0;
    private String iconeVazio = "👕";
    private String textoVazio = "Nenhuma roupa";
    
    public interface CriadorCard<T> {
        JPanel criarCard(T item);
    }
    
    private CriadorCard<T> criadorCard;
    
    public CatalogoComPaginacao(CriadorCard<T> criadorCard) {
        this.criadorCard = criadorCard;
        configurarPainel();
        criarInterface();
    }
    
    public CatalogoComPaginacao(CriadorCard<T> criadorCard, String iconeVazio, String textoVazio) {
        this.criadorCard = criadorCard;
        this.iconeVazio = iconeVazio;
        this.textoVazio = textoVazio;
        configurarPainel();
        criarInterface();
    }
    
    private void configurarPainel() {
        setLayout(new BorderLayout());
        setBackground(JanelaPrincipal.getCorFundo());
    }
    
    private void criarInterface() {
        painelItens = new JPanel();
        painelItens.setLayout(new QuebraLinhaLayoutCatalogo(FlowLayout.LEFT, 15, 15));
        painelItens.setBackground(JanelaPrincipal.getCorFundo());
        painelItens.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        JScrollPane scrollPane = new JScrollPane(painelItens);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setBorder(null);
        scrollPane.getViewport().setBackground(JanelaPrincipal.getCorFundo());
        add(scrollPane, BorderLayout.CENTER);
        criarPainelPaginacao();
        add(painelPaginacao, BorderLayout.SOUTH);
    }
    
    private void criarPainelPaginacao() {
        painelPaginacao = new JPanel(new FlowLayout(FlowLayout.CENTER));
        painelPaginacao.setBackground(JanelaPrincipal.getCorFundo());
        painelPaginacao.setBorder(new EmptyBorder(10, 10, 20, 10));
        botaoAnterior = JanelaPrincipal.criarBotaoEstilizado("◀ Anterior", JanelaPrincipal.getCorPrimaria());
        botaoAnterior.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (paginaAtual > 0) {
                    paginaAtual--;
                    atualizarCatalogo();
                }
            }
        });
        painelPaginacao.add(botaoAnterior);
        labelPagina = new JLabel("Página 1 de 1");
        labelPagina.setFont(new Font("Segoe UI", Font.BOLD, 14));
        labelPagina.setForeground(JanelaPrincipal.getTextoEscuro());
        labelPagina.setBorder(new EmptyBorder(0, 20, 0, 20));
        painelPaginacao.add(labelPagina);
        botaoProximo = JanelaPrincipal.criarBotaoEstilizado("Próximo ▶", JanelaPrincipal.getCorPrimaria());
        botaoProximo.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (paginaAtual < totalPaginas - 1) {
                    paginaAtual++;
                    atualizarCatalogo();
                }
            }
        });
        painelPaginacao.add(botaoProximo);
        painelPaginacao.setVisible(false);
    }
    public void atualizarItens(List<T> itens) {
        this.todosItens = itens;
        this.paginaAtual = 0;
        
        if (itens == null || itens.isEmpty()) {
            totalPaginas = 0;
            painelPaginacao.setVisible(false);
        } else {
            totalPaginas = (int) Math.ceil((double) itens.size() / ITENS_POR_PAGINA);
            painelPaginacao.setVisible(totalPaginas > 1);
        }
        
        atualizarCatalogo();
    }

    private void atualizarCatalogo() {
        painelItens.removeAll();
        
        if (todosItens == null || todosItens.isEmpty()) {
            JPanel painelVazio = new JPanel();
            painelVazio.setLayout(new BoxLayout(painelVazio, BoxLayout.Y_AXIS));
            painelVazio.setBackground(JanelaPrincipal.getCorFundo());
            
            JLabel icone = new JLabel(iconeVazio);
            icone.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 48));
            icone.setAlignmentX(Component.CENTER_ALIGNMENT);
            icone.setForeground(Color.GRAY);
            
            JLabel mensagem = new JLabel(textoVazio);
            mensagem.setFont(new Font("Segoe UI", Font.PLAIN, 16));
            mensagem.setAlignmentX(Component.CENTER_ALIGNMENT);
            mensagem.setForeground(Color.GRAY);
            
            painelVazio.add(Box.createVerticalGlue());
            painelVazio.add(icone);
            painelVazio.add(Box.createVerticalStrut(10));
            painelVazio.add(mensagem);
            painelVazio.add(Box.createVerticalGlue());
            
            painelItens.setLayout(new BorderLayout());
            painelItens.add(painelVazio, BorderLayout.CENTER);
        } else {
            painelItens.setLayout(new QuebraLinhaLayoutCatalogo(FlowLayout.LEFT, 15, 15));
            int indiceInicio = paginaAtual * ITENS_POR_PAGINA;
            int indiceFim = Math.min(indiceInicio + ITENS_POR_PAGINA, todosItens.size());
            
            for (int i = indiceInicio; i < indiceFim; i++) {
                T item = todosItens.get(i);
                JPanel card = criadorCard.criarCard(item);
                painelItens.add(card);
            }
        }
        atualizarControlesPaginacao();
        painelItens.revalidate();
        painelItens.repaint();
    }
    private void atualizarControlesPaginacao() {
        if (totalPaginas <= 1) {
            painelPaginacao.setVisible(false);
            return;
        }
        painelPaginacao.setVisible(true);
        labelPagina.setText("Página " + (paginaAtual + 1) + " de " + totalPaginas);
        botaoAnterior.setEnabled(paginaAtual > 0);
        botaoProximo.setEnabled(paginaAtual < totalPaginas - 1);
        Color corAtiva = JanelaPrincipal.getCorPrimaria();
        Color corInativa = Color.GRAY;
        
        Color corBotaoAnterior;
        if (botaoAnterior.isEnabled()) {
            corBotaoAnterior = corAtiva;
        } else {
            corBotaoAnterior = corInativa;
        }
        botaoAnterior.setBackground(corBotaoAnterior);
        Color corBotaoProximo;
        if (botaoProximo.isEnabled()) {
            corBotaoProximo = corAtiva;
        } else {
            corBotaoProximo = corInativa;
        }
        botaoProximo.setBackground(corBotaoProximo);
    }
    public int getPaginaAtual() {
        return paginaAtual;
    }
    
    public int getTotalPaginas() {
        return totalPaginas;
    }
    
    public void irParaPagina(int pagina) {
        if (pagina >= 0 && pagina < totalPaginas) {
            this.paginaAtual = pagina;
            atualizarCatalogo();
        }
    }
    
    public List<T> getItensVisiveis() {
        if (todosItens == null || todosItens.isEmpty()) {
            return List.of();
        }
        
        int indiceInicio = paginaAtual * ITENS_POR_PAGINA;
        int indiceFim = Math.min(indiceInicio + ITENS_POR_PAGINA, todosItens.size());
        
        return todosItens.subList(indiceInicio, indiceFim);
    }
    
    }