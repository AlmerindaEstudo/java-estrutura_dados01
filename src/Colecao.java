
import java.util.ArrayList;
import java.util.List;


public class Colecao<T> {
    
    private List<T> itens;

    public Colecao() {
        this.itens = new ArrayList<>();
    }
    
    public void adicionarItem(T item){
    
    itens.add(item);
    
    }
    public void removerItem(int indice){
    
    if(indice>=0 && indice<itens.size()){
    
    itens.remove(indice);
    }
    else{
    
    System.out.print("índice inválido");
    
    }
    }
    
    public List<T> listarItens(){
    
    return itens;
    }
    
    public int contarItens(){
    
    return itens.size();
    }
    
    public T obterItens(int indice){
    
    if(indice>=0 && indice<itens.size()){
    
      return itens.get(indice);
    }
    System.out.print("Índice inválido");
    return null;
    }
    
    
    
}
