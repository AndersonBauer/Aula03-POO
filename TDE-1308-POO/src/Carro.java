public class Carro extends Veiculo{
    public Carro(String modelo, int ano, String potencia){
        super(modelo, ano, potencia);
    }
    public void acelerar(){
        System.out.println("O carro está acelerando!");
    }
    public void frear(){
        System.out.println("O carro freou!");
    }
}
