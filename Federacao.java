import java.util.LinkedList;
import java.util.List;
public class Federacao{
    private List<Pais> paises;
    public Federacao() {
        paises = new LinkedList();
    }
    public void addPais(String sigla, String nome){
        Pais aux = new Pais(sigla, nome);
        if(!(paises.contains(aux))){
            paises.add(aux);
        }
    }
    public Pais getPaisbySigla(String sigla){
        for (Pais pais : paises) {
            if(pais.getSigla().equals(sigla)){
                return pais;
            }
            
        }
        return null;
    }
    
}