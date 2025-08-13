package GUI.MetodosComponentesLayout;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import GUI.Painels.PainelEmprestimos;
import GUI.Painels.PainelEstatisticas;
import GUI.Painels.PainelInicio;
import GUI.Painels.PainelItens;
import GUI.Painels.PainelLavagem;
import GUI.Painels.PainelLooks;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import Sistema.Gestores.GerenciadorVestuario;
import Sistema.Gestores.GerenciadorLooks;
import Sistema.Gestores.GerenciadorLavagem;
import Sistema.Gestores.GerenciadorEstatisticas;

public class JanelaPrincipal extends JFrame {
    private static final long serialVersionUID = 1L;
    private static final Color COR_PRIMARIA = new Color(33, 37, 41);
    private static final Color COR_SECUNDARIA = new Color(52, 58, 64);
    private static final Color COR_ACCENT = new Color(0, 123, 255);
    private static final Color COR_FUNDO = new Color(248, 245, 240);
    private static final Color COR_FUNDO_ESCURO = new Color(240, 235, 228);
    private static final Color BRANCO = Color.WHITE;
    private static final Color TEXTO_ESCURO = new Color(33, 33, 33);
    private static final Color VERMELHO = new Color(244, 67, 54);
    private static final Color LARANJA = new Color(255, 152, 0);
    private static final Color AZUL = new Color(33, 150, 243);
    private GerenciadorVestuario gerenciadorVestuario;
    private GerenciadorLooks gerenciadorLooks;
    private GerenciadorLavagem gerenciadorLavagem;
    private GerenciadorEstatisticas gerenciadorEstatisticas;
    private JPanel painelPrincipal;
    private CardLayout layoutCards;
    private PainelInicio painelInicio;
    private PainelEmprestimos painelEmprestimos;
    private PainelLavagem painelLavagem;
    private PainelEstatisticas painelEstatisticas;
    
    public JanelaPrincipal() {
        inicializarGerenciadores();
        configurarJanela();
        criarInterface();
    }
    
    private void inicializarGerenciadores() {
        gerenciadorVestuario = new GerenciadorVestuario();
        gerenciadorLooks = new GerenciadorLooks();
        gerenciadorLavagem = new GerenciadorLavagem();
        gerenciadorEstatisticas = new GerenciadorEstatisticas(gerenciadorVestuario, gerenciadorLooks, gerenciadorLavagem);
    }
    
    private void configurarJanela() {
        setTitle("GVP - Gestor de Vestuário Pessoal");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setMinimumSize(new Dimension(1200, 800));
        
        try {
            setIconImage(Toolkit.getDefaultToolkit().createImage("icon.png"));
        } catch (Exception e) {
        }
    }
    
    private void criarInterface() {
        setLayout(new BorderLayout());
        getContentPane().setBackground(COR_FUNDO);
        
        JPanel barraLateral = criarBarraLateral();
        add(barraLateral, BorderLayout.WEST);
        layoutCards = new CardLayout();
        painelPrincipal = new JPanel(layoutCards);
        painelPrincipal.setBackground(COR_FUNDO);
        painelInicio = new PainelInicio(gerenciadorVestuario, gerenciadorLavagem, gerenciadorEstatisticas, gerenciadorLooks);
        painelEmprestimos = new PainelEmprestimos(gerenciadorVestuario);
        painelLavagem = new PainelLavagem(gerenciadorLavagem, gerenciadorVestuario);
        painelEstatisticas = new PainelEstatisticas(gerenciadorEstatisticas);
        painelPrincipal.add(painelInicio, "INICIO");
        painelPrincipal.add(new PainelItens(gerenciadorVestuario), "ROUPAS");
        painelPrincipal.add(new PainelLooks(gerenciadorLooks, gerenciadorVestuario), "LOOKS");
        painelPrincipal.add(painelEmprestimos, "EMPRESTIMOS");
        painelPrincipal.add(painelLavagem, "LAVAGEM");
        painelPrincipal.add(painelEstatisticas, "ESTATISTICAS");
        add(painelPrincipal, BorderLayout.CENTER);
        layoutCards.show(painelPrincipal, "INICIO");
        setVisible(true);
    }
    
    private JPanel criarBarraLateral() {
        JPanel barra = new JPanel();
        barra.setLayout(new BoxLayout(barra, BoxLayout.Y_AXIS));
        barra.setBackground(COR_PRIMARIA);
        barra.setPreferredSize(new Dimension(280, 0));
        barra.setBorder(new EmptyBorder(30, 20, 30, 20));
        
        JPanel cabecalho = criarCabecalho();
        barra.add(cabecalho);
        barra.add(Box.createVerticalStrut(40));
        
        String[] itensMenu = {"Início", "Roupas", "Looks", "Empréstimos", "Lavagem", "Estatísticas"};
        String[] nomePaineis = {"INICIO", "ROUPAS", "LOOKS", "EMPRESTIMOS", "LAVAGEM", "ESTATISTICAS"};
        
        for (int i = 0; i < itensMenu.length; i++) {
            JButton botao = criarBotaoMenu(itensMenu[i], nomePaineis[i]);
            barra.add(botao);
            barra.add(Box.createVerticalStrut(15));
        }
        
        barra.add(Box.createVerticalGlue());
        return barra;
    }
    
    private JPanel criarCabecalho() {
        JPanel cabecalho = new JPanel();
        cabecalho.setLayout(new BoxLayout(cabecalho, BoxLayout.Y_AXIS));
        cabecalho.setBackground(COR_PRIMARIA);
        
        JLabel icone = new JLabel("👔");
        icone.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 48));
        icone.setAlignmentX(Component.CENTER_ALIGNMENT);
        cabecalho.add(icone);
        cabecalho.add(Box.createVerticalStrut(15));
        
        JLabel titulo = new JLabel("GVP");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 32));
        titulo.setForeground(BRANCO);
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        cabecalho.add(titulo);
        
        JLabel subtitulo = new JLabel("Gestor de Vestuário");
        subtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitulo.setForeground(COR_ACCENT);
        subtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        cabecalho.add(subtitulo);
        
        return cabecalho;
    }
    
    private JButton criarBotaoMenu(String texto, String nomePainel) {
        JButton botao = new JButton(texto);
        botao.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        botao.setForeground(BRANCO);
        botao.setBackground(COR_SECUNDARIA);
        botao.setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 25));
        botao.setFocusPainted(false);
        botao.setAlignmentX(Component.CENTER_ALIGNMENT);
        botao.setMaximumSize(new Dimension(220, 50));
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));

        botao.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                botao.setBackground(COR_ACCENT);
                botao.setForeground(BRANCO);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                botao.setBackground(COR_SECUNDARIA);
                botao.setForeground(BRANCO);
            }
        });
        
        botao.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                layoutCards.show(painelPrincipal, nomePainel);
            }
        });
        
        return botao;
    }
    
    public static JButton criarBotaoEstilizado(String texto, Color corFundo) {
        JButton botao = new JButton(texto);
        botao.setFont(criarFonteUnicode(Font.PLAIN, 14));
        botao.setForeground(BRANCO);
        botao.setBackground(corFundo);
        botao.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        botao.setFocusPainted(false);
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        botao.addMouseListener(new java.awt.event.MouseAdapter() {
            Color corOriginal = corFundo;
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                botao.setBackground(corOriginal.darker());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                botao.setBackground(corOriginal);
            }
        });
        
        return botao;
    }
    
    public void mostrarPainel(String nomePainel) {
        layoutCards.show(painelPrincipal, nomePainel);
    }
    
    public void atualizarPaineis() {
        SwingUtilities.invokeLater(() -> {
            if (painelInicio != null) {
                painelInicio.atualizarDados();
            }
            if (painelEmprestimos != null) {
                painelEmprestimos.atualizarInterface();
            }
            if (painelEstatisticas != null) {
                painelEstatisticas.atualizarEstatisticas();
            }
        });
    }
    
    public static void atualizarPaineisGlobal(Component componente) {
        Container parent = componente.getParent();
        while (parent != null && !(parent instanceof JanelaPrincipal)) {
            parent = parent.getParent();
        }
        
        if (parent instanceof JanelaPrincipal) {
            ((JanelaPrincipal) parent).atualizarPaineis();
        }
    }
    
    public static Color getCorPrimaria() { 
        return COR_PRIMARIA; 
    }
    public static Color getCorSecundaria() { 
        return COR_SECUNDARIA; 
    }
    public static Color getCorAccent() {
         return COR_ACCENT; 
    }
    public static Color getCorFundo() { 
        return COR_FUNDO; 
    }
    public static Color getCorFundoEscuro() { 
        return COR_FUNDO_ESCURO; 
    }
    public static Color getBranco() { 
        return BRANCO; 
    }
    public static Color getTextoEscuro() { 
        return TEXTO_ESCURO; 
    }
    public static Color getVermelho() { 
        return VERMELHO; 
    }
    public static Color getLaranja() { 
        return LARANJA; 
    }
    public static Color getAzul() { 
        return AZUL; 
    }
    
    public static Font criarFonteUnicode(int estilo, int tamanho) {
        Font fonteUnicode = new Font("Segoe UI Emoji", estilo, tamanho);
        if (!fonteUnicode.getFamily().equals("Segoe UI Emoji")) {
            fonteUnicode = new Font("Segoe UI Symbol", estilo, tamanho);
            if (!fonteUnicode.getFamily().equals("Segoe UI Symbol")) {
                fonteUnicode = new Font("Arial Unicode MS", estilo, tamanho);
            }
        }
        return fonteUnicode;
    }
}