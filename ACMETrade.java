import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ACMETrade{
    private String dados;
    private String finalDados[];
    private Federacao fed;
    private Convencao con;
    public ACMETrade(File Fdados) throws FileNotFoundException {
        fed = new Federacao();
        Scanner in = new Scanner(Fdados);
        while (in.hasNext()) {
            dados = dados + in.nextLine();
        }
        finalDados = dados.split("-1");
    }
    public void executar(){

    }
    private void cadastrarPaises(){
        String aux[] = finalDados[1].split("\n");
        for(int i = 0; i<aux.length ;i++){
            if(i % 2 == 0){
                fed.addPais(aux[i], aux[i+1]);
            }

        }
    }
    private void cadastrarAcordos(){
        String aux[] = finalDados[2].split("\n");
        for (int i = 0; i<aux.length;i++) {
            if(i % 5 == 0){
                int codigo = Integer.parseInt(aux[i]);
                String produto = aux[i+1];
                double taxa = Double.parseDouble(aux[i+2]);
                Pais comprador = fed.getPaisbySigla(aux[i+3]);
                Pais vendedor = fed.getPaisbySigla(aux[i+4]);
                Acordo auxx = new Acordo(codigo, produto, taxa, comprador, vendedor);
                con.addAcordo(auxx);    
            }
            
        }

    }
}