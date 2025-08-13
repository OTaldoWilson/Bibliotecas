package LivrariasEFuncionarios.model;

public class Bibliotecas {
    
    private String nome;
    private Livros[] Estante = new Livros[5];
    
    public Bibliotecas(String nome)
    {
        this.nome = nome;
    }
    
    public void Quantidade()
    {
        int l = Estante.length;
        int qnt = 0;
        
        for (int i=0; i< l;i++)
        {
            if (Estante[i] != null)
                qnt++;
        }
        
        System.out.println(qnt);
    }
    
    boolean temEspaco()//Livros[] est
    {
        
        int l = Estante.length;
        int qnt = 0;
        
        for (int i=0; i< l;i++)
        {
            if (Estante[i] != null)
                qnt++;
        }
        
        return !(qnt >= Estante.length);
    }
    
    public void InserirLivroExistente(Livros livro)
    {
        
        if (temEspaco())
        {
            
            if (livro.Atribuir(this))
            {
                int l = Estante.length;
                int indice = 0;

                for (int i=0; i< l;i++)
                {
                    if (Estante[i] == null)
                    {
                        indice=i;
                        break;
                    }

                }

                Estante[indice] = livro;

                System.out.println(livro.getNome() + " Adicionado com sucesso!");
            }
            else
                System.out.println(livro.getNome() + " Ja esta em uma biblioteca!");
            
        }
        else
            System.out.println("Sem espaco!");
        
    }
    
    public void InserirNovoLivro(String nome, String capa, String autor)
    {
        
        if (temEspaco())
        {
            
            Livros livro = new Livros(nome,capa,autor);
            
            if (livro.Atribuir(this))
            {
                int l = Estante.length;
                int indice = 0;

                for (int i=0; i< l;i++)
                {
                    if (Estante[i] == null)
                    {
                        indice=i;
                        break;
                    }

                }

                Estante[indice] = livro;

                System.out.println(livro.getNome() + " Adicionado com sucesso!");
            }
            else
                System.out.println(livro.getNome() + " Ja esta em uma biblioteca!");
            
        }
        else
            System.out.println("Sem espaco!");
        
    }
    
    public void RemoverLivro(Livros livro)
    {
        int l = Estante.length;
        int indice = 0;
        boolean warn=true;

        for (int i=0; i< l;i++)
        {
            if (Estante[i] != null && Estante[i] == livro)
            {
                indice=i;
                Estante[indice] = null;
                warn=false;
                livro.Retirar();
                System.out.println(livro.getNome() + " Removido com sucesso!");
                break;
            }
                
        }
        
        if (warn)
            System.out.println(livro.getNome() + "Nao pode ser removido!");
        
    }
    
}
