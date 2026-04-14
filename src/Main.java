
// contexto - Sistema de Clínica Médica
public class Main {
    Agenda agenda;
    // consulta
    Consulta consulta;
    Paciente paciente;
    public static void main(String[] args) throws Exception {


        Agenda agenda = new Agenda("Clínica Saúde & vida", 10,0);
        Paciente andrey = new Paciente("Andrey", "977.516.410-96", 27, "PARTICULAR");
        Paciente adrian = new Paciente("Adrian", "314.086.680-17", 22, "BRADESCO");
        Paciente nicolas = new Paciente("Nicolas", "549.835.610-21", 20, "UNIMED" );
        nicolas.adicionarCredito(300.0);
     
        Consulta consulta1 = new Consulta(nicolas, "Victor", "CARDIOLOGISTA", "15/04/2026");
        Consulta consulta2 = new Consulta(andrey, "Marcos", "CARDIOLOGISTA", "16/04/2026");
        Consulta consulta3 = new Consulta(nicolas, "Victor", "CARDIOLOGISTA", "17/04/2026");
        Consulta consulta4 = new Consulta(adrian, "Leonor", "CARDIOLOGISTA", "18/04/2026");

        agenda.agendar(consulta1);
        agenda.agendar(consulta2);
        agenda.agendar(consulta3);
        agenda.agendar(consulta4);

        consulta1.realizarConsulta();
        consulta2.realizarConsulta();

        andrey.exibirDados();
        adrian.exibirDados();
        nicolas.exibirDados();

        agenda.exibirRelatorio();

   
    }
}
