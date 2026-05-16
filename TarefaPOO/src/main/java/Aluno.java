public class Aluno extends Pessoa {
    private int matricula;
    private Disciplina[]disciplinas;


public Aluno(String nome, int idade){
    super(nome, idade);
}

public Aluno(String nome, int idade, int matricula){
    super(nome, idade);
    this.matricula=matricula;
}

@Override
    public void exibirInformacoes(){
    super.exibirInformacoes();
}
}


