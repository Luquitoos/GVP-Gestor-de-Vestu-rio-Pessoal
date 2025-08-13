package Sistema.Persistencia;

import Sistema.ConceitosVerbos.Look;
import java.util.*;

public class LookDados {
    private Persistencia persistencia;
    private List<Look> looks;
    private int proximoId;
    
    public LookDados() {
        this.persistencia = new Persistencia();
        carregarDados();
    }
    
    private void carregarDados() {
        this.looks = carregarLooks();
        Map<String, Object> configuracoes = persistencia.carregarConfiguracoes();
        this.proximoId = (Integer) configuracoes.getOrDefault("proximoIdLook", 1);
        
        for (Look look : looks) {
            if (look.getId() >= proximoId) {
                proximoId = look.getId() + 1;
            }
        }
    }
    
    @SuppressWarnings("unchecked")
    private List<Look> carregarLooks() {
        try {
            java.io.File arquivo = new java.io.File("dados/looks.dat");
            if (!arquivo.exists()) {
                System.out.println("Arquivo de looks não encontrado. Iniciando com lista vazia");
                return new ArrayList<>();
            }
            
            try (java.io.ObjectInputStream ois = new java.io.ObjectInputStream(new java.io.FileInputStream("dados/looks.dat"))) {
                List<Look> looks = (List<Look>) ois.readObject();
                return looks;
            }
        } catch (Exception e) {
            System.err.println("Erro ao carregar looks: " + e.getMessage());
            return new ArrayList<>();
        }
    }
    
    private boolean salvarLooks() {
        try {
            java.io.File diretorio = new java.io.File("dados");
            if (!diretorio.exists()) {
                diretorio.mkdirs();
                System.out.println("Diretório 'dados' criado");
            }
            
            try (java.io.ObjectOutputStream oos = new java.io.ObjectOutputStream(new java.io.FileOutputStream("dados/looks.dat"))) {
                oos.writeObject(looks);
                return true;
            }
        } catch (Exception e) {
            System.err.println("Erro ao salvar looks: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean salvarLook(Look look) {
        try {
            boolean lookExiste = false;
            for (int i = 0; i < looks.size(); i++) {
                if (looks.get(i).getId() == look.getId()) {
                    looks.set(i, look);
                    lookExiste = true;
                    System.out.println("Look atualizado: " + look.getNome() + " (ID: " + look.getId() + ")");
                    break;
                }
            }
            if (!lookExiste) {
                looks.add(look);
                System.out.println("Novo look adicionado: " + look.getNome() + " (ID: " + look.getId() + ")");
            }
            
            boolean sucessoLooks = salvarLooks();
            boolean sucessoConfig = salvarConfiguracoes();
            
            if (sucessoLooks && sucessoConfig) {
                System.out.println("Look salvo corretamente: " + look.getNome() + " (ID: " + look.getId() + ")");
                return true;
            } else {
                System.err.println("Falha ao salvar look: " + look.getNome());
                if (!lookExiste) {
                    looks.remove(look);
                }
                return false;
            }
        } catch (Exception e) {
            System.err.println("Erro ao salvar look: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    public List<Look> listarTodosLooks() {
        return new ArrayList<>(looks);
    }
    
    public Look buscarLookPorId(int id) {
        for (Look look : looks) {
            if (look.getId() == id) {
                return look;
            }
        }
        return null;
    }
    
    public boolean excluirLook(int id) {
        try {
            Look look = buscarLookPorId(id);
            if (look != null) {
                looks.remove(look);
                boolean sucesso = salvarLooks();
                if (sucesso) {
                    System.out.println("Look excluído: ID " + id);
                }
                return sucesso;
            }
            return false;
        } catch (Exception e) {
            System.err.println("Erro ao excluir look: " + e.getMessage());
            return false;
        }
    }
    
    public boolean atualizarLook(Look look) {
        return salvarLook(look);
    }
    
    private boolean salvarConfiguracoes() {
        try {
            Map<String, Object> configuracoes = persistencia.carregarConfiguracoes();
            configuracoes.put("proximoIdLook", proximoId);
            configuracoes.put("ultimaAtualizacaoLooks", new Date());
            
            return persistencia.salvarConfiguracoes(configuracoes);
        } catch (Exception e) {
            System.err.println("Erro ao salvar configurações de looks: " + e.getMessage());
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
    
    public List<Look> buscarLooksPorNome(String nome) {
        List<Look> resultado = new ArrayList<>();
        for (Look look : looks) {
            if (look.getNome().toLowerCase().contains(nome.toLowerCase())) {
                resultado.add(look);
            }
        }
        return resultado;
    }
    
    public List<Look> buscarLooksComItem(int itemId) {
        List<Look> resultado = new ArrayList<>();
        for (Look look : looks) {
            if (look.obterTodosItens().stream().anyMatch(item -> item.getId() == itemId)) {
                resultado.add(look);
            }
        }
        return resultado;
    }
    
    public int getTotalLooks() {
        return looks.size();
    }
    
    public Map<String, Integer> getEstatisticasUso() {
        Map<String, Integer> estatisticas = new HashMap<>();
        for (Look look : looks) {
            int usos = look.getQuantidadeUsos();
            if (usos == 0) {
                estatisticas.put("Nunca usado", estatisticas.getOrDefault("Nunca usado", 0) + 1);
            } else if (usos <= 5) {
                estatisticas.put("Pouco usado", estatisticas.getOrDefault("Pouco usado", 0) + 1);
            } else if (usos <= 15) {
                estatisticas.put("Moderadamente usado", estatisticas.getOrDefault("Moderadamente usado", 0) + 1);
            } else {
                estatisticas.put("Muito usado", estatisticas.getOrDefault("Muito usado", 0) + 1);
            }
        }
        return estatisticas;
    }
    
    public boolean criarBackup() {
        try {
            String timestamp = String.valueOf(System.currentTimeMillis());
            String arquivoBackup = "dados/backup_" + timestamp + "/looks.dat";
            java.io.File dirBackup = new java.io.File("dados/backup_" + timestamp);
            dirBackup.mkdirs();
            java.io.File arquivoOrigem = new java.io.File("dados/looks.dat");
            if (arquivoOrigem.exists()) {
                try (java.io.FileInputStream fis = new java.io.FileInputStream(arquivoOrigem);
                     java.io.FileOutputStream fos = new java.io.FileOutputStream(arquivoBackup)) {
                    
                    byte[] buffer = new byte[1024];
                    int bytesLidos;
                    while ((bytesLidos = fis.read(buffer)) != -1) {
                        fos.write(buffer, 0, bytesLidos);
                    }
                }
                return true;
            }
            return false;
        } catch (Exception e) {
            System.err.println("Erro ao criar backup de looks: " + e.getMessage());
            return false;
        }
    }
}