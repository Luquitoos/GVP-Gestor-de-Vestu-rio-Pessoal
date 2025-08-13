package Sistema.Interfaces;

import java.util.Date;

public interface IEmprestavel {
     void registrarEmprestimo(String nomeEmprestario, String observacoes);
     int quantidadeDeDiasDesdeOEmprestimo();
     void registrarDevolucao();
     boolean isEmprestado();
     String getNomeEmprestario();
     Date getDataEmprestimo();
     String getObservacoesEmprestimo();
}
