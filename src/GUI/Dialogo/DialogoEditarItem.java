package GUI.Dialogo;

import GUI.MetodosComponentesLayout.JanelaPrincipal;
import Sistema.Gestores.GerenciadorVestuario;
import Sistema.vestimentas.ItemVestuarioAb;
import java.awt.*;
import java.io.File;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.filechooser.FileNameExtensionFilter;

public class DialogoEditarItem extends JDialog {
    private static final long serialVersionUID = 1L;
    private GerenciadorVestuario gerenciador;
    private ItemVestuarioAb item;
    private JTextField campoNome;
    private JTextField campoCor;
    private JComboBox<String> comboTamanho;
    private JTextField campoLoja;
    private JComboBox<String> comboConservacao;
    private JTextField campoFoto;
    private boolean itemEditado = false;
    
    public DialogoEditarItem(Frame parent, GerenciadorVestuario gerenciador, ItemVestuarioAb item) {
        super(parent, "Editar Roupa", true);
        this.gerenciador = gerenciador;
        this.item = item;
        configurarDialogo();
        criarInterface();
        preencherCampos();
    }
    
    private void configurarDialogo() {
        setSize(500, 550);
        setLocationRelativeTo(getParent());
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);
    }
    
    private void criarInterface() {
        setLayout(new BorderLayout());
        getContentPane().setBackground(JanelaPrincipal.getCorFundo());
        
        JPanel cabecalho = new JPanel();
        cabecalho.setBackground(JanelaPrincipal.getCorPrimaria());
        cabecalho.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        JLabel titulo = new JLabel("✏️ Editar Roupa: " + item.getTipo());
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
        painel.add(criarLabel("Tipo:"), gbc);
        
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
        JLabel labelTipo = new JLabel(item.getTipo());
        labelTipo.setFont(new Font("Segoe UI", Font.BOLD, 14));
        labelTipo.setForeground(JanelaPrincipal.getCorSecundaria());
        painel.add(labelTipo, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1; gbc.fill = GridBagConstraints.NONE;
        painel.add(criarLabel("Nome:"), gbc);
        
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
        campoNome = criarCampoTexto();
        painel.add(campoNome, gbc);
        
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
        painel.add(criarLabel("Imagem:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
        
        JPanel painelFoto = new JPanel(new BorderLayout(5, 0));
        painelFoto.setBackground(JanelaPrincipal.getCorFundo());
        campoFoto = criarCampoTexto();
        campoFoto.setToolTipText("Caminho para a foto da roupa");
        campoFoto.setEditable(false);
        painelFoto.add(campoFoto, BorderLayout.CENTER);
        
        JButton botaoSelecionarFoto = JanelaPrincipal.criarBotaoEstilizado("Selecionar Imagem", JanelaPrincipal.getCorPrimaria());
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
        campo.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(JanelaPrincipal.getCorFundoEscuro()),new EmptyBorder(8, 12, 8, 12)));
        return campo;
    }
    
    private void preencherCampos() {
        if (item.getNome() != null) {
            campoNome.setText(item.getNome());
        } else {
            campoNome.setText("");
        }
        campoCor.setText(item.getCor());
        comboTamanho.setSelectedItem(item.getTamanho());
        campoLoja.setText(item.getLojaOrigem());
        comboConservacao.setSelectedItem(item.getConservacao());
        if (item.getFoto() != null) {
            campoFoto.setText(item.getFoto());
        } else {
            campoFoto.setText("");
        }
    }
    
    private JPanel criarPainelBotoes() {
        JPanel painel = new JPanel(new FlowLayout());
        painel.setBackground(JanelaPrincipal.getCorFundo());
        painel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        JButton botaoSalvar = JanelaPrincipal.criarBotaoEstilizado("💾 Salvar Alterações", JanelaPrincipal.getCorSecundaria());
        botaoSalvar.addActionListener(event -> salvarAlteracoes());
        painel.add(botaoSalvar);
        
        JButton botaoCancelar = JanelaPrincipal.criarBotaoEstilizado("❌ Cancelar", JanelaPrincipal.getVermelho());
        botaoCancelar.addActionListener(event -> dispose());
        painel.add(botaoCancelar);
        
        return painel;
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
    
    private void salvarAlteracoes() {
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
            String cor = campoCor.getText().trim();
            String tamanho = comboTamanho.getSelectedItem().toString();
            String loja = campoLoja.getText().trim();
            String conservacao = (String) comboConservacao.getSelectedItem();
            String foto = campoFoto.getText().trim();
            
            if (gerenciador.modificarItem(item.getId(), nome, cor, tamanho, loja, conservacao, foto)) {
                itemEditado = true;
                JOptionPane.showMessageDialog(this, "Roupa editada com sucesso", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Erro ao editar roupa", "Erro", JOptionPane.ERROR_MESSAGE);
            }
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro inesperado: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }
    
    public boolean isItemEditado() {
        return itemEditado;
    }
}