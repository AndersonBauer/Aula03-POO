public class Pessoa {
    String nome;
    int idade;
    String profissao;

    public Pessoa(String nome){
        this.nome = nome;
    }
    public Pessoa(String nome, String profissao){
        this.nome = nome;
        this.profissao = profissao;
    }

    // Usado apenas para reaproveitar código, usado apenas na atividade 3
    public Pessoa(String nome, String profissao, int idade){
        this.nome = nome;
        this.profissao = profissao;
        this.idade = idade;
    }
}
