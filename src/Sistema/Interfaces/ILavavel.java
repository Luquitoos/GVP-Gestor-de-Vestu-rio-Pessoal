package Sistema.Interfaces;

import java.util.Date;

public interface ILavavel {
    void registrarLavagem();
    void registrarLavagem(Date dataLavagem);
    int getQuantidadeLavagens();
    boolean isLavavel();
    boolean isLavado();
    void setLavado(boolean lavado);
}