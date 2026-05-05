public class Main {
    public static void main(String[] args) {
        RegistroDisquera departamentoMarketing= RegistroDisquera.getInstance();
        RegistroDisquera departamentoProduccion= RegistroDisquera.getInstance();
        departamentoMarketing.RegistrarArtistas("Dua Lipa");
        departamentoProduccion.RegistrarArtistas("The Weeknd");
        departamentoProduccion.RegistrarArtistas("Rosalia");
        departamentoMarketing.mostrarArtistas();
        System.out.println(departamentoProduccion==departamentoMarketing);

    }
}
