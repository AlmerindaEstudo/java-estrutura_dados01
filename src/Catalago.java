
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;


public class Catalago<K,V> {
 
    
 private Map<K,V> itens;

    public Catalago() {
        this.itens = new HashMap<>();
    }

   public void cadastrarItem(K chave,V item) {
   
   itens.put(chave, item);
   } 
   
   public void removeItem(K chave){
   
   itens.remove(chave);
   }
   
   public V buscarItem(K chave){
   
   return itens.get(chave);
   
   }
   
   public Collection <V> listarTodos(){
   
   return itens.values();
   
   }
   
   public int quantidadeItens(){
   
   return itens.size();
   
   }
}
