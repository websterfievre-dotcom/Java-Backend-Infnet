package br.edu.infnet.client;

public class Main {
    public static void main(String[] args) throws Exception {
        String url = args.length > 0 ? args[0] : "http://localhost:7000";
        ApiClient cliente = new ApiClient(url);
        long matricula = System.currentTimeMillis();
        System.out.println("=== POST /mensalistas ===");
        System.out.println(cliente.cadastrarMensalista(matricula, "Maria Silva", "Analista", 4500.00));
        System.out.println("=== GET /mensalistas ===");
        System.out.println(cliente.listarMensalistas());
        System.out.println("=== GET /mensalistas/{matricula} ===");
        System.out.println(cliente.buscarMensalista(matricula));
        System.out.println("=== GET /status ===");
        System.out.println(cliente.consultarStatus());
    }
}