import java.util.ArrayList;

public class RegistroDisquera {

    private static RegistroDisquera instance;
     ArrayList<String> artistasNombres;

    private RegistroDisquera(){
        artistasNombres = new ArrayList<>();

    }
    public static RegistroDisquera getInstance(){
        if(instance == null){
            instance = new RegistroDisquera();
        }
        return instance;
    }
    public void RegistrarArtistas(String artistasNombres){
        this.artistasNombres.add(artistasNombres);
    }
    public void mostrarArtistas(){
        if(artistasNombres.isEmpty()){
            System.out.println("Artistas no registrado");
        } else {
            for (String artistasNombre : artistasNombres) {
                System.out.println(artistasNombre);
            }
        }
    }
}
