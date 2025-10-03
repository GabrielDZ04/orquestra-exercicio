package instrumentos_exer;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.PrintStream;


public class Orquestra { 

    public static void main(String[] args) {
        try {
            System.setOut(new PrintStream(
                new FileOutputStream(FileDescriptor.out),
                true,
                "UTF-8"
            ));
        } 
        catch (java.io.UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Iniciar a Orquestra");

        InstrumentoMusical[] banda = new InstrumentoMusical[4];

            banda[0] = new instruViolao("Violão Clássico", "Madeira", 6);

            banda[1] = new instruPiano("Piano de Cauda", "Madeira e Metal", 88);

            banda[2] = new instruBateria("Bateria Acústica", "Metal e Madeira", 5);

            banda[3] = new instruSaxofone("Saxofone Alto", "Latão", "Alto");
        

           Orquestra em = new Orquestra();
              em.apresentar(banda);
    }

    public void apresentar(InstrumentoMusical[] banda) {

        System.out.println("== A ORQUESTRA VAI COMEÇAR! == \n");

        System.out.println("== AFINAÇÃO DOS INSTRUMENTOS == \n");
        for (InstrumentoMusical instrumento : banda) {
            instrumento.afinar();
        }
        System.out.println();

        System.out.println("== INFORMAÇÕES COMEÇARAM A TOCAR == \n");
        for (InstrumentoMusical instrumento : banda) {
            instrumento.mostrarInformacoes();
            instrumento.tocar();
        }
        System.out.println();

        System.out.println("----- Mostrando informações dos instrumentos -----");

        for (int i = 0; i < banda.length; i++) {
            System.out.println("Instrumento " + (i + 1) + ":");
            banda[i].mostrarInformacoes();
            System.out.println();
        }



    }
}