package Att_02;

public class Main {
    public static void main(String[] args) {

        Retangulo r = new Retangulo("Azul", true, 5, 3);
        Circulo c = new Circulo("Vermelho", false, 2.5);

        System.out.println("=== Retângulo ===");
        r.exibir();

        System.out.println("\n=== Círculo ===");
        c.exibir();
    }
}