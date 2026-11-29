package controlehabitos;

import java.time.LocalTime;
import java.util.List;

public interface ControleHabitos {

    void registrarRefeicao(String refeicao, LocalTime horario)
            throws DadosInvalidosException;

    List<String> consultarRefeicoes();

    void registrarInicioDoExercicio(LocalTime inicio)
            throws DadosInvalidosException;

    void registrarFimExercicio(LocalTime fim)
            throws DadosInvalidosException;

    String verificarHabitosAlimentares();
}
