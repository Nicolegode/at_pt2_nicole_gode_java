package client;

import dto.FuncionarioRequest;
import dto.FuncionarioResponse;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class FuncionarioHttpClient {

    private static final String URL_API_EXTERNA = "http://localhost:8082";
    private final ObjectMapper mapeadorJson;

    public FuncionarioHttpClient() {
        this.mapeadorJson = new ObjectMapper();
    }

    public FuncionarioResponse cadastrarFuncionario(FuncionarioRequest dadosRequisicao) {
        try {
            URL endpoint = new URL(URL_API_EXTERNA + "/funcionarios");
            HttpURLConnection conexao = (HttpURLConnection) endpoint.openConnection();
            conexao.setRequestMethod("POST");
            conexao.setRequestProperty("Content-Type", "application/json");
            conexao.setDoOutput(true);

            String jsonDados = mapeadorJson.writeValueAsString(dadosRequisicao);

            try (OutputStream fluxoSaida = conexao.getOutputStream()) {
                byte[] bytesEntrada = jsonDados.getBytes(StandardCharsets.UTF_8);
                fluxoSaida.write(bytesEntrada, 0, bytesEntrada.length);
            }

            int statusResposta = conexao.getResponseCode();
            if (statusResposta == HttpURLConnection.HTTP_CREATED) {
                String corpoResposta = new String(conexao.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
                return mapeadorJson.readValue(corpoResposta, FuncionarioResponse.class);
            } else {
                System.out.println("Falha na requisição POST. Status: " + statusResposta);
                return null;
            }
        } catch (Exception erro) {
            System.out.println("Erro durante requisição: " + erro.getMessage());
            return null;
        }
    }

    public String obterTodosFuncionarios() {
        try {
            URL endpoint = new URL(URL_API_EXTERNA + "/funcionarios");
            HttpURLConnection conexao = (HttpURLConnection) endpoint.openConnection();
            conexao.setRequestMethod("GET");
            conexao.setRequestProperty("Content-Type", "application/json");

            int statusResposta = conexao.getResponseCode();
            if (statusResposta == HttpURLConnection.HTTP_OK) {
                return new String(conexao.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
            } else {
                System.out.println("Falha na requisição GET. Status: " + statusResposta);
                return null;
            }
        } catch (Exception erro) {
            System.out.println("Erro durante requisição GET: " + erro.getMessage());
            return null;
        }
    }

    public String buscarFuncionarioPorMatricula(String numeroMatricula) {
        try {
            URL endpoint = new URL(URL_API_EXTERNA + "/funcionarios/" + numeroMatricula);
            HttpURLConnection conexao = (HttpURLConnection) endpoint.openConnection();
            conexao.setRequestMethod("GET");
            conexao.setRequestProperty("Content-Type", "application/json");

            int statusResposta = conexao.getResponseCode();
            if (statusResposta == HttpURLConnection.HTTP_OK) {
                return new String(conexao.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
            } else {
                System.out.println("Falha na requisição GET com parâmetro. Status: " + statusResposta);
                return null;
            }
        } catch (Exception erro) {
            System.out.println("Erro durante requisição GET: " + erro.getMessage());
            return null;
        }
    }

    public String verificarStatusSistema() {
        try {
            URL endpoint = new URL(URL_API_EXTERNA + "/status");
            HttpURLConnection conexao = (HttpURLConnection) endpoint.openConnection();
            conexao.setRequestMethod("GET");
            conexao.setRequestProperty("Content-Type", "application/json");

            int statusResposta = conexao.getResponseCode();
            if (statusResposta == HttpURLConnection.HTTP_OK) {
                return new String(conexao.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
            } else {
                System.out.println("Falha na requisição GET /status. Status: " + statusResposta);
                return null;
            }
        } catch (Exception erro) {
            System.out.println("Erro durante requisição GET /status: " + erro.getMessage());
            return null;
        }
    }
}
