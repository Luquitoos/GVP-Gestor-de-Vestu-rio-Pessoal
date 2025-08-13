package Sistema.Persistencia;

import Sistema.vestimentas.*;
import java.util.*;

public class ItemDados {
    private Persistencia persistencia;
    private List<ItemVestuarioAb> itens;
    private int proximoId;
    
    public ItemDados() {
        this.persistencia = new Persistencia();
        carregarDados();
    }
    
    private void carregarDados() {
        this.itens = persistencia.carregarItens();
        Map<String, Object> configuracoes = persistencia.carregarConfiguracoes();
        this.proximoId = (Integer) configuracoes.getOrDefault("proximoId", 1);
        
        for (ItemVestuarioAb item : itens) {
            if (item.getId() >= proximoId) {
                proximoId = item.getId() + 1;
            }
        }
    }
    
    public boolean salvarItem(ItemVestuarioAb item) {
        try {
            if (item.getId() == 0) {
                item.setId(proximoId++);
            }
            
            boolean itemExiste = false;
            for (int i = 0; i < itens.size(); i++) {
                if (itens.get(i).getId() == item.getId()) {
                    itens.set(i, item);
                    itemExiste = true;
                    break;
                }
            }
            
            if (!itemExiste) {
                itens.add(item);
            }
            
            boolean sucessoItens = persistencia.salvarItens(itens);
            boolean sucessoConfig = salvarConfiguracoes();
            
            if (sucessoItens && sucessoConfig) {
                System.out.println("Roupa salva: " + item.getTipo() + " - " + item.getCor() + " (ID: " + item.getId() + ")");
                return true;
            }
            
            return false;
        } catch (Exception e) {
            System.err.println("Erro ao salvar Roupa: " + e.getMessage());
            return false;
        }
    }
    
    public List<ItemVestuarioAb> listarTodosItens() {
        return new ArrayList<>(itens);
    }
    
    public ItemVestuarioAb buscarItemPorId(int id) {
        for (ItemVestuarioAb item : itens) {
            if (item.getId() == id) {
                return item;
            }
        }
        return null;
    }
    
    public boolean excluirItem(int id) {
        try {
            ItemVestuarioAb item = buscarItemPorId(id);
            if (item != null && !item.isEmprestado()) {
                itens.remove(item);
                boolean sucesso = persistencia.salvarItens(itens);
                if (sucesso) {
                    System.out.println("Roupa excluída: ID " + id);
                }
                return sucesso;
            }
            return false;
        } catch (Exception e) {
            System.err.println("Erro ao excluir Roupa: " + e.getMessage());
            return false;
        }
    }
    
    private boolean salvarConfiguracoes() {
        try {
            Map<String, Object> configuracoes = new HashMap<>();
            configuracoes.put("proximoId", proximoId);
            configuracoes.put("ultimaAtualizacao", new Date());
            configuracoes.put("versao", "1.0");
            
            return persistencia.salvarConfiguracoes(configuracoes);
        } catch (Exception e) {
            System.err.println("Erro ao salvar configurações: " + e.getMessage());
            return false;
        }
    }
    
    public int getProximoId() {
        return proximoId;
    }
    
    public void setProximoId(int proximoId) {
        this.proximoId = proximoId;
        salvarConfiguracoes();
    }
    
    public boolean criarBackup() {
        return persistencia.criarBackup();
    }
    
    public boolean verificarIntegridade() {
        return persistencia.verificarIntegridade();
    }
    
    public boolean limparTodosDados() {
        try {
            itens.clear();
            proximoId = 1;
            boolean sucessoLimpar = persistencia.limparDados();
            if (sucessoLimpar) {
                System.out.println("Todos os dados foram limpos");
            }
            return sucessoLimpar;
        } catch (Exception e) {
            System.err.println("Erro ao limpar dados: " + e.getMessage());
            return false;
        }
    }
    
    public int getTotalItens() {
        return itens.size();
    }
    
    public Map<String, Integer> getEstatisticasPorTipo() {
        Map<String, Integer> estatisticas = new HashMap<>();
        for (ItemVestuarioAb item : itens) {
            String tipo = item.getTipo();
            estatisticas.put(tipo, estatisticas.getOrDefault(tipo, 0) + 1);
        }
        return estatisticas;
    }
    
    public List<ItemVestuarioAb> buscarPorTipo(String tipo) {
        List<ItemVestuarioAb> resultado = new ArrayList<>();
        for (ItemVestuarioAb item : itens) {
            if (item.getTipo().equalsIgnoreCase(tipo)) {
                resultado.add(item);
            }
        }
        return resultado;
    }
    
    public List<ItemVestuarioAb> buscarPorCor(String cor) {
        List<ItemVestuarioAb> resultado = new ArrayList<>();
        for (ItemVestuarioAb item : itens) {
            if (item.getCor().toLowerCase().contains(cor.toLowerCase())) {
                resultado.add(item);
            }
        }
        return resultado;
    }
}