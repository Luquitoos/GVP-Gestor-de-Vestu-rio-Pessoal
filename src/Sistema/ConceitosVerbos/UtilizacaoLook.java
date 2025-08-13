package Sistema.ConceitosVerbos;

import java.io.Serializable;
import java.util.Date;

public class UtilizacaoLook implements Serializable {
    private static final long serialVersionUID = 1L;
    private Date dataUtilizacao;
    private String ocasiao;        
    private String periodo;        
    private String observacoes;    
    
    public UtilizacaoLook(Date dataUtilizacao, String ocasiao, String periodo) {
        this.dataUtilizacao = dataUtilizacao;
        this.ocasiao = ocasiao;
        this.periodo = periodo;
    }
    
    public UtilizacaoLook(Date dataUtilizacao, String ocasiao, String periodo, String observacoes) {
        this.dataUtilizacao = dataUtilizacao;
        this.ocasiao = ocasiao;
        this.periodo = periodo;
        this.observacoes = observacoes;
    }
    
    public Date getDataUtilizacao() { 
        return dataUtilizacao; 
    }
    
    public void setDataUtilizacao(Date dataUtilizacao) { 
        this.dataUtilizacao = dataUtilizacao; 
    }
    
    public String getOcasiao() { 
        return ocasiao; 
    }
    
    public void setOcasiao(String ocasiao) { 
        this.ocasiao = ocasiao; 
    }
    
    public String getPeriodo() { 
        return periodo; 
    }
    
    public void setPeriodo(String periodo) { 
        this.periodo = periodo; 
    }
    
    public String getObservacoes() { 
        return observacoes; 
    }
    
    public void setObservacoes(String observacoes) { 
        this.observacoes = observacoes; 
    }
}