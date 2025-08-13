package com.mycompany.livrariasefuncionarios;
import LivrariasEFuncionarios.model.*;

public class LivrariasEFuncionarios {

    public static void main(String[] args) {
        
        Bibliotecas Aviaras = new Bibliotecas("Aviaras");
        Bibliotecas Saraiva = new Bibliotecas("Saraiva");
        
        Livros book = new Livros("Pequeno Principe","Capa dura","Antoine de Saint-Exupéry");
        
        Aviaras.Quantidade();
        Saraiva.Quantidade();
        
        System.out.println("#######################################");
        
        Aviaras.InserirNovoLivro("The triple Baka!","Dura","Teto, Miku e Neru");
        
        Aviaras.Quantidade();
        Saraiva.Quantidade();
        
        System.out.println("#######################################");
        
        Aviaras.InserirLivroExistente(book);
        Saraiva.InserirLivroExistente(book);
        
        Aviaras.Quantidade();
        Saraiva.Quantidade();
        
        System.out.println("#######################################");
        
        Aviaras.RemoverLivro(book);
        Saraiva.InserirLivroExistente(book);
        
        Aviaras.Quantidade();
        Saraiva.Quantidade();
        
    }
}
