import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        //Crie uma classe Pessoa com sobrecarga de construtor, a classe deve ter os atributos nome, idade e profissão e um construtor
        // onde seja possível passar apenas o nome e no outro nome e profissão.

        Pessoa pessoa1 = new Pessoa("Anderson");
        System.out.println(pessoa1.nome);

        Pessoa pessoa2 = new Pessoa("Isabel","Professora");
        System.out.println(pessoa2.nome + "\n" + pessoa2.profissao); // FIM DA 1

        //Crie uma classe carro com atributos e comportamentos que você ache necessário para um carro.

        Carro carro1 = new Carro("Honda",2012, "Turbo"); //seta valores pro carro com o contrutor e testa

        System.out.println(carro1.getModelo());
        System.out.println(carro1.getPotencia());
        System.out.println(carro1.getAno());
        carro1.acelerar();
        carro1.frear();

        carro1.setModelo("Mitsubishi"); // altera os valores e testa novamente
        carro1.setAno(2023);
        carro1.setPotencia("Bi-Turbo");

        System.out.println(carro1.getModelo());
        System.out.println(carro1.getPotencia());
        System.out.println(carro1.getAno());

        Moto moto1 = new Moto("Honda",2023,"220cc"); // seta is valores pra moto com o construtor e testa

        System.out.println(moto1.getModelo());
        System.out.println(moto1.getPotencia());
        System.out.println(moto1.getAno());
        moto1.acelerar();
        moto1.frear();

        moto1.setModelo("CG"); // altera os valores e testa novamente
        moto1.setAno(2012);
        moto1.setPotencia("160cc");

        System.out.println(moto1.getModelo());
        System.out.println(moto1.getPotencia());
        System.out.println(moto1.getAno()); // FIM DA 2


        //Crie uma classe pessoa e leia do console seus atributos de nome, idade e profissão.
        Scanner scan = new Scanner(System.in); //usado para ler entrada de dados do usuário

        System.out.println("Qual o seu nome? ");
        String nome = scan.nextLine();

        System.out.println("Qual a sua idade? ");
        int idade = scan.nextInt();
        scan.nextLine(); // usado para contabilizar o enter após a digitação da idade

        System.out.println("Qual a sua profissão? ");
        String profissao = scan.nextLine();

        Pessoa pessoa3 = new Pessoa(nome, profissao, idade);

        System.out.println("Nome = " + pessoa3.nome + "\nIdade = " + pessoa3.idade + "\nProfissão = " + pessoa3.profissao + "\nFIM");
    }
}