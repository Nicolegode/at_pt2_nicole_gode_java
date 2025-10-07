package service;

import dto.FuncionarioRequest;
import dto.FuncionarioResponse;
import client.FuncionarioHttpClient;

public class FuncionarioClientService {

    private final FuncionarioHttpClient clienteHttp;

    public FuncionarioClientService() {
        this.clienteHttp = new FuncionarioHttpClient();
    }

    public FuncionarioResponse criarFuncionarioViaApiExterna(FuncionarioRequest requisicao) {
        return clienteHttp.cadastrarFuncionario(requisicao);
    }

    public String listarTodosFuncionariosViaApiExterna() {
        return clienteHttp.obterTodosFuncionarios();
    }

    public String buscarFuncionarioPorMatriculaViaApiExterna(String matricula) {
        return clienteHttp.buscarFuncionarioPorMatricula(matricula);
    }

    public String obterStatusViaApiExterna() {
        return clienteHttp.verificarStatusSistema();
    }
}
