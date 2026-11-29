package controlehabitos;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class ControleHabitosImpl implements ControleHabitos {

    private final List<Refeicao> refeicoes = new ArrayList<>();
    private Exercicio exercicioAtual;

    @Override
    public void registrarRefeicao(String refeicao, LocalTime horario)
            throws DadosInvalidosException {

        if (refeicao == null || refeicao.trim().isEmpty()) {
            throw new DadosInvalidosException(
                    "O nome da refeição não pode estar vazio.");
        }

        if (horario == null) {
            throw new DadosInvalidosException(
                    "O horário da refeição é obrigatório.");
        }

        refeicoes.add(new Refeicao(refeicao.trim(), horario));
    }

    @Override
    public List<String> consultarRefeicoes() {
        List<String> resultado = new ArrayList<>();

        for (Refeicao refeicao : refeicoes) {
            resultado.add(refeicao.toString());
        }

        return resultado;
    }

    @Override
    public void registrarInicioDoExercicio(LocalTime inicio)
            throws DadosInvalidosException {

        if (inicio == null) {
            throw new DadosInvalidosException(
                    "O horário de início é obrigatório.");
        }

        if (exercicioAtual != null && !exercicioAtual.estaFinalizado()) {
            throw new DadosInvalidosException(
                    "O exercício anterior ainda não foi finalizado.");
        }

        exercicioAtual = new Exercicio(inicio);
    }

    @Override
    public void registrarFimExercicio(LocalTime fim)
            throws DadosInvalidosException {

        if (fim == null) {
            throw new DadosInvalidosException(
                    "O horário de término é obrigatório.");
        }

        if (exercicioAtual == null || exercicioAtual.estaFinalizado()) {
            throw new DadosInvalidosException(
                    "Registre um início de exercício antes do término.");
        }

        if (!fim.isAfter(exercicioAtual.getInicio())) {
            throw new DadosInvalidosException(
                    "O término deve ser posterior ao início.");
        }

        exercicioAtual.finalizar(fim);
    }

    @Override
    public String verificarHabitosAlimentares() {
        if (refeicoes.isEmpty()) {
            return "Nenhuma refeição foi registrada.";
        }

        if (refeicoes.size() >= 3) {
            return "Foram registradas " + refeicoes.size()
                    + " refeições. Há pelo menos três refeições registradas.";
        }

        return "Foram registradas " + refeicoes.size()
                + " refeição(ões). Ainda há menos de três refeições registradas.";
    }
}
