package Sistema.Gestores;

import Sistema.ConceitosVerbos.Lavagem;
import Sistema.Interfaces.ILavavel;
import Sistema.Persistencia.LavagemDados;
import Sistema.vestimentas.ItemVestuarioAb;
import java.util.*;

public class GerenciadorLavagem {
    private List<Lavagem> lavagens;
    private static int proximoId = 1;
    private LavagemDados lavagemDAO;
    
    public GerenciadorLavagem() {
        this.lavagemDAO = new LavagemDados();
        carregarLavagens();
    }
    
    private void carregarLavagens() {
        try {
            this.lavagens = lavagemDAO.carregarLavagens();
            proximoId = lavagemDAO.carregarProximoId();
        } catch (Exception e) {
            System.err.println("Erro ao carregar lavagens: " + e.getMessage());
            this.lavagens = new ArrayList<>();
        }
    }
    
    private int calcularProximoId() {
        if (lavagens.isEmpty()) {
            return 1;
        }
        int maiorId = 0;
        for (Lavagem lavagem : lavagens) {
            if (lavagem.getId() > maiorId) {
                maiorId = lavagem.getId();
            }
        }
        return maiorId + 1;
    }
    
    public Lavagem criarLavagem() {
        int novoId = calcularProximoId();
        Lavagem novaLavagem = new Lavagem();
        novaLavagem.setId(novoId);
        lavagens.add(novaLavagem);
        lavagemDAO.salvarLavagem(novaLavagem);
        proximoId = calcularProximoId();
        lavagemDAO.salvarProximoId(proximoId);
        return novaLavagem;
    }
    
    public Lavagem criarLavagem(Date dataLavagem) {
        int novoId = calcularProximoId();
        Lavagem novaLavagem = new Lavagem(dataLavagem);
        novaLavagem.setId(novoId);
        lavagens.add(novaLavagem);
        lavagemDAO.salvarLavagem(novaLavagem);
        proximoId = calcularProximoId();
        lavagemDAO.salvarProximoId(proximoId);
        return novaLavagem;
    }
    
    public Lavagem criarLavagem(Date dataLavagem, String observacoes) {
        int novoId = calcularProximoId();
        Lavagem novaLavagem = new Lavagem(dataLavagem, observacoes);
        novaLavagem.setId(novoId);
        lavagens.add(novaLavagem);
        lavagemDAO.salvarLavagem(novaLavagem);
        proximoId = calcularProximoId();
        lavagemDAO.salvarProximoId(proximoId);
        return novaLavagem;
    }
    
    public boolean registrarLavagem(List<ItemVestuarioAb> itens) {
        List<ItemVestuarioAb> itensLavaveis = new ArrayList<>();
        
        for (ItemVestuarioAb item : itens) {
            if (item instanceof ILavavel && item.isLavavel()) {
                itensLavaveis.add(item);
            }
        }
        
        if (!itensLavaveis.isEmpty()) {
            Lavagem lavagem = criarLavagem();
            lavagem.adicionarRoupas(itensLavaveis);
            return true;
        }
        return false;
    }
    
    public boolean registrarLavagem(List<ItemVestuarioAb> itens, Date dataLavagem) {
        List<ItemVestuarioAb> itensLavaveis = new ArrayList<>();
        
        for (ItemVestuarioAb item : itens) {
            if (item instanceof ILavavel && item.isLavavel()) {
                itensLavaveis.add(item);
            }
        }
        
        if (!itensLavaveis.isEmpty()) {
            Lavagem lavagem = criarLavagem(dataLavagem);
            lavagem.adicionarRoupas(itensLavaveis);
            return true;
        }
        return false;
    }
    
    public boolean registrarLavagem(List<ItemVestuarioAb> itens, Date dataLavagem, String observacoes) {
        List<ItemVestuarioAb> itensLavaveis = new ArrayList<>();
        
        for (ItemVestuarioAb item : itens) {
            if (item instanceof ILavavel && item.isLavavel()) {
                itensLavaveis.add(item);
            }
        }
        
        if (!itensLavaveis.isEmpty()) {
            Lavagem lavagem = criarLavagem(dataLavagem, observacoes);
            lavagem.adicionarRoupas(itensLavaveis);
            return true;
        }
        return false;
    }
    
    public Lavagem buscarLavagemPorId(int id) {
        for (Lavagem lavagem : lavagens) {
            if (lavagem.getId() == id) {
                return lavagem;
            }
        }
        return null;
    }
    
    public List<Lavagem> listarTodasLavagens() {
        return new ArrayList<>(lavagens);
    }
    
    public List<Lavagem> buscarLavagensPorData(Date data) {
        List<Lavagem> resultado = new ArrayList<>();
        Calendar cal1 = Calendar.getInstance();
        cal1.setTime(data);
        
        for (Lavagem lavagem : lavagens) {
            Calendar cal2 = Calendar.getInstance();
            cal2.setTime(lavagem.getDataLavagem());
            
            if (cal1.get(Calendar.YEAR) == cal2.get(Calendar.YEAR) &&
                cal1.get(Calendar.DAY_OF_YEAR) == cal2.get(Calendar.DAY_OF_YEAR)) {
                resultado.add(lavagem);
            }
        }
        return resultado;
    }
    
    public List<Lavagem> buscarLavagensComItem(ItemVestuarioAb item) {
        List<Lavagem> resultado = new ArrayList<>();
        for (Lavagem lavagem : lavagens) {
            List<ItemVestuarioAb> roupasLavagem = lavagem.getRoupasLavadas();
            for (ItemVestuarioAb roupaLavagem : roupasLavagem) {
                if (roupaLavagem != null && roupaLavagem.getId() == item.getId()) {
                    resultado.add(lavagem);
                    break;
                }
            }
        }
        return resultado;
    }
    
    public int getTotalLavagens() {
        return lavagens.size();
    }
    
    public int getTotalItensLavados() {
        int total = 0;
        for (Lavagem lavagem : lavagens) {
            total += lavagem.getQuantidadeRoupas();
        }
        return total;
    }
    
    public Lavagem criarLavagem(List<ItemVestuarioAb> roupas, String observacoes) {
        List<ItemVestuarioAb> roupasLavaveis = new ArrayList<>();
        
        for (ItemVestuarioAb roupa : roupas) {
            if (roupa.isLavavel()) {
                roupasLavaveis.add(roupa);
            }
        }
        
        if (!roupasLavaveis.isEmpty()) {
            int novoId = calcularProximoId();
            Lavagem lavagem = new Lavagem(new Date(), observacoes);
            lavagem.setId(novoId);
            lavagem.adicionarRoupas(roupasLavaveis);
            lavagens.add(lavagem);
            lavagemDAO.salvarLavagem(lavagem);
            proximoId = calcularProximoId();
            lavagemDAO.salvarProximoId(proximoId);
            return lavagem;
        }
        return null;
    }
    
    public boolean excluirLavagem(int id) {
        Lavagem lavagem = buscarLavagemPorId(id);
        if (lavagem != null) {
            lavagens.remove(lavagem);
            return lavagemDAO.excluirLavagem(id);
        }
        return false;
    }
    
    public int getTotalRoupasLavadas() {
        int total = 0;
        for (Lavagem lavagem : lavagens) {
            total += lavagem.getQuantidadeRoupas();
        }
        return total;
    }
}