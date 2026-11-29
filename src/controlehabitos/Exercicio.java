package controlehabitos;

import java.time.LocalTime;

public class Exercicio {

    private final LocalTime inicio;
    private LocalTime fim;

    public Exercicio(LocalTime inicio) {
        this.inicio = inicio;
    }

    public LocalTime getInicio() {
        return inicio;
    }

    public LocalTime getFim() {
        return fim;
    }

    public void finalizar(LocalTime fim) {
        this.fim = fim;
    }

    public boolean estaFinalizado() {
        return fim != null;
    }
}

