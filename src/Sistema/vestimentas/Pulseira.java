package Sistema.vestimentas;

import Sistema.Interfaces.IEmprestavel;
import java.util.Date;

public class Pulseira extends ItemVestuarioAb implements IEmprestavel {
    private static final long serialVersionUID = 1L;
    
    public Pulseira(String nome, String cor, String tamanho, String lojaOrigem, String conservacao, String foto, Date dataAquisicao, int id) {
        super(nome, "Pulseira", cor, tamanho, lojaOrigem, conservacao, foto, dataAquisicao, id);
        this.lavavel = false;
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