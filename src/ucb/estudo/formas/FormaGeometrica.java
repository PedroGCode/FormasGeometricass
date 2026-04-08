// FormaGeometrica.java
package ucb.estudo.formas;

public abstract class FormaGeometrica {
    protected String cor;

    public FormaGeometrica(String cor) {
        this.cor = cor;
    }

    public abstract double calcularArea();
    public abstract double calcularPerimetro();

    public void exibirInfo() {
        System.out.println("Forma: " + getClass().getSimpleName());
        System.out.println("Cor: " + cor);
        System.out.println("Área: " + calcularArea());
        System.out.println("Perímetro: " + calcularPerimetro());
    }
}