public class Professor extends Pessoa {
    private String especialização;


    public Professor(String nome) {
        super(nome);
    }


    public Professor(String nome, String especialização) {
        super(nome);
        this.especialização = especialização;
    }

    public void exibirInformações() {
        super.exibirInformacoes();
    }
}