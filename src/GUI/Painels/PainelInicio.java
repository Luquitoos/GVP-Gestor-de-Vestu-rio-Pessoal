 package GUI.Painels;

import GUI.MetodosComponentesLayout.JanelaPrincipal;
import Sistema.ConceitosVerbos.Lavagem;
import Sistema.ConceitosVerbos.Look;
import Sistema.Gestores.GerenciadorEstatisticas;
import Sistema.Gestores.GerenciadorLavagem;
import Sistema.Gestores.GerenciadorLooks;
import Sistema.Gestores.GerenciadorVestuario;
import Sistema.vestimentas.ItemVestuarioAb;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class PainelInicio extends JPanel {
    private static final long serialVersionUID = 1L;
    private GerenciadorVestuario gerenciadorVestuario;
    private GerenciadorLavagem gerenciadorLavagem;
    private GerenciadorEstatisticas gerenciadorEstatisticas;
    private GerenciadorLooks gerenciadorLooks;
    
    public PainelInicio(GerenciadorVestuario gerenciadorVestuario, GerenciadorLavagem gerenciadorLavagem, GerenciadorEstatisticas gerenciadorEstatisticas, GerenciadorLooks gerenciadorLooks) {
        this.gerenciadorVestuario = gerenciadorVestuario;
        this.gerenciadorLavagem = gerenciadorLavagem;
        this.gerenciadorEstatisticas = gerenciadorEstatisticas;
        this.gerenciadorLooks = gerenciadorLooks;
        configurarPainel();
        criarConteudo();
    }
    
    private void configurarPainel() {
        setLayout(new BorderLayout());
        setBackground(JanelaPrincipal.getCorFundo());
    }
    
    private void criarConteudo() {
        JPanel cabecalho = criarCabecalho();
        add(cabecalho, BorderLayout.NORTH);
        
        JPanel conteudoPrincipal = new JPanel();
        conteudoPrincipal.setLayout(new BoxLayout(conteudoPrincipal, BoxLayout.Y_AXIS));
        conteudoPrincipal.setBackground(JanelaPrincipal.getCorFundo());
        conteudoPrincipal.setBorder(new EmptyBorder(40, 60, 40, 60));
        
        JPanel painelBoasVindas = criarPainelBoasVindas();
        conteudoPrincipal.add(painelBoasVindas);
        conteudoPrincipal.add(Box.createVerticalStrut(40));
        
        JPanel painelCards = criarPainelCards();
        conteudoPrincipal.add(painelCards);
        conteudoPrincipal.add(Box.createVerticalGlue());
        add(conteudoPrincipal, BorderLayout.CENTER);
    }
    
    private JPanel criarCabecalho() {
        JPanel cabecalho = new JPanel(new BorderLayout());
        cabecalho.setBackground(new Color(27, 94, 32));
        cabecalho.setBorder(new EmptyBorder(30, 40, 30, 40));
        
        JLabel titulo = new JLabel("Bem-vindo ao GVP");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titulo.setForeground(Color.WHITE);
        cabecalho.add(titulo, BorderLayout.WEST);
        return cabecalho;
    }
    
    private JPanel criarPainelBoasVindas() {
        JPanel painel = new JPanel();
        painel.setLayout(new BoxLayout(painel, BoxLayout.Y_AXIS));
        painel.setBackground(JanelaPrincipal.getCorFundo());
        painel.setMaximumSize(new Dimension(1000, 500));
        
        JPanel primeiraLinha = new JPanel(new GridLayout(1, 2, 20, 0));
        primeiraLinha.setBackground(JanelaPrincipal.getCorFundo());
        primeiraLinha.setMaximumSize(new Dimension(1000, 160));
        
        JPanel cardRoupaMaisUsada = criarCardRoupaMaisUsada();
        primeiraLinha.add(cardRoupaMaisUsada);
        
        JPanel cardLookMaisUsado = criarCardLookMaisUsado();
        primeiraLinha.add(cardLookMaisUsado);
        painel.add(primeiraLinha);
        painel.add(Box.createVerticalStrut(20));
        
        JPanel segundaLinha = new JPanel(new GridLayout(1, 2, 20, 0));
        segundaLinha.setBackground(JanelaPrincipal.getCorFundo());
        segundaLinha.setMaximumSize(new Dimension(1000, 160));
        
        JPanel cardEmprestimo = criarCardEmprestimoAtivo();
        segundaLinha.add(cardEmprestimo);
        
        JPanel cardLavagem = criarCardLavagemRecente();
        segundaLinha.add(cardLavagem);
        painel.add(segundaLinha);
        return painel;
    }
    
    private JPanel criarCardRoupaMaisUsada() {
        String icone = "👕";
        String titulo = "Roupa Mais Usada";
        String roupa = "Nenhuma roupa cadastrada";
        String info = "Adicione roupas para ver estatísticas";
        ItemVestuarioAb roupaObj = null;
        
        if (gerenciadorEstatisticas != null) {
            List<ItemVestuarioAb> roupasMaisUsadas = gerenciadorEstatisticas.getRoupasMaisUsadas(1);
            if (!roupasMaisUsadas.isEmpty()) {
                roupaObj = roupasMaisUsadas.get(0);
                if (roupaObj.getNome() != null) {
                    roupa = roupaObj.getNome();
                } else {
                    roupa = roupaObj.getTipo();
                }
                info = "Usada " + roupaObj.getQuantidadeUsos() + " vez(es)";
            }
        }
        return criarCardDashboard(icone, titulo, roupa, info, new Color(27, 94, 32), roupaObj);
    }
    
    private JPanel criarCardLookMaisUsado() {
        String icone = "✨";
        String titulo = "Look Mais Usado";
        String look = "Nenhum Look";
        String info = "Crie looks para ver estatísticas";
        Look lookObj = null;
        
        if (gerenciadorLooks != null) {
            List<Look> looksMaisUsados = gerenciadorLooks.listarLooksMaisUsados(1);
            
            if (!looksMaisUsados.isEmpty()) {
                lookObj = looksMaisUsados.get(0);
                look = lookObj.getNome();
                if (!lookObj.getHistoricoUtilizacoes().isEmpty()) {
                    Sistema.ConceitosVerbos.UtilizacaoLook utilizacaoRecente = null;
                    for (Sistema.ConceitosVerbos.UtilizacaoLook util : lookObj.getHistoricoUtilizacoes()) {
                        if (utilizacaoRecente == null || (util.getDataUtilizacao() != null && utilizacaoRecente.getDataUtilizacao() != null && util.getDataUtilizacao().after(utilizacaoRecente.getDataUtilizacao()))) {
                            utilizacaoRecente = util;
                        }
                    }
                    
                    if (utilizacaoRecente != null) {
                        String ocasiao;
                        if (utilizacaoRecente.getOcasiao() != null) {
                            ocasiao = utilizacaoRecente.getOcasiao();
                        } else {
                            ocasiao = "Sem ocasião";
                        }
                        
                        String periodo;
                        if (utilizacaoRecente.getPeriodo() != null) {
                            periodo = utilizacaoRecente.getPeriodo();
                        } else {
                            periodo = "Sem período";
                        }
                        String dataUso = "Sem data";
                        if (utilizacaoRecente.getDataUtilizacao() != null) {
                            java.text.SimpleDateFormat formato = new java.text.SimpleDateFormat("dd/MM/yyyy");
                            dataUso = formato.format(utilizacaoRecente.getDataUtilizacao());
                        }
                        info = "<html>" + "Usado " + lookObj.getQuantidadeUsos() + " vez(es)<br>" + "<b>Última ocasião:</b> " + ocasiao + "<br>" + "<b>Data:</b> " + dataUso + "<br>" + "<b>Período:</b> " + periodo + "</html>";
                    } else {
                        info = "Usado " + lookObj.getQuantidadeUsos() + " vez(es)";
                    }
                } else {
                    info = "Usado " + lookObj.getQuantidadeUsos() + " vez(es)";
                }
            }
        }
        return criarCardDashboardLook(icone, titulo, look, info, new Color(156, 39, 176), lookObj);
    }
    
    private JPanel criarCardEmprestimoAtivo() {
        String icone = "🤝";
        String titulo = "Empréstimo Ativo";
        String roupa = "Nenhum empréstimo ativo";
        String info = "Todas as roupas estão disponíveis";
        ItemVestuarioAb roupaObj = null;
        
        if (gerenciadorVestuario != null) {
            List<ItemVestuarioAb> roupasEmprestadas = gerenciadorVestuario.listarItensEmprestados();
            if (!roupasEmprestadas.isEmpty()) {
                roupaObj = null; for (ItemVestuarioAb r : roupasEmprestadas) { if (roupaObj == null || (r.getDataEmprestimo() != null && roupaObj.getDataEmprestimo() != null && r.getDataEmprestimo().after(roupaObj.getDataEmprestimo()))) { roupaObj = r; } }
                if (roupaObj.getNome() != null) {
                    roupa = roupaObj.getNome();
                } else {
                    roupa = roupaObj.getTipo();
                }
                info = "Emprestado para " + roupaObj.getNomeEmprestario();
                if (roupasEmprestadas.size() > 1) {
                    info += " (+" + (roupasEmprestadas.size() - 1) + " outros)";
                }
            }
        }
        return criarCardDashboard(icone, titulo, roupa, info, new Color(255, 152, 0), roupaObj);
    }
    
    private JPanel criarCardLavagemRecente() {
        String icone = "🧺";
        String titulo = "Última Lavagem";
        String lavagem = "Nenhuma lavagem registrada";
        String info = "Registre lavagens para acompanhar";
        
        if (gerenciadorLavagem != null) {
            List<Lavagem> lavagens = gerenciadorLavagem.listarTodasLavagens();
            if (!lavagens.isEmpty()) {
                Lavagem lavagemRecente = null;
                for (Lavagem l : lavagens) {
                    if (lavagemRecente == null || 
                        (l.getDataLavagem() != null && lavagemRecente.getDataLavagem() != null && l.getDataLavagem().after(lavagemRecente.getDataLavagem()))) {
                        lavagemRecente = l;
                    }
                }
                
                if (lavagemRecente != null) {
                    if (lavagemRecente.getDataLavagem() != null) {
                        lavagem = lavagemRecente.getDataLavagem().toString().substring(0, 10);
                    } else {
                        lavagem = "Data não informada";
                    }
                    List<ItemVestuarioAb> roupasLavadas = lavagemRecente.getRoupasLavadas();
                    if (!roupasLavadas.isEmpty()) {
                        ItemVestuarioAb primeiraRoupa = roupasLavadas.get(0);
                        String nomeRoupa;
                        if (primeiraRoupa.getNome() != null && !primeiraRoupa.getNome().trim().isEmpty()) {
                            nomeRoupa = primeiraRoupa.getNome();
                        } else {
                            nomeRoupa = primeiraRoupa.getTipo();
                        }
                        info = nomeRoupa + " - " + primeiraRoupa.getTamanho() + " - " + primeiraRoupa.getCor();
                        if (roupasLavadas.size() > 1) {
                            info += " (+" + (roupasLavadas.size() - 1) + " outras)";
                        }
                    } else {
                        info = "Nenhuma roupa registrada";
                    }
                }
            }
        }
        return criarCardDashboard(icone, titulo, lavagem, info, new Color(33, 150, 243));
    }
    
    private JPanel criarPainelCards() {
        JPanel container = new JPanel();
        container.setLayout(new BoxLayout(container, BoxLayout.Y_AXIS));
        container.setBackground(JanelaPrincipal.getCorFundo());
        
        JLabel tituloSecao = new JLabel("Acesso Rápido");
        tituloSecao.setFont(new Font("Segoe UI", Font.BOLD, 24));
        tituloSecao.setForeground(JanelaPrincipal.getTextoEscuro());
        tituloSecao.setAlignmentX(Component.CENTER_ALIGNMENT);
        container.add(tituloSecao);
        container.add(Box.createVerticalStrut(30));
        
        JPanel painel = new JPanel(new GridLayout(2, 2, 30, 30));
        painel.setBackground(JanelaPrincipal.getCorFundo());
        painel.setMaximumSize(new Dimension(900, 400));
        
        JPanel cardRoupas = criarCard("👕", "Gerenciar Roupas", "Adicione, edite e organize todas as suas roupas", new Color(27, 94, 32), "ROUPAS");
        painel.add(cardRoupas);
        
        JPanel cardLooks = criarCard("✨", "Criar Looks", "Monte combinações perfeitas e registre suas utilizações", JanelaPrincipal.getAzul(), "LOOKS");
        painel.add(cardLooks);
        
        JPanel cardEmprestimos = criarCard("🤝", "Empréstimos", "Controle quem está com suas roupas emprestadas",JanelaPrincipal.getLaranja(), "EMPRESTIMOS");
        painel.add(cardEmprestimos);
        
        JPanel cardEstatisticas = criarCard("📊", "Estatísticas", "Visualize dados sobre uso, preferências e muito mais",JanelaPrincipal.getVermelho(), "ESTATISTICAS");
        painel.add(cardEstatisticas);
        
        container.add(painel);
        return container;
    }
    
    private JPanel criarCardDashboard(String icone, String titulo, String conteudo, String info, Color cor) {
        return criarCardDashboard(icone, titulo, conteudo, info, cor, null);
    }
    
    private JPanel criarCardDashboard(String icone, String titulo, String conteudo, String info, Color cor, ItemVestuarioAb roupaObj) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(JanelaPrincipal.getBranco());
        card.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(JanelaPrincipal.getCorFundoEscuro(), 1),new EmptyBorder(15, 12, 15, 12)));
        
        JPanel cabecalho = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        cabecalho.setBackground(JanelaPrincipal.getBranco());
        
        if (!icone.isEmpty()) {
            JLabel labelIcone = new JLabel(icone);
            labelIcone.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20));
            cabecalho.add(labelIcone);
        }
        
        JLabel labelTitulo = new JLabel(titulo);
        labelTitulo.setFont(new Font("Segoe UI", Font.BOLD, 13));
        labelTitulo.setForeground(cor);
        cabecalho.add(labelTitulo);
        card.add(cabecalho);
        card.add(Box.createVerticalStrut(8));
        
        if (roupaObj != null) {
            String tipoCard = "Empréstimo Ativo".equals(titulo) ? "emprestimo" : "uso";
            JPanel cardRoupa = criarMiniCardRoupa(roupaObj, tipoCard);
            card.add(cardRoupa);
        } else {
            JPanel painelTextos = new JPanel(new BorderLayout());
            painelTextos.setBackground(JanelaPrincipal.getBranco());
            
            JPanel painelConteudo = new JPanel();
            painelConteudo.setLayout(new BoxLayout(painelConteudo, BoxLayout.Y_AXIS));
            painelConteudo.setBackground(JanelaPrincipal.getBranco());
            painelConteudo.setBorder(new EmptyBorder(5, 0, 5, 0));
            
            JLabel labelConteudo = new JLabel(conteudo);
            labelConteudo.setFont(new Font("Segoe UI", Font.BOLD, 15));
            labelConteudo.setForeground(JanelaPrincipal.getTextoEscuro());
            labelConteudo.setAlignmentX(Component.LEFT_ALIGNMENT);
            painelConteudo.add(labelConteudo);
            painelConteudo.add(Box.createVerticalStrut(5));
            
            JLabel labelInfo = new JLabel("<html><div style='width: 220px;'>" + info + "</div></html>");
            labelInfo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            labelInfo.setForeground(Color.GRAY);
            labelInfo.setAlignmentX(Component.LEFT_ALIGNMENT);
            painelConteudo.add(labelInfo);
            painelTextos.add(painelConteudo, BorderLayout.WEST);
            card.add(painelTextos);
        }
        return card;
    }
    
    private JPanel criarCardDashboardLook(String icone, String titulo, String conteudo, String info, Color cor, Look lookObj) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(JanelaPrincipal.getBranco());
        card.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(JanelaPrincipal.getCorFundoEscuro(), 1),new EmptyBorder(15, 12, 15, 12)));
        
        JPanel cabecalho = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        cabecalho.setBackground(JanelaPrincipal.getBranco());
        
        if (!icone.isEmpty()) {
            JLabel labelIcone = new JLabel(icone);
            labelIcone.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20));
            cabecalho.add(labelIcone);
        }
        
        JLabel labelTitulo = new JLabel(titulo);
        labelTitulo.setFont(new Font("Segoe UI", Font.BOLD, 13));
        labelTitulo.setForeground(cor);
        cabecalho.add(labelTitulo);
        card.add(cabecalho);
        card.add(Box.createVerticalStrut(8));
        
        if (lookObj != null) {
            JPanel cardLook = criarMiniCardLookDetalhado(lookObj, info);
            card.add(cardLook);
        } else {
            JPanel painelTextos = new JPanel(new BorderLayout());
            painelTextos.setBackground(JanelaPrincipal.getBranco());
            
            JPanel painelConteudo = new JPanel();
            painelConteudo.setLayout(new BoxLayout(painelConteudo, BoxLayout.Y_AXIS));
            painelConteudo.setBackground(JanelaPrincipal.getBranco());
            painelConteudo.setBorder(new EmptyBorder(5, 0, 5, 0));
            
            JLabel labelConteudo = new JLabel(conteudo);
            labelConteudo.setFont(new Font("Segoe UI", Font.BOLD, 15));
            labelConteudo.setForeground(JanelaPrincipal.getTextoEscuro());
            labelConteudo.setAlignmentX(Component.LEFT_ALIGNMENT);
            painelConteudo.add(labelConteudo);
            painelConteudo.add(Box.createVerticalStrut(5));
            
            JLabel labelInfo = new JLabel("<html><div style='width: 220px;'>" + info + "</div></html>");
            labelInfo.setFont(new Font("Segoe UI", Font.PLAIN, 11));
            labelInfo.setForeground(Color.GRAY);
            labelInfo.setAlignmentX(Component.LEFT_ALIGNMENT);
            labelInfo.setVerticalAlignment(SwingConstants.TOP);
            painelConteudo.add(labelInfo);
            painelTextos.add(painelConteudo, BorderLayout.WEST);
            card.add(painelTextos);
        }
        return card;
    }
    
        
    private JPanel criarMiniCardLookDetalhado(Look look, String infoDetalhada) {
        JPanel miniCard = new JPanel(new BorderLayout());
        miniCard.setBackground(JanelaPrincipal.getBranco());
        miniCard.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(JanelaPrincipal.getCorFundoEscuro(), 2),new EmptyBorder(8, 8, 8, 8)));
        miniCard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 120));
        miniCard.setPreferredSize(new Dimension(200, 120));
        
        JPanel painelIcone = new JPanel(new BorderLayout());
        painelIcone.setPreferredSize(new Dimension(55, 55));
        painelIcone.setBackground(new Color(156, 39, 176, 30));
        painelIcone.setBorder(BorderFactory.createLineBorder(new Color(156, 39, 176), 2));
        
        JLabel iconeLook = new JLabel("👗");
        iconeLook.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20));
        iconeLook.setHorizontalAlignment(SwingConstants.CENTER);
        iconeLook.setVerticalAlignment(SwingConstants.CENTER);
        painelIcone.add(iconeLook, BorderLayout.CENTER);
        miniCard.add(painelIcone, BorderLayout.WEST);
        
        JPanel painelInfo = new JPanel();
        painelInfo.setLayout(new BoxLayout(painelInfo, BoxLayout.Y_AXIS));
        painelInfo.setBackground(JanelaPrincipal.getBranco());
        painelInfo.setBorder(new EmptyBorder(3, 8, 3, 3));
        
        JLabel labelNome = new JLabel(look.getNome());
        labelNome.setFont(new Font("Segoe UI", Font.BOLD, 12));
        labelNome.setForeground(JanelaPrincipal.getTextoEscuro());
        painelInfo.add(labelNome);
        painelInfo.add(Box.createVerticalStrut(3));
        
        JLabel labelDetalhes = new JLabel(infoDetalhada);
        labelDetalhes.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        labelDetalhes.setForeground(new Color(156, 39, 176));
        labelDetalhes.setVerticalAlignment(SwingConstants.TOP);
        painelInfo.add(labelDetalhes);
        miniCard.add(painelInfo, BorderLayout.CENTER);
        
        return miniCard;
    }
    private JPanel criarMiniCardRoupa(ItemVestuarioAb roupa, String tipoInfo) {
        JPanel miniCard = new JPanel(new BorderLayout());
        miniCard.setBackground(JanelaPrincipal.getBranco());
        miniCard.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(JanelaPrincipal.getCorFundoEscuro(), 2),new EmptyBorder(8, 8, 8, 8)));
        miniCard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 85));
        miniCard.setPreferredSize(new Dimension(200, 85));
        
        JLabel imagemRoupa = new JLabel();
        imagemRoupa.setHorizontalAlignment(SwingConstants.CENTER);
        imagemRoupa.setVerticalAlignment(SwingConstants.CENTER);
        imagemRoupa.setPreferredSize(new Dimension(55, 55));
        imagemRoupa.setBorder(BorderFactory.createLineBorder(JanelaPrincipal.getCorFundoEscuro(), 1));
        
        if (roupa.getFoto() != null && !roupa.getFoto().isEmpty()) {
            try {
                ImageIcon imagemOriginal = new ImageIcon(roupa.getFoto());
                Image imagemRedimensionada = imagemOriginal.getImage().getScaledInstance(53, 53, Image.SCALE_SMOOTH);
                imagemRoupa.setIcon(new ImageIcon(imagemRedimensionada));
            } catch (Exception e) {
                imagemRoupa.setText("👕");
                imagemRoupa.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 22));
            }
        } else {
            imagemRoupa.setText("👕");
            imagemRoupa.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 22));
        }
        miniCard.add(imagemRoupa, BorderLayout.WEST);
        JPanel painelInfo = new JPanel();
        painelInfo.setLayout(new BoxLayout(painelInfo, BoxLayout.Y_AXIS));
        painelInfo.setBackground(JanelaPrincipal.getBranco());
        painelInfo.setBorder(new EmptyBorder(3, 8, 3, 3));
        
        String nomeRoupa;
        if (roupa.getNome() != null) {
            nomeRoupa = roupa.getNome();
        } else {
            nomeRoupa = roupa.getTipo();
        }
        JLabel labelNome = new JLabel(nomeRoupa);
        labelNome.setFont(new Font("Segoe UI", Font.BOLD, 12));
        labelNome.setForeground(JanelaPrincipal.getTextoEscuro());
        painelInfo.add(labelNome);
        
        JLabel labelDetalhes = new JLabel(roupa.getCor() + " • " + roupa.getTamanho());
        labelDetalhes.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        labelDetalhes.setForeground(Color.GRAY);
        painelInfo.add(labelDetalhes);
        
        if ("emprestimo".equals(tipoInfo)) {
            JLabel labelPara = new JLabel("Para: " + roupa.getNomeEmprestario());
            labelPara.setFont(new Font("Segoe UI", Font.PLAIN, 9));
            labelPara.setForeground(new Color(255, 152, 0));
            painelInfo.add(labelPara);
            
            if (roupa.getDataEmprestimo() != null) {
                JLabel labelData = new JLabel("Em: " + roupa.getDataEmprestimo().toString().substring(0, 10));
                labelData.setFont(new Font("Segoe UI", Font.PLAIN, 8));
                labelData.setForeground(Color.GRAY);
                painelInfo.add(labelData);
            }
        } else {
            JLabel labelUsos = new JLabel("Usada " + roupa.getQuantidadeUsos() + " vez(es)");
            labelUsos.setFont(new Font("Segoe UI", Font.PLAIN, 9));
            labelUsos.setForeground(new Color(27, 94, 32));
            painelInfo.add(labelUsos);
        }
        miniCard.add(painelInfo, BorderLayout.CENTER);
        return miniCard;
    }
    
    private JPanel criarCard(String icone, String titulo, String descricao, Color cor, String painel) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(JanelaPrincipal.getBranco());
        card.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(JanelaPrincipal.getCorFundoEscuro(), 1),new EmptyBorder(25, 20, 25, 20)));
        
        card.addMouseListener(new MouseAdapter() {
        public void mouseEntered(MouseEvent evt) {
            card.setBackground(JanelaPrincipal.getCorFundo());
            card.setCursor(new Cursor(Cursor.HAND_CURSOR));
        }
            

        public void mouseExited(MouseEvent evt) {
            card.setBackground(JanelaPrincipal.getBranco());
            card.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
        }
            
        public void mouseClicked(MouseEvent evt) {
            navegarParaPainel(painel);
        }
        });
        
        JLabel labelIcone = new JLabel(icone);
        labelIcone.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 40));
        labelIcone.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(labelIcone);
        card.add(Box.createVerticalStrut(15));
        
        JLabel labelTitulo = new JLabel(titulo);
        labelTitulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        labelTitulo.setForeground(cor);
        labelTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(labelTitulo);
        card.add(Box.createVerticalStrut(10));
        
        JLabel labelDescricao = new JLabel("<html><div style='text-align: center; width: 180px;'>" + descricao + "</div></html>");
        labelDescricao.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        labelDescricao.setForeground(JanelaPrincipal.getTextoEscuro());
        labelDescricao.setAlignmentX(Component.CENTER_ALIGNMENT);
        labelDescricao.setHorizontalAlignment(SwingConstants.CENTER);
        card.add(labelDescricao);
        return card;
    }
    
    private void navegarParaPainel(String nomePainel) {
        Container parent = getParent();
        while (parent != null && !(parent instanceof JanelaPrincipal)) {
            parent = parent.getParent();
        }
        if (parent instanceof JanelaPrincipal) {
            JanelaPrincipal janela = (JanelaPrincipal) parent;
            janela.mostrarPainel(nomePainel);
        }
    }
    
    public void atualizarDados() {
        removeAll();
        criarConteudo();
        revalidate();
        repaint();
    }
}
