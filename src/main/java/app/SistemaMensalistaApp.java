package app;

import config.ConfiguradorRotas;
import io.javalin.Javalin;

public class SistemaMensalistaApp {

    public static void main(String[] args) {
        Javalin aplicacao = Javalin.create(configuracao -> {
            configuracao.bundledPlugins.enableCors(cors -> {
                cors.addRule(regra -> {
                    regra.anyHost();
                });
            });
        });

        ConfiguradorRotas.configurarEndpoints(aplicacao);

        aplicacao.start(8081);

        System.out.println("=====================================");
        System.out.println("Sistema Mensalista iniciado!");
        System.out.println("Servidor rodando na porta 8081");
        System.out.println(" Endpoints disponíveis:");
        System.out.println("   POST /funcionarios");
        System.out.println("   GET  /funcionarios");
        System.out.println("   GET  /funcionarios/{matricula}");
        System.out.println("   GET  /status");
        System.out.println("=====================================");
    }
}
