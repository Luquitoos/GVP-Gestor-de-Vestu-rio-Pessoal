package GUI.Dialogo;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import GUI.MetodosComponentesLayout.JanelaPrincipal;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import Sistema.Gestores.GerenciadorVestuario;
import Sistema.Interfaces.IEmprestavel;
import Sistema.vestimentas.ItemVestuarioAb;

public class DialogoEmprestimo extends JDialog {
    private static final long serialVersionUID = 1L;
    private GerenciadorVestuario gerenciador;
    private ItemVestuarioAb item;
    private JTextField campoNome;
    private JTextArea campoObservacoes;
    private boolean emprestimoRealizado = false;
    
    public DialogoEmprestimo(Frame parent, GerenciadorVestuario gerenciador, ItemVestuarioAb item) {
        super(parent, "Gerenciar Empréstimo", true);
        this.gerenciador = gerenciador;
        this.item = item;
        configurarDialogo();
        criarInterface();
    }
    
    private void configurarDialogo() {
        setSize(520, 500);
        setLocationRelativeTo(getParent());
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);
    }
    
    private void criarInterface() {
        setLayout(new BorderLayout());
        getContentPane().setBackground(JanelaPrincipal.getCorFundo());
        
        JPanel cabecalho = new JPanel();
        Color corCabecalho;
        if (item.isEmprestado()) {
            corCabecalho = JanelaPrincipal.getLaranja();
        } else {
            corCabecalho = JanelaPrincipal.getAzul();
        }
        cabecalho.setBackground(corCabecalho);
        cabecalho.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        String titulo;
        if (item.isEmprestado()) {
            titulo = "🔄 Devolver Roupa";
        } else {
            titulo = "📤 Emprestar Roupa";
        }
        JLabel labelTitulo = new JLabel(titulo);
        labelTitulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        labelTitulo.setForeground(JanelaPrincipal.getBranco());
        cabecalho.add(labelTitulo);
        
        add(cabecalho, BorderLayout.NORTH);
        
        JPanel conteudo = criarConteudo();
        add(conteudo, BorderLayout.CENTER);
        
        JPanel painelBotoes = criarPainelBotoes();
        add(painelBotoes, BorderLayout.SOUTH);
    }
    
    private JPanel criarConteudo() {
        JPanel painel = new JPanel(new BorderLayout());
        painel.setBackground(JanelaPrincipal.getCorFundo());
        painel.setBorder(new EmptyBorder(20, 30, 20, 30));
        
        JPanel painelInfo = new JPanel(new GridLayout(3, 2, 10, 10));
        painelInfo.setBackground(JanelaPrincipal.getCorFundo());
        painelInfo.setBorder(BorderFactory.createTitledBorder("Informações da Roupa"));
        
        painelInfo.add(criarLabel("Tipo:"));
        painelInfo.add(criarLabelValor(item.getTipo()));
        
        painelInfo.add(criarLabel("Cor:"));
        painelInfo.add(criarLabelValor(item.getCor()));
        
        painelInfo.add(criarLabel("Tamanho:"));
        painelInfo.add(criarLabelValor(item.getTamanho()));
        
        painel.add(painelInfo, BorderLayout.NORTH);
        
        JPanel formulario = new JPanel(new GridBagLayout());
        formulario.setBackground(JanelaPrincipal.getCorFundo());
        formulario.setBorder(new EmptyBorder(20, 0, 0, 0));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 0, 8, 0);
        gbc.anchor = GridBagConstraints.WEST;
        
        if (item.isEmprestado()) {
            gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
            JLabel labelEmprestado = new JLabel("Roupa emprestada para: " + item.getNomeEmprestario());
            labelEmprestado.setFont(new Font("Segoe UI", Font.BOLD, 14));
            labelEmprestado.setForeground(JanelaPrincipal.getLaranja());
            formulario.add(labelEmprestado, gbc);
            
            if (item instanceof IEmprestavel) {
                IEmprestavel emprestavel = (IEmprestavel) item;
                int dias = emprestavel.quantidadeDeDiasDesdeOEmprestimo();
                gbc.gridy = 1;
                JLabel labelDias = new JLabel("Emprestado há " + dias + " dias");
                labelDias.setFont(new Font("Segoe UI", Font.PLAIN, 12));
                formulario.add(labelDias, gbc);
                
                if (item.getObservacoesEmprestimo() != null && !item.getObservacoesEmprestimo().trim().isEmpty()) {
                    gbc.gridy = 2;
                    gbc.insets = new Insets(15, 0, 5, 0);
                    JLabel labelObsTitle = new JLabel("Observações do empréstimo:");
                    labelObsTitle.setFont(new Font("Segoe UI", Font.BOLD, 12));
                    labelObsTitle.setForeground(JanelaPrincipal.getCorSecundaria());
                    formulario.add(labelObsTitle, gbc);
                    
                    gbc.gridy = 3;
                    gbc.insets = new Insets(5, 0, 8, 0);
                    gbc.fill = GridBagConstraints.BOTH;
                    gbc.weightx = 1.0;
                    gbc.weighty = 1.0;
                    
                    JPanel painelObs = new JPanel(new BorderLayout());
                    painelObs.setBackground(JanelaPrincipal.getBranco());
                    painelObs.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(JanelaPrincipal.getCorFundoEscuro()),new EmptyBorder(12, 12, 12, 12)));
                    
                    JLabel labelObs = new JLabel("<html><div style='width: 320px;'>" + 
                            item.getObservacoesEmprestimo().replace("\n", "<br>") + "</div></html>");
                    labelObs.setFont(new Font("Segoe UI", Font.PLAIN, 12));
                    labelObs.setForeground(JanelaPrincipal.getTextoEscuro());
                    labelObs.setVerticalAlignment(SwingConstants.TOP);
                    
                    painelObs.add(labelObs, BorderLayout.NORTH);
                    
                    JScrollPane scrollObs = new JScrollPane(painelObs);
                    scrollObs.setPreferredSize(new Dimension(360, 120));
                    scrollObs.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
                    scrollObs.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
                    scrollObs.setBorder(null);
                    
                    formulario.add(scrollObs, gbc);
                }
            }
            
        } else {
            if (!(item instanceof IEmprestavel)) {
                gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
                JLabel labelNaoEmprestavel = new JLabel("Esta roupa não pode ser emprestada!");
                labelNaoEmprestavel.setFont(new Font("Segoe UI", Font.BOLD, 14));
                labelNaoEmprestavel.setForeground(JanelaPrincipal.getVermelho());
                formulario.add(labelNaoEmprestavel, gbc);
                
                painel.add(formulario, BorderLayout.CENTER);
                return painel;
            }
            gbc.gridwidth = 1;
            gbc.gridx = 0; gbc.gridy = 0;
            formulario.add(criarLabel("Nome da pessoa:"), gbc);
            
            gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
            gbc.weightx = 1.0;
            campoNome = new JTextField(30);
            campoNome.setFont(new Font("Segoe UI", Font.PLAIN, 16));
            campoNome.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(JanelaPrincipal.getCorFundoEscuro()),new EmptyBorder(12, 16, 12, 16)));
            campoNome.setPreferredSize(new Dimension(300, 45));
            formulario.add(campoNome, gbc);
            
            gbc.gridx = 0; gbc.gridy = 1; gbc.fill = GridBagConstraints.NONE;
            gbc.weightx = 0;
            formulario.add(criarLabel("Observações:"), gbc);
            
            gbc.gridx = 1; gbc.fill = GridBagConstraints.BOTH;
            gbc.weightx = 1.0;
            gbc.weighty = 1.0;
            campoObservacoes = new JTextArea(4, 25);
            campoObservacoes.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            campoObservacoes.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(JanelaPrincipal.getCorFundoEscuro()),new EmptyBorder(8, 12, 8, 12)));
            campoObservacoes.setLineWrap(true);
            campoObservacoes.setWrapStyleWord(true);
            JScrollPane scrollObservacoes = new JScrollPane(campoObservacoes);
            scrollObservacoes.setPreferredSize(new Dimension(300, 100));
            formulario.add(scrollObservacoes, gbc);
        }
        
        painel.add(formulario, BorderLayout.CENTER);
        return painel;
    }
    
    private JLabel criarLabel(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        label.setForeground(JanelaPrincipal.getTextoEscuro());
        return label;
    }
    
    private JLabel criarLabelValor(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(new Font("Segoe UI", Font.BOLD, 14));
        label.setForeground(JanelaPrincipal.getCorSecundaria());
        return label;
    }
    
    private JPanel criarPainelBotoes() {
        JPanel painel = new JPanel(new FlowLayout());
        painel.setBackground(JanelaPrincipal.getCorFundo());
        painel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        if (item.isEmprestado()) {
            JButton botaoDevolver = JanelaPrincipal.criarBotaoEstilizado("🔄 Registrar Devolução", JanelaPrincipal.getCorSecundaria());
            botaoDevolver.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    registrarDevolucao();
                }
            });
            painel.add(botaoDevolver);
        } else {
            if (item instanceof IEmprestavel) {
                JButton botaoEmprestar = JanelaPrincipal.criarBotaoEstilizado("📤 Registrar Empréstimo", JanelaPrincipal.getCorSecundaria());
                botaoEmprestar.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        registrarEmprestimo();
                    }
                });
                painel.add(botaoEmprestar);
            }
        }
        
        JButton botaoCancelar = JanelaPrincipal.criarBotaoEstilizado("❌ Cancelar", JanelaPrincipal.getVermelho());
        botaoCancelar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        painel.add(botaoCancelar);
        
        return painel;
    }
    
    private void registrarEmprestimo() {
        if (campoNome.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, informe o nome da pessoa!", "Campo Obrigatório", JOptionPane.WARNING_MESSAGE);
            campoNome.requestFocus();
            return;
        }
        
        try {
            IEmprestavel emprestavel = (IEmprestavel) item;
            String nome = campoNome.getText().trim();
            String observacoes = campoObservacoes.getText().trim();
            emprestavel.registrarEmprestimo(nome, observacoes);
            
            if (gerenciador.salvarAlteracoesItem(item)) {
                emprestimoRealizado = true;
                JOptionPane.showMessageDialog(this, "Empréstimo registrado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                JanelaPrincipal.atualizarPaineisGlobal(this);
                
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Erro ao salvar empréstimo!", "Erro", JOptionPane.ERROR_MESSAGE);
            }
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro inesperado: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }
    
    private void registrarDevolucao() {
        int confirmacao = JOptionPane.showConfirmDialog(this, "Confirma a devolução da roupa?", "Confirmar Devolução", JOptionPane.YES_NO_OPTION);
        
        if (confirmacao == JOptionPane.YES_OPTION) {
            try {
                IEmprestavel emprestavel = (IEmprestavel) item;
                emprestavel.registrarDevolucao();
            
                if (gerenciador.salvarAlteracoesItem(item)) {
                    emprestimoRealizado = true;
                    JOptionPane.showMessageDialog(this, "Devolução registrada com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                    JanelaPrincipal.atualizarPaineisGlobal(this);
                    
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Erro ao salvar devolução!", "Erro", JOptionPane.ERROR_MESSAGE);
                }
                
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erro inesperado: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        }
    }
    
    public boolean isEmprestimoRealizado() {
        return emprestimoRealizado;
    }
}