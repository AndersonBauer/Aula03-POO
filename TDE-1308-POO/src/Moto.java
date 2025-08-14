public class Moto extends Veiculo{
    public Moto(String modelo, int ano, String potencia){
        super(modelo, ano, potencia);
    }
    public void acelerar(){
        System.out.println("O moto está acelerando!");
    }
    public void frear(){
        System.out.println("O moto freou!");
    }
}
