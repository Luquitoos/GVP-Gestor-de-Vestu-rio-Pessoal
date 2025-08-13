package GUI.MetodosComponentesLayout;

import java.awt.*;
import javax.swing.*;

public class QuebraLinhaLayoutCatalogo extends FlowLayout {
    private static final long serialVersionUID = 1L;
    
    public QuebraLinhaLayoutCatalogo() {
        super();
    }
    
    public QuebraLinhaLayoutCatalogo(int alinhamento) {
        super(alinhamento);
    }
    
    public QuebraLinhaLayoutCatalogo(int alinhamento, int espacoHorizontal, int espacoVertical) {
        super(alinhamento, espacoHorizontal, espacoVertical);
    }
    
    public Dimension preferredLayoutSize(Container alvo) {
        return tamanhoLayout(alvo, true);
    }
    
    public Dimension minimumLayoutSize(Container alvo) {
        Dimension minimo = tamanhoLayout(alvo, false);
        minimo.width -= (getHgap() + 1);
        return minimo;
    }
    
    private Dimension tamanhoLayout(Container alvo, boolean preferido) {
        synchronized (alvo.getTreeLock()) {
            Container container = alvo;
            
            while (container.getSize().width == 0 && container.getParent() != null) {
                container = container.getParent();
            }
            int larguraAlvo = container.getSize().width;
            
            if (larguraAlvo == 0) {
                larguraAlvo = Integer.MAX_VALUE;
            }
            
            int espacoHorizontal = getHgap();
            int espacoVertical = getVgap();
            Insets margens = alvo.getInsets();
            int margensHorizontaisEEspaco = margens.left + margens.right + (espacoHorizontal * 2);
            int larguraMaxima = larguraAlvo - margensHorizontaisEEspaco;
            Dimension dimensao = new Dimension(0, 0);
            int larguraLinha = 0;
            int alturaLinha = 0;            
            int numeroMembros = alvo.getComponentCount();
            
            for (int i = 0; i < numeroMembros; i++) {
                Component componente = alvo.getComponent(i);
                
                if (componente.isVisible()) {
                    Dimension tamanhoComponente;
                    if (preferido) {
                        tamanhoComponente = componente.getPreferredSize();
                    } else {
                        tamanhoComponente = componente.getMinimumSize();
                    }
    
                    if (larguraLinha + tamanhoComponente.width > larguraMaxima && larguraLinha > 0) {
                        adicionarLinha(dimensao, larguraLinha, alturaLinha);
                        larguraLinha = tamanhoComponente.width;
                        alturaLinha = tamanhoComponente.height;
                    } else {
                        larguraLinha += tamanhoComponente.width + espacoHorizontal;
                        alturaLinha = Math.max(alturaLinha, tamanhoComponente.height);
                    }
                }
            }
            adicionarLinha(dimensao, larguraLinha, alturaLinha);
            dimensao.width = Math.min(dimensao.width, larguraAlvo);
            dimensao.width += margensHorizontaisEEspaco;
            dimensao.height += margens.top + margens.bottom + espacoVertical * 2;
            Container painelRolagem = SwingUtilities.getAncestorOfClass(JScrollPane.class, alvo);
            if (painelRolagem != null && alvo.isValid()) {
                dimensao.width -= (espacoHorizontal + 1);
            }
            
            return dimensao;
        }
    }
    
    private void adicionarLinha(Dimension dimensao, int larguraLinha, int alturaLinha) {
        dimensao.width = Math.max(dimensao.width, larguraLinha);
        
        if (dimensao.height > 0) {
            dimensao.height += getVgap();
        }
        
        dimensao.height += alturaLinha;
    }
}