
public class Principal {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       
        
        Colecao<Livro> colecaoLivros = new Colecao<>();
        Colecao<CD> colecaoCD = new Colecao<>();
        Colecao<Filmes> colecaoFilme = new Colecao<>();
        
        
        
        Catalago<String,Livro> catalagoLivros = new Catalago<>();
        Catalago<String,CD> catalagoCD = new Catalago<>();
        Catalago<String,Filmes>catalagoFilme = new Catalago<>();
        
        
        Livro l1 = new Livro("Câmera Secreta","J.K Rowling");
        Livro l2 = new Livro("1984","George Orwell");
        Livro l3 = new Livro("Capitães de Areia","Jorge Amado");
        
        
        CD cd1 = new CD("Born to die","Lana del Rey");
        CD cd2 = new CD("Fear of the Dark","Iron Maiden");
        CD cd3 = new CD("Geraes","Milton Nascimento");
        
        
        Filmes f1 = new Filmes("Interestelar","Christopher Nolan");
        Filmes f2 = new Filmes("O poderso chefão","Francis Ford Coppola");
        Filmes f3 = new Filmes("Matrix","Washowski");
        
        
        colecaoLivros.adicionarItem(l1);
        colecaoLivros.adicionarItem(l2);
        colecaoLivros.adicionarItem(l3);
        
        catalagoLivros.cadastrarItem("L1", l1);
        catalagoLivros.cadastrarItem("L2", l2);
        catalagoLivros.cadastrarItem("L3", l3);
        
        colecaoCD.adicionarItem(cd1);
        colecaoCD.adicionarItem(cd2);
        colecaoCD.adicionarItem(cd3);
        
        catalagoCD.cadastrarItem("C1", cd1);
        catalagoCD.cadastrarItem("C2", cd2);
        catalagoCD.cadastrarItem("C3", cd3);
        
        colecaoFilme.adicionarItem(f1);
        colecaoFilme.adicionarItem(f2);
        colecaoFilme.adicionarItem(f3);
        
        
        catalagoFilme.cadastrarItem("F1", f1);
        catalagoFilme.cadastrarItem("F2", f2);
        catalagoFilme.cadastrarItem("F3", f3);
        
        
        System.out.println("Catálago de Livros");
        for(Livro livro : catalagoLivros.listarTodos()){
                System.out.println(livro);
        }
    }
        
}
