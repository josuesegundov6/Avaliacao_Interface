package controlehabitos;

import java.time.LocalTime;

public class Refeicao {

    private final String nome;
    private final LocalTime horario;

    public Refeicao(String nome, LocalTime horario) {
        this.nome = nome;
        this.horario = horario;
    }

    public String getNome() {
        return nome;
    }

    public LocalTime getHorario() {
        return horario;
    }

    @Override
    public String toString() {
        return nome + " - " + horario;
    }
}