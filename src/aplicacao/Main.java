package aplicacao;

import GUI.MetodosComponentesLayout.JanelaPrincipal;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

public class Main {
	public static void main(String[] args) throws Exception {
        System.out.println("GVP - Gestor de Vestuário Pessoal");
        
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                try {
                    new JanelaPrincipal();
                    System.out.println("Interface gráfica iniciada com sucesso");
                } catch (Exception e) {
                    System.err.println("Erro ao iniciar a interface gráfica: " + e.getMessage());
                    e.printStackTrace();
                    JOptionPane.showMessageDialog(null, "Erro ao iniciar a aplicação: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println("Finalizando aplicação e salvando dados...");
            System.out.println("Aplicação finalizada.");
        }));
    }
}
