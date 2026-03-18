package Att_02;

public class Forma {

    protected String cor;
    protected boolean preenchida;

    public Forma(String cor, boolean preenchida) {
        this.cor = cor;
        this.preenchida = preenchida;
    }

    public void mostrarInfo() {
        System.out.println("Cor: " + cor);
        System.out.println("Preenchida: " + preenchida);
    }
}