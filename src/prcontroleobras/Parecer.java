package prcontroleobras;

import java.text.SimpleDateFormat;
import java.util.Date;
 
public class Parecer {
   private int codigo;
   private String parecerista;
   private Date dt;
   private Date hr;
   private String conteudo;
 
    public Parecer() {
    }
   public Parecer(int codigo, String parecerista, 
            String conteudo, Date dt, Date hr) {
        this.codigo = codigo;
        this.parecerista = parecerista;
        this.conteudo = conteudo;
        this.dt = dt;
        this.hr = hr;
    } 
   @Override
   public String toString(){
       SimpleDateFormat df = 
       new SimpleDateFormat("dd/MM/yyyy");
 
       SimpleDateFormat hf = 
       new SimpleDateFormat("HH:mm:ss");
       return "\nParecerista: " + 
              getParecerista() + 
              "\nData: " + df.format(getDt()) +
              "\nHora: " + hf.format(getHr()) +
              "\nConteúdo: " + 
               getConteudo();
   }
 
    public int getCodigo() {
        return codigo;
    }
 
    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

   public String getParecerista() {
        return parecerista;
    }
 
    public void setParecerista(String parecerista) {
        this.parecerista = parecerista;
    }
 
    public Date getDt() {
        return dt;
    }
 
    public void setDt(Date dt) {
        this.dt = dt;
    }
 
    public Date getHr() {
        return hr;
    }
 
    public void setHr(Date hr) {
        this.hr = hr;
    }
 
    public String getConteudo() {
        return conteudo;
    }
 
    public void setConteudo(String conteudo) {
        this.conteudo = conteudo;
    }

}