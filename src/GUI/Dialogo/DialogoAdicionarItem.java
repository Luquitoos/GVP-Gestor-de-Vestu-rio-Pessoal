package GUI.Dialogo;

import GUI.MetodosComponentesLayout.JanelaPrincipal;
import Sistema.Gestores.GerenciadorVestuario;
import Sistema.vestimentas.*;
import java.awt.*;
import java.io.File;
import java.util.Date;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.filechooser.FileNameExtensionFilter;

public class DialogoAdicionarItem extends JDialog {
    private static final long serialVersionUID = 1L;
    private GerenciadorVestuario gerenciador;
    private JTextField campoNome;
    private JComboBox<String> comboTipo;
    private JTextField campoCor;
    private JComboBox<String> comboTamanho;
    private JTextField campoLoja;
    private JComboBox<String> comboConservacao;
    private JTextField campoFoto;
    private boolean itemAdicionado = false;
    
    public DialogoAdicionarItem(Frame parent, GerenciadorVestuario gerenciador) {
        super(parent, "Adicionar Nova Roupa", true);
        this.gerenciador = gerenciador;
        configurarDialogo();
        criarInterface();
    }
    
    private void configurarDialogo() {
        setSize(500, 600);
        setLocationRelativeTo(getParent());
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);
    }
    
    private void criarInterface() {
        setLayout(new BorderLayout());
        getContentPane().setBackground(JanelaPrincipal.getCorFundo());
        
        JPanel cabecalho = new JPanel();
        cabecalho.setBackground(JanelaPrincipal.getCorSecundaria());
        cabecalho.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        JLabel titulo = new JLabel("➕ Adicionar Nova Roupa");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titulo.setForeground(JanelaPrincipal.getBranco());
        cabecalho.add(titulo);
        add(cabecalho, BorderLayout.NORTH);
        
        JPanel formulario = criarFormulario();
        add(formulario, BorderLayout.CENTER);
        
        JPanel painelBotoes = criarPainelBotoes();
        add(painelBotoes, BorderLayout.SOUTH);
    }
    
    private JPanel criarFormulario() {
        JPanel painel = new JPanel(new GridBagLayout());
        painel.setBackground(JanelaPrincipal.getCorFundo());
        painel.setBorder(new EmptyBorder(30, 40, 30, 40));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 0, 10, 0);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.gridx = 0; gbc.gridy = 0;
        
        painel.add(criarLabel("Nome:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
        campoNome = criarCampoTexto();
        
        painel.add(campoNome, gbc);
        gbc.gridx = 0; gbc.gridy = 1; gbc.fill = GridBagConstraints.NONE;
        
        painel.add(criarLabel("Tipo:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
        String[] tipos = {"Camisa", "Calça", "Saia", "Casaco", "Vestido", "Sapato", "Chapéu", "Relógio", "Pulseira", "Colar", "Meia", "Calcinha", "Cueca"};
        comboTipo = new JComboBox<>(tipos);
        comboTipo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        
        painel.add(comboTipo, gbc);
        gbc.gridx = 0; gbc.gridy = 2; gbc.fill = GridBagConstraints.NONE;
        
        painel.add(criarLabel("Cor:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
        campoCor = criarCampoTexto();
        
        painel.add(campoCor, gbc);
        gbc.gridx = 0; gbc.gridy = 3; gbc.fill = GridBagConstraints.NONE;
        
        painel.add(criarLabel("Tamanho:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
        String[] tamanhos = {"PP", "P", "M", "G", "GG", "XG", "XXG", "Único"};
        comboTamanho = new JComboBox<>(tamanhos);
        comboTamanho.setEditable(false);
        comboTamanho.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        
        painel.add(comboTamanho, gbc);
        gbc.gridx = 0; gbc.gridy = 4; gbc.fill = GridBagConstraints.NONE;
        
        painel.add(criarLabel("Loja de Origem:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
        campoLoja = criarCampoTexto();
        
        painel.add(campoLoja, gbc);
        gbc.gridx = 0; gbc.gridy = 5; gbc.fill = GridBagConstraints.NONE;
        painel.add(criarLabel("Conservação:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
        String[] conservacoes = {"Excelente", "Boa", "Regular", "Ruim"};
        comboConservacao = new JComboBox<>(conservacoes);
        comboConservacao.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        
        painel.add(comboConservacao, gbc);
        
        gbc.gridx = 0; gbc.gridy = 6; gbc.fill = GridBagConstraints.NONE;
        painel.add(criarLabel("Foto (opcional):"), gbc);
        
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
        
        JPanel painelFoto = new JPanel(new BorderLayout(5, 0));
        painelFoto.setBackground(JanelaPrincipal.getCorFundo());
        campoFoto = criarCampoTexto();
        campoFoto.setToolTipText("Caminho para a foto da roupa");
        campoFoto.setEditable(false);
        painelFoto.add(campoFoto, BorderLayout.CENTER);
        
        JButton botaoSelecionarFoto = JanelaPrincipal.criarBotaoEstilizado("Selecionar Foto", JanelaPrincipal.getCorPrimaria());
        botaoSelecionarFoto.addActionListener(event -> selecionarFoto());
        painelFoto.add(botaoSelecionarFoto, BorderLayout.EAST);
        painel.add(painelFoto, gbc);
        return painel;
    }
    
    private JLabel criarLabel(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        label.setForeground(JanelaPrincipal.getTextoEscuro());
        return label;
    }
    
    private JTextField criarCampoTexto() {
        JTextField campo = new JTextField(20);
        campo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        campo.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(JanelaPrincipal.getCorFundoEscuro()), new EmptyBorder(8, 12, 8, 12)));
        return campo;
    }
    
    private JPanel criarPainelBotoes() {
        JPanel painel = new JPanel(new FlowLayout());
        painel.setBackground(JanelaPrincipal.getCorFundo());
        painel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        JButton botaoSalvar = JanelaPrincipal.criarBotaoEstilizado("💾 Salvar", JanelaPrincipal.getCorSecundaria());
        botaoSalvar.addActionListener(event -> salvarItem());
        painel.add(botaoSalvar);
        
        JButton botaoCancelar = JanelaPrincipal.criarBotaoEstilizado("❌ Cancelar", JanelaPrincipal.getVermelho());
        botaoCancelar.addActionListener(event -> dispose());
        painel.add(botaoCancelar);
        
        return painel;
    }
    
    private void salvarItem() {
        if (campoNome.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, informe o nome da roupa", "Campo Obrigatório", JOptionPane.WARNING_MESSAGE);
            campoNome.requestFocus();
            return;
        }
        
        if (campoCor.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, informe a cor da roupa", "Campo Obrigatório", JOptionPane.WARNING_MESSAGE);
            campoCor.requestFocus();
            return;
        }
        
        if (campoLoja.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, informe a loja de origem", "Campo Obrigatório", JOptionPane.WARNING_MESSAGE);
            campoLoja.requestFocus();
            return;
        }
        
        try {
            String nome = campoNome.getText().trim();
            String tipo = (String) comboTipo.getSelectedItem();
            String cor = campoCor.getText().trim();
            String tamanho = comboTamanho.getSelectedItem().toString();
            String loja = campoLoja.getText().trim();
            String conservacao = (String) comboConservacao.getSelectedItem();
            String foto = campoFoto.getText().trim();
            Date dataAquisicao = new Date();
            ItemVestuarioAb item = criarItemPorTipo(nome, tipo, cor, tamanho, loja, conservacao, foto, dataAquisicao);
            
            if (item != null) {
                if (gerenciador.inserirItem(item)) {
                    itemAdicionado = true;
                    JOptionPane.showMessageDialog(this, "Roupa adicionada com sucesso", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Erro ao adicionar roupa", "Erro", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Erro ao criar roupa do tipo: " + tipo, "Erro", JOptionPane.ERROR_MESSAGE);
            }
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro inesperado: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }
    
    private void selecionarFoto() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Selecionar Foto do Item");
        
        FileNameExtensionFilter filtroImagem = new FileNameExtensionFilter("Arquivos de Imagem (*.jpg, *.jpeg, *.png, *.gif, *.bmp)", "jpg", "jpeg", "png", "gif", "bmp");
        fileChooser.setFileFilter(filtroImagem);
        fileChooser.setCurrentDirectory(new File(System.getProperty("user.home") + "/Desktop"));
        
        int resultado = fileChooser.showOpenDialog(this);
        if (resultado == JFileChooser.APPROVE_OPTION) {
            File arquivoSelecionado = fileChooser.getSelectedFile();
            campoFoto.setText(arquivoSelecionado.getAbsolutePath());
        }
    }
    
    private ItemVestuarioAb criarItemPorTipo(String nome, String tipo, String cor, String tamanho, String loja, String conservacao, String foto, Date dataAquisicao) {
        if ("Camisa".equals(tipo)) {
            return new Camisa(nome, cor, tamanho, loja, conservacao, foto, dataAquisicao, 0);
        } else if ("Calça".equals(tipo)) {
            return new Calca(nome, cor, tamanho, loja, conservacao, foto, dataAquisicao, 0);
        } else if ("Saia".equals(tipo)) {
            return new Saia(nome, cor, tamanho, loja, conservacao, foto, dataAquisicao, 0);
        } else if ("Casaco".equals(tipo)) {
            return new Casaco(nome, cor, tamanho, loja, conservacao, foto, dataAquisicao, 0);
        } else if ("Vestido".equals(tipo)) {
            return new Vestido(nome, cor, tamanho, loja, conservacao, foto, dataAquisicao, 0);
        } else if ("Sapato".equals(tipo)) {
            return new Sapato(nome, cor, tamanho, loja, conservacao, foto, dataAquisicao, 0);
        } else if ("Chapéu".equals(tipo)) {
            return new Chapeu(nome, cor, tamanho, loja, conservacao, foto, dataAquisicao, 0);
        } else if ("Relógio".equals(tipo)) {
            return new Relogio(nome, cor, tamanho, loja, conservacao, foto, dataAquisicao, 0);
        } else if ("Pulseira".equals(tipo)) {
            return new Pulseira(nome, cor, tamanho, loja, conservacao, foto, dataAquisicao, 0);
        } else if ("Colar".equals(tipo)) {
            return new Colar(nome, cor, tamanho, loja, conservacao, foto, dataAquisicao, 0);
        } else if ("Meia".equals(tipo)) {
            return new Meia(nome, cor, tamanho, loja, conservacao, foto, dataAquisicao, 0);
        } else if ("Calcinha".equals(tipo)) {
            return new Calcinha(nome, cor, tamanho, loja, conservacao, foto, dataAquisicao, 0);
        } else if ("Cueca".equals(tipo)) {
            return new Cueca(nome, cor, tamanho, loja, conservacao, foto, dataAquisicao, 0);
        } else {
            return null;
        }
    }
    
    public boolean isItemAdicionado() {
        return itemAdicionado;
    }
}