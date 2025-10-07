package controller;

import dto.FuncionarioRequest;
import dto.FuncionarioResponse;
import service.FuncionarioClientService;
import io.javalin.http.Context;

public class FuncionarioClientController {

    private static final FuncionarioClientService servicoFuncionario = new FuncionarioClientService();

    public static void criarFuncionarioViaApiExterna(Context contexto) {
        FuncionarioRequest requisicao = contexto.bodyAsClass(FuncionarioRequest.class);
        FuncionarioResponse resposta = servicoFuncionario.criarFuncionarioViaApiExterna(requisicao);
        
        if (resposta != null) {
            contexto.status(201).json(resposta);
        } else {
            contexto.status(500).json("{'erro': 'Falha na comunicação com API externa'}");
        }
    }

    public static void listarTodosFuncionariosViaApiExterna(Context contexto) {
        String resposta = servicoFuncionario.listarTodosFuncionariosViaApiExterna();
        
        if (resposta != null) {
            contexto.status(200).result(resposta).header("Content-Type", "application/json");
        } else {
            contexto.status(500).json("{'erro': 'Falha na comunicação com API externa'}");
        }
    }

    public static void buscarFuncionarioPorMatriculaViaApiExterna(Context contexto) {
        String matricula = contexto.pathParam("matricula");
        String resposta = servicoFuncionario.buscarFuncionarioPorMatriculaViaApiExterna(matricula);
        
        if (resposta != null) {
            contexto.status(200).result(resposta).header("Content-Type", "application/json");
        } else {
            contexto.status(500).json("{'erro': 'Falha na comunicação com API externa'}");
        }
    }

    public static void obterStatusViaApiExterna(Context contexto) {
        String resposta = servicoFuncionario.obterStatusViaApiExterna();
        
        if (resposta != null) {
            contexto.status(200).result(resposta).header("Content-Type", "application/json");
        } else {
            contexto.status(500).json("{'erro': 'Falha na comunicação com API externa'}");
        }
    }
}
