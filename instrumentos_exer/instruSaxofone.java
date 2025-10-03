package instrumentos_exer;

public class instruSaxofone extends InstrumentoMusical {
    private String tipo;

    public instruSaxofone(String nome, String material, String tipo) {
        super(nome, material);
        this.tipo = tipo;
    }

    @Override
    public void tocar() {
        System.out.println("Tocando jazz suave no " + nome + " do tipo " + tipo + "...");
        System.out.println(" Melodia envolvente do saxofone.");
    }

    @Override
    public void afinar() {
        super.afinar();
        System.out.println("Afinando o saxofone: " + nome + " do tipo " + tipo + "...");
    }

    @Override
    public void mostrarInformacoes() {
        super.mostrarInformacoes();
        System.out.println("Tipo de Saxofone: " + tipo);
    }

    public String getTipo() {
        return tipo;
    }
    
}