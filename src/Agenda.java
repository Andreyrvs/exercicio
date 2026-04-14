public class Agenda {

    // String nomeclinica — nome da clínica
    private String nomeclinica;

    // Consulta[] consultas — array de Consultas (capacidade definida no construtor)
    private Consulta[] consultas;

    // int total — total de consultas cadastradas (inicia em 0)
    private int total = 0;

    public Agenda(String nomeclinica, int capacidade, int total) {
        this.nomeclinica = nomeclinica;
        this.consultas = new Consulta[capacidade];
        this.total = total;
    }

    public String getNomeclinica() {
        return nomeclinica;
    }

    public Consulta[] getConsultas() {
        return consultas;
    }

    public int getTotal() {
        return total;
    }

    void agendar(Consulta c) {
        if (total < consultas.length) {
            consultas[total] = c;
            total += 1;

        } else {
            System.out.println("lotado");
        }
    }

    int totalAgendadas() {
        int contador = 0;
        for (int i = 0; i < total; i++) {
            if (consultas[i].status() == "AGENDADA") {
                contador += 1;
            }

        }
        return contador;
    }

    int totalRealizadas() {
        int contador = 0;
        for (int i = 0; i < total; i++) {
            if (consultas[i].status() =="REALIZADA") {

                contador += 1;
            }

        }

        return contador;
    }

    double receitaTotal() {
        double somatorio = 0;

        for (int i = 0; i < total; i++) {
            if (consultas[i].status() == "REALIZADA") {

                somatorio += consultas[i].calcularHonorario();
            }
        }

        return somatorio;
    }

    Consulta proximaConsulta() {
        for (Consulta consulta : consultas) {
            if (consulta.status() == "AGENDADA") {
                return consulta;
            }
        }

        return null;
    }

    void listarTodas() {
        for (Consulta consulta : consultas) {
            System.out.println(consulta);
        }
    }

    void exibirRelatorio() {

        System.out.printf(
                "%n========================================%n AGENDA - Clínica Saúde & Vida %n========================================%n Total de consultas: %d%n Agendadas: %d | Realizadas: %d%n Receita total: %.2f%n ----------------------------------------%n Próxima consulta: %s - %s%n ",
                total, totalAgendadas(), totalRealizadas(), receitaTotal(), proximaConsulta().getPaciente().getNome(),
                proximaConsulta().getData());
    }

}
