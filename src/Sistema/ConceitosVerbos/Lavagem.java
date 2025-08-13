package Sistema.ConceitosVerbos;

import Sistema.Interfaces.ILavavel;
import Sistema.vestimentas.ItemVestuarioAb;
import java.io.Serializable;
import java.util.*;

public class Lavagem implements Serializable {
    private static final long serialVersionUID = 1L;
    private int id;
    private Date dataLavagem;
    private List<ItemVestuarioAb> roupasLavadas;
    private String observacoes;
    
    public Lavagem() {
        this.dataLavagem = new Date();
        this.roupasLavadas = new ArrayList<>();
        this.observacoes = "";
    }
    
    public Lavagem(Date dataLavagem) {
        this.dataLavagem = dataLavagem;
        this.roupasLavadas = new ArrayList<>();
        this.observacoes = "";
    }
    
    public Lavagem(Date dataLavagem, String observacoes) {
        this.dataLavagem = dataLavagem;
        this.observacoes = observacoes;
        this.roupasLavadas = new ArrayList<>();
    }
    
    public Lavagem(int id, Date dataLavagem, String observacoes) {
        this.id = id;
        this.dataLavagem = dataLavagem;
        this.observacoes = observacoes;
        this.roupasLavadas = new ArrayList<>();
    }
    
    public boolean adicionarRoupa(ItemVestuarioAb roupa) {
        if (roupa != null && roupa instanceof ILavavel && roupa.isLavavel()) {
            if (!roupasLavadas.contains(roupa)) {
                roupasLavadas.add(roupa);
                ((ILavavel) roupa).registrarLavagem(dataLavagem);
                return true;
            }
        }
        return false;
    }
    
    public boolean removerRoupa(ItemVestuarioAb roupa) {
        return roupasLavadas.remove(roupa);
    }
    
    public void adicionarRoupas(List<ItemVestuarioAb> roupas) {
        for (ItemVestuarioAb roupa : roupas) {
            adicionarRoupa(roupa);
        }
    }
    
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public Date getDataLavagem() {
        return dataLavagem;
    }
    
    public void setDataLavagem(Date dataLavagem) {
        this.dataLavagem = dataLavagem;
    }
    
    public List<ItemVestuarioAb> getRoupasLavadas() {
        return new ArrayList<>(roupasLavadas);
    }
    
    public String getObservacoes() {
        return observacoes;
    }
    
    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }
    
    public int getQuantidadeRoupas() {
        return roupasLavadas.size();
    }
    
}