public class Veiculo {
    private String modelo;
    private int ano;
    private String potencia;

    public Veiculo(String modelo, int ano, String potencia){
        this.modelo = modelo;
        this.ano = ano;
        this.potencia = potencia;
    }
    public void acelerar(){
        System.out.println("O veículo está acelerando!");
    }
    public  void frear(){
        System.out.println("O veículo freou!");
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public String getPotencia() {
        return potencia;
    }

    public void setPotencia(String potencia) {
        this.potencia = potencia;
    }
}
