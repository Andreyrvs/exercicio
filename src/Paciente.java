
public class Paciente {
    private String nome;

    // String @param cpf — CPF no formato "000.000.000-00"
    private String cpf;
    private int idade;

    // String @param convenio — "PARTICULAR", "UNIMED" ou "BRADESCO"
    private String convenio;

    // double @param saldoCredito — saldo de crédito para consultas (inicia em 0.0)
    private double saldoCredito;

    public Paciente(String nome, String cpf, int idade, String convenio) {
        this.nome = nome;
        this.cpf = cpf;
        this.idade = idade;
        this.convenio = convenio;
        this.saldoCredito = 0.0;
    }

    public String getNome() {return nome;}
    public String getCpf() {return cpf;}    
    public int getIdade() {return idade;}
    public String getConvenio() {return convenio;}
    public double getSaldoCredito() {return saldoCredito;}
    
    public void setConvenio(String convenio) {this.convenio = convenio;}
    public void setNome(String nome) {this.nome = nome;}
    public void setSaldoCredito(double saldoCredito) {this.saldoCredito = saldoCredito;}

    boolean isMaiorIdade() {
        if (idade >= 18) {
            return true;
        }
        return false;
    }

    void adicionarCredito(double v) {
        if (v > 0) {
            saldoCredito += v;
        }
    }

    boolean usarCredito(double v) {

        if (saldoCredito > v) {
            v -= saldoCredito;
            return true;
        }
        return false;
    }

    String categoriaConvenio() {
        if (convenio == "UNIMED" || convenio == "BRADESCO") {
            return "PREMIUM";
        }

        return convenio == "PARTICULAR" ? "BÁSICO" : "";
    }

    void exibirDados() {
        System.out.printf("=== Dados do Paciente ===\n Nome: %s%n Cpf: %s%n Idade: %d%n Convênio: %s%n Crédito: %.2f",
                nome, cpf, idade, convenio, saldoCredito);
    }

}
