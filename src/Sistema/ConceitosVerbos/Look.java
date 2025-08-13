package Sistema.ConceitosVerbos;

import Sistema.vestimentas.ItemVestuarioAb;
import java.io.Serializable;
import java.util.*;

public class Look implements Serializable {
    private static final long serialVersionUID = 1L;
    private static int contadorId = 1;
    private int id;
    private String nome;
    private String descricao;
    private Date dataCriacao;
    private ItemVestuarioAb cabeca;           
    private ItemVestuarioAb parteSuperior;    
    private ItemVestuarioAb parteInferior;    
    private ItemVestuarioAb pes;              
    private List<ItemVestuarioAb> roupaIntima;
    private List<ItemVestuarioAb> acessorios;
    
    private List<UtilizacaoLook> historicoUtilizacoes;
    private int quantidadeUsos;
    
    public Look(String nome, String descricao) {
        this.id = contadorId++;
        this.nome = nome;
        this.descricao = descricao;
        this.dataCriacao = new Date();
        this.roupaIntima = new ArrayList<>();
        this.acessorios = new ArrayList<>();
        this.historicoUtilizacoes = new ArrayList<>();
        this.quantidadeUsos = 0;
    }
    
    public void adicionarAcessorio(ItemVestuarioAb acessorio) {
        if (acessorio != null && !this.acessorios.contains(acessorio)) {
            this.acessorios.add(acessorio);
        }
    }
    
    public void removerAcessorio(ItemVestuarioAb acessorio) {
        this.acessorios.remove(acessorio);
    }
    
    public void adicionarRoupaIntima(ItemVestuarioAb roupaIntima) {
        if (roupaIntima != null && !this.roupaIntima.contains(roupaIntima)) {
            this.roupaIntima.add(roupaIntima);
        }
    }
    
    public void removerRoupaIntima(ItemVestuarioAb roupaIntima) {
        this.roupaIntima.remove(roupaIntima);
    }
    
    public void registrarUtilizacao(String ocasiao, String periodo) {
        UtilizacaoLook utilizacao = new UtilizacaoLook(new Date(), ocasiao, periodo);
        this.historicoUtilizacoes.add(utilizacao);
        this.quantidadeUsos++;
        registrarUsoEmItens();
    }
    
    public void registrarUtilizacao(Date data, String ocasiao, String periodo) {
        UtilizacaoLook utilizacao = new UtilizacaoLook(data, ocasiao, periodo);
        this.historicoUtilizacoes.add(utilizacao);
        this.quantidadeUsos++;
        registrarUsoEmItens(data);
    }
    
    private void registrarUsoEmItens() {
        if (cabeca != null) cabeca.registrarUso();
        if (parteSuperior != null) parteSuperior.registrarUso();
        if (parteInferior != null) parteInferior.registrarUso();
        if (pes != null) pes.registrarUso();
        for (ItemVestuarioAb roupaInt : roupaIntima) {
            roupaInt.registrarUso();
        }
        for (ItemVestuarioAb acessorio : acessorios) {
            acessorio.registrarUso();
        }
    }
    
    private void registrarUsoEmItens(Date data) {
        if (cabeca != null) cabeca.registrarUso(data);
        if (parteSuperior != null) parteSuperior.registrarUso(data);
        if (parteInferior != null) parteInferior.registrarUso(data);
        if (pes != null) pes.registrarUso(data);
        for (ItemVestuarioAb roupaInt : roupaIntima) {
            roupaInt.registrarUso(data);
        }
        for (ItemVestuarioAb acessorio : acessorios) {
            acessorio.registrarUso(data);
        }
    }

    public List<ItemVestuarioAb> obterTodosItens() {
        List<ItemVestuarioAb> todosItens = new ArrayList<>();
        if (cabeca != null) todosItens.add(cabeca);
        if (parteSuperior != null) todosItens.add(parteSuperior);
        if (parteInferior != null) todosItens.add(parteInferior);
        if (pes != null) todosItens.add(pes);
        todosItens.addAll(roupaIntima);
        todosItens.addAll(acessorios);
        return todosItens;
    }
    
    public boolean isCompleto() {
        return parteSuperior != null && parteInferior != null;
    }
    
    public boolean temPeloMenosUmaPeca() {
        return cabeca != null || parteSuperior != null || parteInferior != null || pes != null || !roupaIntima.isEmpty() || !acessorios.isEmpty();
    }
    
    public void deletarLook() {
        this.cabeca = null;
        this.parteSuperior = null;
        this.parteInferior = null;
        this.pes = null;
        this.roupaIntima.clear();
        this.acessorios.clear();
        this.historicoUtilizacoes.clear();
    }
    
    public int getId() {
        return id; 
    }
    
    public String getNome() { 
        return nome; 
    }
    public void setNome(String nome) { 
        this.nome = nome; 
    }
    
    public String getDescricao() {
        return descricao; 
    }
    
    public void setDescricao(String descricao) { 
        this.descricao = descricao; 
    }
    
    public Date getDataCriacao() {
        return dataCriacao; 
    }
    
    public ItemVestuarioAb getCabeca() {
        return cabeca; 
    }
    
    public void setCabeca(ItemVestuarioAb cabeca) {
        this.cabeca = cabeca; 
    }
    
    public ItemVestuarioAb getParteSuperior() {
        return parteSuperior; 
    }

    public void setParteSuperior(ItemVestuarioAb parteSuperior) {
        this.parteSuperior = parteSuperior; 
    }
    
    public ItemVestuarioAb getParteInferior() {
        return parteInferior; 
    }

    public void setParteInferior(ItemVestuarioAb parteInferior) {
        this.parteInferior = parteInferior; 
    }
    
    public ItemVestuarioAb getPes() {
        return pes; 
    }
    public void setPes(ItemVestuarioAb pes) {
        this.pes = pes; 
    }
    
    public List<ItemVestuarioAb> getRoupaIntima() {
        return new ArrayList<>(roupaIntima); 
    }
    
    public List<ItemVestuarioAb> getAcessorios() {
        return new ArrayList<>(acessorios); 
    }
    
    public List<UtilizacaoLook> getHistoricoUtilizacoes() {
        return new ArrayList<>(historicoUtilizacoes); 
    }
    
    public int getQuantidadeUsos() {
        return quantidadeUsos; 
    }
}