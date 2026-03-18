package Att_02;

public class Circulo extends Forma {

    private double raio;

    public Circulo(String cor, boolean preenchida, double raio) {
        super(cor, preenchida);
        this.raio = raio;
    }

    public double calcularArea() {
        return Math.PI * raio * raio;
    }

    public void exibir() {
        mostrarInfo();
        System.out.println("Área do Círculo: " + calcularArea());
    }
}