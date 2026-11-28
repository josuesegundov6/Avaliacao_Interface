import java.time.LocalTime;
import java.util.List;

public interface ControleHabitos {

    // Registrar uma refeição
    void registrarRefeicao(String refeicao, LocalTime horario)
            throws DadosInvalidosException;

    // Consultar refeições registradas
    List<String> consultarRefeicoes();

    // Registrar início do exercício
    void registrarInicioDoExercicio(LocalTime inicio)
            throws DadosInvalidosException;

    // Registrar fim do exercício
    void registrarFimExercicio(LocalTime fim)
            throws DadosInvalidosException;

    // Verificar hábitos alimentares
    String verificarHabitosAlimentares();

}

