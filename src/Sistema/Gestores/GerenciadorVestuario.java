package Sistema.Gestores;

import Sistema.Persistencia.ItemDados;
import Sistema.vestimentas.ItemVestuarioAb;
import java.util.*;

public class GerenciadorVestuario {
    private List<ItemVestuarioAb> itens;
    private static int proximoId = 1;
    private ItemDados itemDAO;
    
    public GerenciadorVestuario() {
        this.itemDAO = new ItemDados();
        carregarItens();
    }
    
    private void carregarItens() {
        try {
            this.itens = itemDAO.listarTodosItens();
            proximoId = itemDAO.getProximoId();
        } catch (Exception e) {
            System.err.println("Erro ao carregar itens: " + e.getMessage());
            this.itens = new ArrayList<>();
        }
    }
    
    public boolean inserirItem(ItemVestuarioAb item) {
        if (item != null) {
            int novoId = calcularProximoId();
            item.setId(novoId);
            itens.add(item);
            boolean sucesso = itemDAO.salvarItem(item);
            if (sucesso) {
                proximoId = calcularProximoId();
                itemDAO.setProximoId(proximoId);
            }
            return sucesso;
        }
        return false;
    }
    
    private int calcularProximoId() {
        if (itens.isEmpty()) {
            return 1;
        }
        int maiorId = 0;
        for (ItemVestuarioAb item : itens) {
            if (item.getId() > maiorId) {
                maiorId = item.getId();
            }
        }
        return maiorId + 1;
    }
    
    public boolean modificarItem(int id, String nome, String cor, String tamanho, String lojaOrigem, String conservacao, String foto) {
        ItemVestuarioAb item = buscarItemPorId(id);
        if (item != null) {
            item.setNome(nome);
            item.setCor(cor);
            item.setTamanho(tamanho);
            item.setLojaOrigem(lojaOrigem);
            item.setConservacao(conservacao);
            item.setFoto(foto);
            return itemDAO.salvarItem(item);
        }
        return false;
    }
    
        
    public boolean excluirItem(int id) {
        ItemVestuarioAb item = buscarItemPorId(id);
        if (item != null && !item.isEmprestado()) {
            itens.remove(item);
            return itemDAO.excluirItem(id);
        }
        return false;
    }
    
    public ItemVestuarioAb buscarItemPorId(int id) {
        for (ItemVestuarioAb item : itens) {
            if (item.getId() == id) {
                return item;
            }
        }
        return null;
    }
    
    public List<ItemVestuarioAb> buscarItensPorNome(String nome) {
        List<ItemVestuarioAb> resultado = new ArrayList<>();
        if (nome != null && !nome.trim().isEmpty()) {
            String nomeBusca = nome.toLowerCase().trim();
            for (ItemVestuarioAb item : itens) {
                if (item.getNome() != null && item.getNome().toLowerCase().contains(nomeBusca)) {
                    resultado.add(item);
                }
            }
        }
        return resultado;
    }
    
    public List<ItemVestuarioAb> listarTodosItens() {
        return new ArrayList<>(itens);
    }
    
    public List<ItemVestuarioAb> listarItensEmprestados() {
        List<ItemVestuarioAb> resultado = new ArrayList<>();
        for (ItemVestuarioAb item : itens) {
            if (item.isEmprestado()) {
                resultado.add(item);
            }
        }
        return resultado;
    }
    
    public List<ItemVestuarioAb> listarItensMaisUsados(int limite) {
        List<ItemVestuarioAb> copia = new ArrayList<>(itens);
        
        for (int i = 0; i < copia.size() - 1; i++) {
            for (int j = 0; j < copia.size() - 1 - i; j++) {
                if (copia.get(j).getQuantidadeUsos() < copia.get(j + 1).getQuantidadeUsos()) {
                    ItemVestuarioAb temp = copia.get(j);
                    copia.set(j, copia.get(j + 1));
                    copia.set(j + 1, temp);
                }
            }
        }
        List<ItemVestuarioAb> resultado = new ArrayList<>();
        for (int i = 0; i < limite && i < copia.size(); i++) {
            resultado.add(copia.get(i));
        }
        return resultado;
    }
    
    public List<ItemVestuarioAb> listarItensMenosUsados(int limite) {
        List<ItemVestuarioAb> copia = new ArrayList<>(itens);
        
        for (int i = 0; i < copia.size() - 1; i++) {
            for (int j = 0; j < copia.size() - 1 - i; j++) {
                if (copia.get(j).getQuantidadeUsos() > copia.get(j + 1).getQuantidadeUsos()) {
                    ItemVestuarioAb temp = copia.get(j);
                    copia.set(j, copia.get(j + 1));
                    copia.set(j + 1, temp);
                }
            }
        }
        List<ItemVestuarioAb> resultado = new ArrayList<>();
        for (int i = 0; i < limite && i < copia.size(); i++) {
            resultado.add(copia.get(i));
        }
        return resultado;
    }
    
    public int getTotalItens() {
        return itens.size();
    }
    
    public boolean salvarAlteracoesItem(ItemVestuarioAb item) {
        return itemDAO.salvarItem(item);
    }
}