// App.java
package ucb.estudo.formas;

public class App {
    public static void main(String[] args) {
        Retangulo ret = new Retangulo("Azul", 5.0, 3.0);
        Circulo cir = new Circulo("Vermelho", 4.0);

        ret.exibirInfo();
        System.out.println("---");
        cir.exibirInfo();
    }
}