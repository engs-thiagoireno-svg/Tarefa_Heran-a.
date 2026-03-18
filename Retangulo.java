package Att_02;

public class Retangulo extends Forma {

    private double largura;
    private double altura;

    public Retangulo(String cor, boolean preenchida, double largura, double altura) {
        super(cor, preenchida);
        this.largura = largura;
        this.altura = altura;
    }

    public double calcularArea() {
        return largura * altura;
    }

    public void exibir() {
        mostrarInfo();
        System.out.println("Área do Retângulo: " + calcularArea());
    }
}