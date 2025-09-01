import java.util.LinkedList;
import java.util.List;
public class Convencao{
    List<Acordo> acordos;
    public Convencao(Acordo acordo) {
        acordos = new LinkedList();
        acordos.add(acordo);
    }
    public Acordo consultarAcordo(int codigo){
        for (Acordo acordo : acordos) {
            if(acordo.getCodigo()==codigo){
                return acordo;
            }
        }
        return null;
    }
    public Acordo consultarAcordo(String sigla){
        for (Acordo acordo : acordos) {
            if(acordo.getComprador().getSigla().equals(sigla)){
                return acordo;
            }
        }
        return null;
    }
    public void addAcordo(Acordo acordo){
        if(!(acordos.contains(acordo))){
            acordos.add(acordo);
        }else{
            System.out.print("Covenção já cadastrada");
        }

    }
    
    
}