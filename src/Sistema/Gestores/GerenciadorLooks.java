package Sistema.Gestores;

import Sistema.ConceitosVerbos.Look;
import Sistema.Persistencia.LookDados;
import Sistema.vestimentas.ItemVestuarioAb;
import java.util.*;

public class GerenciadorLooks {
    private List<Look> looks;
    private LookDados lookDAO;
    
    public GerenciadorLooks() {
        this.lookDAO = new LookDados();
        carregarLooks();
    }
    
    private void carregarLooks() {
        try {
            this.looks = lookDAO.listarTodosLooks();
        } catch (Exception e) {
            System.err.println("Erro ao carregar looks: " + e.getMessage());
            this.looks = new ArrayList<>();
        }
    }
    
    public Look criarLook(String nome, String descricao) {
        int proximoId = lookDAO.getProximoId();
        Look novoLook = new Look(nome, descricao);
        
        try {
            java.lang.reflect.Field campoId = Look.class.getDeclaredField("id");
            campoId.setAccessible(true);
            campoId.set(novoLook, proximoId);
        } catch (Exception e) {
            System.err.println("Erro ao definir ID do look: " + e.getMessage());
        }
        lookDAO.setProximoId(proximoId + 1);
        looks.add(novoLook);
        boolean salvou = lookDAO.salvarLook(novoLook);
        
        if (salvou) {
            System.out.println("Look criado e salvo: " + nome + " (ID: " + proximoId + ")");
        } else {
            System.err.println("Erro ao salvar look: " + nome);
            looks.remove(novoLook);
        }
        return novoLook;
    }
    
    public Look buscarLookPorId(int id) {
        for (Look look : looks) {
            if (look.getId() == id) {
                return look;
            }
        }
        return null;
    }
    
    public List<Look> buscarLooksPorNome(String nome) {
        List<Look> resultado = new ArrayList<>();
        for (Look look : looks) {
            if (look.getNome().toLowerCase().contains(nome.toLowerCase())) {
                resultado.add(look);
            }
        }
        return resultado;
    }
    
    public List<Look> listarTodosLooks() {
        return new ArrayList<>(looks);
    }
    
    public boolean excluirLook(int id) {
        Look look = buscarLookPorId(id);
        if (look != null) {
            look.deletarLook(); 
            looks.remove(look);
            return lookDAO.excluirLook(id);
        }
        return false;
    }
    
    public boolean modificarLook(int id, String novoNome, String novaDescricao) {
        Look look = buscarLookPorId(id);
        if (look != null) {
            look.setNome(novoNome);
            look.setDescricao(novaDescricao);
            return lookDAO.atualizarLook(look);
        }
        return false;
    }
    
    public List<Look> listarLooksMaisUsados(int limite) {
        List<Look> copia = new ArrayList<>(looks);
        
        for (int i = 0; i < copia.size() - 1; i++) {
            for (int j = 0; j < copia.size() - 1 - i; j++) {
                if (copia.get(j).getQuantidadeUsos() < copia.get(j + 1).getQuantidadeUsos()) {
                    Look temp = copia.get(j);
                    copia.set(j, copia.get(j + 1));
                    copia.set(j + 1, temp);
                }
            }
        }
        List<Look> resultado = new ArrayList<>();
        for (int i = 0; i < limite && i < copia.size(); i++) {
            resultado.add(copia.get(i));
        }
        return resultado;
    }
    
    public List<Look> listarLooksMenosUsados(int limite) {
        List<Look> copia = new ArrayList<>(looks);
        
        for (int i = 0; i < copia.size() - 1; i++) {
            for (int j = 0; j < copia.size() - 1 - i; j++) {
                if (copia.get(j).getQuantidadeUsos() > copia.get(j + 1).getQuantidadeUsos()) {
                    Look temp = copia.get(j);
                    copia.set(j, copia.get(j + 1));
                    copia.set(j + 1, temp);
                }
            }
        }
        List<Look> resultado = new ArrayList<>();
        for (int i = 0; i < limite && i < copia.size(); i++) {
            resultado.add(copia.get(i));
        }
        return resultado;
    }
    
    public List<Look> buscarLooksComItem(ItemVestuarioAb item) {
        List<Look> resultado = new ArrayList<>();
        for (Look look : looks) {
            List<ItemVestuarioAb> itensDoLook = look.obterTodosItens();
            for (ItemVestuarioAb itemDoLook : itensDoLook) {
                if (itemDoLook != null && itemDoLook.getId() == item.getId()) {
                    resultado.add(look);
                    break;
                }
            }
        }
        return resultado;
    }
    
    public int getTotalLooks() {
        return looks.size();
    }
    
    public boolean salvarAlteracoesLook(Look look) {
        return lookDAO.atualizarLook(look);
    }
}