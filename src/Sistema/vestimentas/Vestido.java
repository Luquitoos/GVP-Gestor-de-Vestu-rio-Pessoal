package Sistema.vestimentas;

import Sistema.Interfaces.IEmprestavel;
import Sistema.Interfaces.ILavavel;
import java.util.Date;

public class Vestido extends ItemVestuarioAb implements IEmprestavel, ILavavel {
    private static final long serialVersionUID = 1L;
    
    public Vestido(String nome, String cor, String tamanho, String lojaOrigem, String conservacao, String foto, Date dataAquisicao, int id) {
        super(nome, "Vestido", cor, tamanho, lojaOrigem, conservacao, foto, dataAquisicao, id);
        this.lavavel = true;
        this.intima = false;
    }
    
    public void registrarEmprestimo(String nomeEmprestario, String observacoes) {
        if (!this.intima) {
            this.emprestado = true;
            this.nomeEmprestario = nomeEmprestario;
            this.dataEmprestimo = new Date();
            this.observacoesEmprestimo = observacoes;
        }
    }
    
    public int quantidadeDeDiasDesdeOEmprestimo() {
        if (!emprestado || dataEmprestimo == null) {
            return 0;
        }
        long diferenca = new Date().getTime() - dataEmprestimo.getTime();
        return (int) (diferenca / (1000 * 60 * 60 * 24));
    }
    
    public void registrarDevolucao() {
        this.emprestado = false;
        this.nomeEmprestario = null;
        this.dataEmprestimo = null;
        this.observacoesEmprestimo = null;
    }
    
    public void registrarLavagem() {
        if (lavavel) {
            quantidadeLavagens++;
            historicoLavagens.add(new Date());
            lavado = true;
        }
    }
    
    public void registrarLavagem(Date dataLavagem) {
        if (lavavel) {
            quantidadeLavagens++;
            historicoLavagens.add(dataLavagem);
            lavado = true;
        }
    }
    
    public int getQuantidadeLavagens() {
        return quantidadeLavagens;
    }
    
    public boolean isLavavel() {
        return lavavel;
    }
    
    public boolean isLavado() {
        return lavado;
    }
    
    public void setLavado(boolean lavado) {
        this.lavado = lavado;
    }
    
    public boolean isEmprestado() {
        return emprestado;
    }
    
    public String getNomeEmprestario() {
        return nomeEmprestario;
    }
    
    public Date getDataEmprestimo() {
        return dataEmprestimo;
    }
    
    public String getObservacoesEmprestimo() {
        return observacoesEmprestimo;
    }
}