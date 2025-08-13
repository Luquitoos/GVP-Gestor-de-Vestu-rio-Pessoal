package Sistema.vestimentas;

import java.io.Serializable;
import java.util.*;

public abstract class ItemVestuarioAb implements Serializable {
    private static final long serialVersionUID = 1L;
    protected String nome;
    protected String tipo;
    protected String cor;
    protected String tamanho;
    protected String lojaOrigem;
    protected String conservacao;
    protected boolean emprestado = false;
    protected boolean intima = false;
    protected boolean lavado = false;
    protected boolean lavavel = false;
    protected String foto;
    protected Date dataAquisicao;
    protected int id;
    protected String nomeEmprestario;
    protected Date dataEmprestimo;
    protected String observacoesEmprestimo;
    protected int quantidadeUsos = 0;
    protected int quantidadeLavagens = 0;
    protected List<Date> historicoUsos;
    protected List<Date> historicoLavagens;
    
    public ItemVestuarioAb(String nome, String tipo, String cor, String tamanho, String lojaOrigem, String conservacao, String foto, Date dataAquisicao, int id) {
        this.nome = nome;
        this.tipo = tipo;
        this.cor = cor;
        this.tamanho = tamanho;
        this.lojaOrigem = lojaOrigem;
        this.conservacao = conservacao;
        this.foto = foto;
        this.dataAquisicao = dataAquisicao;
        this.id = id;
        this.historicoUsos = new ArrayList<>();
        this.historicoLavagens = new ArrayList<>();
    }

    public void registrarUso() {
        quantidadeUsos++;
        historicoUsos.add(new Date());
    }
    
    public void registrarUso(Date dataUso) {
        quantidadeUsos++;
        historicoUsos.add(dataUso);
    }
    
    public String getNome() { 
        return nome; 
    }
    
    public void setNome(String nome) { 
        this.nome = nome; 
    }
        
    public String getTipo() { 
        return tipo; 
    }

        
    public String getCor() { 
        return cor; 
    }
    
    public void setCor(String cor) { 
        this.cor = cor; 
    }
    
    public String getTamanho() { 
        return tamanho; 
    }
    
    public void setTamanho(String tamanho) { 
        this.tamanho = tamanho; 
    }
    
    public String getLojaOrigem() { 
        return lojaOrigem; 
    }
    
    public void setLojaOrigem(String lojaOrigem) { 
        this.lojaOrigem = lojaOrigem; 
    }
    
    public String getConservacao() { 
        return conservacao; 
    }

    public void setConservacao(String conservacao) { 
        this.conservacao = conservacao; 
    }
    
    public boolean isEmprestado() { 
        return emprestado; 
    }

    public void setEmprestado(boolean emprestado) { 
        this.emprestado = emprestado; 
    }
    
    public boolean isIntima() { 
        return intima; 
    }

        
    public boolean isLavado() { 
        return lavado; 
    }

    public void setLavado(boolean lavado) { 
        this.lavado = lavado; 
    }
    
    public boolean isLavavel() {
         return lavavel; 
    }

        
    public String getFoto() {
         return foto; 
    }
    
    public void setFoto(String foto) {
         this.foto = foto; 
    }
    
    public Date getDataAquisicao() {
         return dataAquisicao; 
    }

        
    public int getId() {
         return id; 
    }

    public void setId(int id) {
         this.id = id; 
    }
    
    public String getNomeEmprestario() {
         return nomeEmprestario; 
    }

    public void setNomeEmprestario(String nomeEmprestario) {
         this.nomeEmprestario = nomeEmprestario; 
    }
    
    public Date getDataEmprestimo() {
         return dataEmprestimo; 
    }

    public void setDataEmprestimo(Date dataEmprestimo) {
         this.dataEmprestimo = dataEmprestimo; 
    }
    
    public String getObservacoesEmprestimo() {
         return observacoesEmprestimo; 
    }

    public void setObservacoesEmprestimo(String observacoesEmprestimo) {
         this.observacoesEmprestimo = observacoesEmprestimo; 
    }
    
    public int getQuantidadeUsos() {
         return quantidadeUsos; 
    }

    public int getQuantidadeLavagens() {
         return quantidadeLavagens; 
    }
}

