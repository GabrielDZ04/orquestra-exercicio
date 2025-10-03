package instrumentos_exer;

public class instruViolao extends InstrumentoMusical {
    private int numeroCordas;

    public instruViolao(String nome, String material, int numeroCordas) {
        super(nome, material);
        this.numeroCordas = numeroCordas;
    }

    @Override
    public void tocar() {
        System.out.println("Tocando o violão: " + nome + " com " + numeroCordas + " cordas...");
        System.out.println(" Dedilhando uma melodia romântica.");
    }

    @Override
    public void afinar() {
        super.afinar();
        System.out.println("Afinando o violão: " + nome + " com " + numeroCordas + " cordas...");
    }

    @Override
    public void mostrarInformacoes() {
        super.mostrarInformacoes();
        System.out.println("Número de Cordas: " + numeroCordas);
    }
    public int getNumeroCordas() {
        return numeroCordas;
    }
}