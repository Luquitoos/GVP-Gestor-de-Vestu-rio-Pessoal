package Sistema.Persistencia;

import Sistema.ConceitosVerbos.Lavagem;
import java.io.*;
import java.util.*;

public class LavagemDados {
    private static final String arquivo_lavagens = "dados/lavagens.dat";
    private static final String arquivo_config_lavagem = "dados/config_lavagem.dat";
    
    public LavagemDados() {
        File diretorio = new File("dados");
        if (!diretorio.exists()) {
            diretorio.mkdirs();
        }
    }
    
    public boolean salvarLavagens(List<Lavagem> lavagens) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(arquivo_lavagens))) {
            oos.writeObject(lavagens);
            return true;
        } catch (IOException e) {
            System.err.println("Erro ao salvar lavagens: " + e.getMessage());
            return false;
        }
    }
    
    @SuppressWarnings("unchecked")
    public List<Lavagem> carregarLavagens() {
        File arquivo = new File(arquivo_lavagens);
        if (!arquivo.exists()) {
            System.out.println("Arquivo de lavagens não encontrado. Iniciando com lista vazia.");
            return new ArrayList<>();
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(arquivo_lavagens))) {
            List<Lavagem> lavagens = (List<Lavagem>) ois.readObject();
            return lavagens;
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Erro ao carregar lavagens: " + e.getMessage());
            return new ArrayList<>();
        }
    }
    
    public boolean salvarLavagem(Lavagem lavagem) {
        List<Lavagem> lavagens = carregarLavagens();
        
        boolean encontrada = false;
        for (int i = 0; i < lavagens.size(); i++) {
            if (lavagens.get(i).getId() == lavagem.getId()) {
                lavagens.set(i, lavagem);
                encontrada = true;
                break;
            }
        }
        
        if (!encontrada) {
            lavagens.add(lavagem);
        }
        
        return salvarLavagens(lavagens);
    }
    
    public boolean excluirLavagem(int id) {
        List<Lavagem> lavagens = carregarLavagens();
        boolean removida = lavagens.removeIf(lavagem -> lavagem.getId() == id);
        
        if (removida) {
            return salvarLavagens(lavagens);
        }
        return false;
    }
    
    public Lavagem buscarLavagemPorId(int id) {
        List<Lavagem> lavagens = carregarLavagens();
        for (Lavagem lavagem : lavagens) {
            if (lavagem.getId() == id) {
                return lavagem;
            }
        }
        return null;
    }
    
    public List<Lavagem> listarTodasLavagens() {
        return carregarLavagens();
    }
    
    public boolean salvarProximoId(int proximoId) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(arquivo_config_lavagem))) {
            oos.writeInt(proximoId);
            return true;
        } catch (IOException e) {
            System.err.println("Erro ao salvar próximo ID de lavagem: " + e.getMessage());
            return false;
        }
    }
    
    public int carregarProximoId() {
        File arquivo = new File(arquivo_config_lavagem);
        if (!arquivo.exists()) {
            return 1;
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(arquivo_config_lavagem))) {
            return ois.readInt();
        } catch (IOException e) {
            System.err.println("Erro ao carregar próximo ID de lavagem: " + e.getMessage());
            return 1;
        }
    }
}