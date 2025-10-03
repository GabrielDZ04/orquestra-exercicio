package instrumentos_exer;

public class instruBateria extends InstrumentoMusical {
    private int numeroPecas;

    public instruBateria(String nome, String material, int numeroPecas) {
        super(nome, material);
        this.numeroPecas = numeroPecas;
    }

    @Override
    public void tocar() {
        System.out.println("Marcando o ritmo na " + nome + " com " + this.getNumeroPecas() + " peças...");
        System.out.println(" Ritmo enérgico e contagiante.");
    }

    @Override
    public void afinar() {
        super.afinar();
        System.out.println("Ajustando a tensão das peles dos tambores.");
    }

    @Override
    public void mostrarInformacoes() {
        super.mostrarInformacoes();
        System.out.println("Número de Peças: " + numeroPecas);
    }

    public int getNumeroPecas() {
        return numeroPecas;
    }
}
