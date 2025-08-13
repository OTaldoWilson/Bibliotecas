package LivrariasEFuncionarios.model;

public class Livros {
    
    String nome;
    String capa;
    String autor;
    Bibliotecas local;

    public Livros(String nome, String capa, String autor) {
        this.nome = nome;
        this.capa = capa;
        this.autor = autor;
    }
    
    public boolean Atribuir(Bibliotecas local)
    {
        if (this.local == null)
        {
            this.local = local;
            return true;
        }
        else
            return false;
    }
    
    public void Retirar()
    {
        this.local = null;
    }
    
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCapa() {
        return capa;
    }

    public void setCapa(String capa) {
        this.capa = capa;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public Bibliotecas getLocal() {
        return local;
    }

    public void setLocal(Bibliotecas local) {
        this.local = local;
    }
    
    
    
}
