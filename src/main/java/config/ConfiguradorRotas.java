package config;

import controller.FuncionarioClientController;
import io.javalin.Javalin;

public class ConfiguradorRotas {

    public static void configurarEndpoints(Javalin aplicacao) {
        aplicacao.post("/funcionarios", FuncionarioClientController::criarFuncionarioViaApiExterna);
        aplicacao.get("/funcionarios", FuncionarioClientController::listarTodosFuncionariosViaApiExterna);
        aplicacao.get("/funcionarios/{matricula}", FuncionarioClientController::buscarFuncionarioPorMatriculaViaApiExterna);
        aplicacao.get("/status", FuncionarioClientController::obterStatusViaApiExterna);
    }
}
