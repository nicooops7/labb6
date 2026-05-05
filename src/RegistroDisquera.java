import java.util.ArrayList;
import java.util.List;

public class RegistroDisquera {


    private static RegistroDisquera instancia;

    private List<String> artistas;

    private RegistroDisquera() {
        this.artistas = new ArrayList<>();
    }

    public static RegistroDisquera getInstance() {
        if (instancia == null) {
            instancia = new RegistroDisquera();
        }
        return instancia;
    }

    public void registrarArtista(String nombre) {
        this.artistas.add(nombre);
    }

    public void mostrarArtistas() {
        for (String artista : artistas) {
            System.out.println("- " + artista);
        }
    }
}