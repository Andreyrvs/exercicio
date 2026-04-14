public class Consulta {
    // Paciente paciente — objeto Paciente associado à consulta
    private Paciente paciente;

    // String medico — nome do médico
    private String medico;

    // String especialidade — ex: "CLÍNICA GERAL", "CARDIOLOGIA", "DERMATOLOGIA"
    private String especialidade;

    // String data — no formato "DD/MM/AAAA"
    private String data;

    // boolean realizada — false por padrão (consulta ainda não aconteceu)
    private boolean realizada;

    public Consulta(Paciente paciente, String medico, String especialidade, String data) {
        this.paciente = paciente;
        this.medico = medico;
        this.especialidade = especialidade;
        this.data = data;
        this.realizada = false;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public String getMedico() {
        return medico;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public String getData() {
        return data;
    }

    public boolean isRealizada() {
        return realizada;
    }

    double calcularHonorario() {
        double valor = 0;

        if (paciente.getConvenio() == "PARTICULAR") {
            valor = 250;
        }
        if (paciente.getConvenio() == "UNIMED") {
            valor = 180;
        }

        if (paciente.getConvenio() == "BRADESCO") {
            valor = 200;
        }

        if (especialidade == "CARDIOLOGIA") {
            valor += 100;
        }
        return valor;
    }

    boolean realizarConsulta() {
        if (paciente.usarCredito(calcularHonorario())) {
            realizada = true;
            return true;
        }

        return false;
    }

    String status() {
        if (realizada) {

            return "REALIZADA";
        }
        return "AGENDADA";

    }

    void exibirResumo() {
        System.out.printf(
                "--- Consulta ---%n Paciente: %s (%s)%n  Médico: %s - %s%n Data: %t%n Honorário: R$%.2f%n Status: %s%n",
                paciente.getNome(), paciente.getConvenio(), medico, especialidade, data, calcularHonorario(),
                status());
    }

}
