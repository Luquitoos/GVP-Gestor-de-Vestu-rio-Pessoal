package Sistema.vestimentas;

import Sistema.Interfaces.ILavavel;
import java.util.Date;

public class Calcinha extends ItemVestuarioAb implements ILavavel {
    private static final long serialVersionUID = 1L;
    
    public Calcinha(String nome, String cor, String tamanho, String lojaOrigem, String conservacao, String foto, Date dataAquisicao, int id) {
        super(nome, "Calcinha", cor, tamanho, lojaOrigem, conservacao, foto, dataAquisicao, id);
        this.lavavel = true;
        this.intima = true;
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
}