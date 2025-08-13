package Sistema.Persistencia;

import Sistema.vestimentas.*;
import java.io.*;
import java.util.*;

public class Persistencia {
    private static final String arquivo_itens = "dados/itens.dat";
    private static final String arquivo_looks = "dados/looks.dat";
    private static final String arquivo_lavagens = "dados/lavagens.dat";
    private static final String arquivo_config = "dados/config.dat";
    
    public Persistencia() {
        criarDiretorioSeNaoExistir();
    }
    
    private void criarDiretorioSeNaoExistir() {
        File diretorio = new File("dados");
        if (!diretorio.exists()) {
            diretorio.mkdirs();
            System.out.println("Diretório 'dados' criado");
        }
    }
    
    public boolean salvarItens(List<ItemVestuarioAb> itens) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(arquivo_itens))) {
            oos.writeObject(itens);
            return true;
        } catch (IOException e) {
            System.err.println("Erro ao salvar itens: " + e.getMessage());
            return false;
        }
    }
    
    @SuppressWarnings("unchecked")
    public List<ItemVestuarioAb> carregarItens() {
        File arquivo = new File(arquivo_itens);
        if (!arquivo.exists()) {
            System.out.println("Arquivo de itens não encontrado. O programa iniciará com lista vazia.");
            return new ArrayList<>();
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(arquivo_itens))) {
            List<ItemVestuarioAb> itens = (List<ItemVestuarioAb>) ois.readObject();
            return itens;
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Erro ao carregar itens: " + e.getMessage());
            return new ArrayList<>();
        }
    }
    
    public boolean salvarConfiguracoes(Map<String, Object> configuracoes) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(arquivo_config))) {
            oos.writeObject(configuracoes);
            return true;
        } catch (IOException e) {
            System.err.println("Erro ao salvar configurações: " + e.getMessage());
            return false;
        }
    }
    
    @SuppressWarnings("unchecked")
    public Map<String, Object> carregarConfiguracoes() {
        File arquivo = new File(arquivo_config);
        if (!arquivo.exists()) {
            System.out.println("Arquivo de configurações não encontrado, usando configurações padrão.");
            return new HashMap<>();
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(arquivo_config))) {
            Map<String, Object> configuracoes = (Map<String, Object>) ois.readObject();
            return configuracoes;
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Erro ao carregar configurações: " + e.getMessage());
            return new HashMap<>();
        }
    }
    
    public boolean criarBackup() {
        try {
            String timestamp = String.valueOf(System.currentTimeMillis());
            String diretorioBackup = "dados/backup_" + timestamp;
            File dirBackup = new File(diretorioBackup);
            dirBackup.mkdirs();
            
            copiarArquivo(arquivo_itens, diretorioBackup + "/itens.dat");
            copiarArquivo(arquivo_config, diretorioBackup + "/config.dat");
            
            System.out.println("Backup criado em: " + diretorioBackup);
            return true;
        } catch (Exception e) {
            System.err.println("Erro ao criar backup: " + e.getMessage());
            return false;
        }
    }
    
    private void copiarArquivo(String origem, String destino) throws IOException {
        File arquivoOrigem = new File(origem);
        if (arquivoOrigem.exists()) {
            try (FileInputStream fis = new FileInputStream(arquivoOrigem);
                 FileOutputStream fos = new FileOutputStream(destino)) {
                
                byte[] buffer = new byte[1024];
                int bytesLidos;
                while ((bytesLidos = fis.read(buffer)) != -1) {
                    fos.write(buffer, 0, bytesLidos);
                }
            }
        }
    }
    
    public boolean verificarIntegridade() {
        try {
            carregarItens();
            carregarConfiguracoes();
            System.out.println("Integridade dos dados estão de corretas.");
            return true;
        } catch (Exception e) {
            System.err.println("Problemas de integridade detectados: " + e.getMessage());
            return false;
        }
    }
    
    public boolean limparDados() {
        try {
            File[] arquivos = {
                new File(arquivo_itens),
                new File(arquivo_looks),
                new File(arquivo_lavagens),
                new File(arquivo_config)
            };
            
            for (File arquivo : arquivos) {
                if (arquivo.exists()) {
                    arquivo.delete();
                }
            }
            
            System.out.println("Todos os dados foram limpos.");
            return true;
        } catch (Exception e) {
            System.err.println("Erro ao limpar dados: " + e.getMessage());
            return false;
        }
    }
}