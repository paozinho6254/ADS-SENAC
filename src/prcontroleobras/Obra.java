package prcontroleobras;

import java.util.ArrayList;
 
public class Obra {

  private int codigo;

  private String titulo;

  private String Autor;

//agregar pareceres

  private ArrayList<Parecer> lista =

          new ArrayList<Parecer>();
 
    public Obra() {

    }

  public Obra(int codigo, String titulo, String Autor) {

        this.codigo = codigo;

        this.titulo = titulo;

        this.Autor = Autor;

    }
 
   @Override  

  public String toString(){

     String s = "----------Obras-------------------\n"+

                "Autor: " + getAutor() +

                "\nTítulo: " + getTitulo() +

                "\n---------Pareceres--------------";

     for (Parecer p: lista){

         s += p.toString() + "\n";

     }

    return s;

    }
 
    public int getCodigo() {

        return codigo;

    }
 
    public void setCodigo(int codigo) {

        this.codigo = codigo;

    }

    public String getTitulo() {

        return titulo;

    }
 
    public void setTitulo(String titulo) {

        this.titulo = titulo;

    }
 
    public String getAutor() {

        return Autor;

    }
 
    public void setAutor(String Autor) {

        this.Autor = Autor;

    }
 
    public ArrayList<Parecer> getLista() {

        return lista;

    }
 
    public void setLista(ArrayList<Parecer> lista) {

        this.lista = lista;

    }

    public void setItemLista(Parecer parecer){

        this.lista.add(parecer);

    }

}