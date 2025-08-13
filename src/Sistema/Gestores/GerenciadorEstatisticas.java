package Sistema.Gestores;

import Sistema.ConceitosVerbos.Look;
import Sistema.vestimentas.ItemVestuarioAb;
import java.util.*;

public class GerenciadorEstatisticas {
    private GerenciadorVestuario gerenciadorVestuario;
    private GerenciadorLooks gerenciadorLooks;
    private GerenciadorLavagem gerenciadorLavagem;
    
    public GerenciadorEstatisticas(GerenciadorVestuario gerenciadorVestuario, GerenciadorLooks gerenciadorLooks, GerenciadorLavagem gerenciadorLavagem) {
        this.gerenciadorVestuario = gerenciadorVestuario;
        this.gerenciadorLooks = gerenciadorLooks;
        this.gerenciadorLavagem = gerenciadorLavagem;
    }
    public List<ItemVestuarioAb> getRoupasMaisUsadas(int limite) {
        return gerenciadorVestuario.listarItensMaisUsados(limite);
    }
    
    public List<ItemVestuarioAb> getRoupasMenosUsadas(int limite) {
        return gerenciadorVestuario.listarItensMenosUsados(limite);
    }
    
    public List<ItemVestuarioAb> getRoupasEmprestadas() {
        return gerenciadorVestuario.listarItensEmprestados();
    }
    
    public List<Look> getLooksMaisUsados(int limite) {
        return gerenciadorLooks.listarLooksMaisUsados(limite);
    }
    
    public List<Look> getLooksMenosUsados(int limite) {
        return gerenciadorLooks.listarLooksMenosUsados(limite);
    }
    
    public int getTotalRoupas() {
        return gerenciadorVestuario.getTotalItens();
    }
    
    public int getTotalLooks() {
        return gerenciadorLooks.getTotalLooks();
    }
    
    public int getTotalLavagens() {
        return gerenciadorLavagem.getTotalLavagens();
    }
}