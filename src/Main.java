public class Main {
    public static void main(String[] args) {

        RegistroDisquera departamentoMarketing = RegistroDisquera.getInstance();


        RegistroDisquera departamentoProduccion = RegistroDisquera.getInstance();

        departamentoMarketing.registrarArtista("Dua Lipa");
        departamentoMarketing.registrarArtista("The Weeknd");

        departamentoProduccion.registrarArtista("Rosalía");

        System.out.println("Catálogo Global de Artistas");
        departamentoProduccion.mostrarArtistas();

        System.out.println(" Verificación de Memoria (Singleton)");
        System.out.print("¿departamentoMarketing y departamentoProduccion son la misma instancia?: ");
        System.out.println(departamentoMarketing == departamentoProduccion);
    }
}
