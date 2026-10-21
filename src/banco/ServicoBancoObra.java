package banco;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import prcontroleobras.Obra;

public class ServicoBancoObra {
private ServicoConexao conexao = new ServicoConexao();
public int insert(Obra obra)throws SQLException{
    PreparedStatement pst = conexao.getConexao().prepareStatement("insert into obra(codigo, titulo, autor)" + "values (0,?,?)");
    //inserir o título (o indice começa no 1)
    pst.setString(1, obra.getTitulo());
    //inserir o autor
    pst.setString(2, obra.getAutor());
    //usar sempre pra inserir ou modificar dado na tabela
    pst.executeUpdate();
    pst.close();
    conexao.close();
    return this.getCodigoBancoObra();
}
public void update(Obra obra)throws SQLException{
    PreparedStatement pst = conexao.getConexao().prepareStatement("update obra set titulo = ?, autor = ?" + "where (codigo = ?)");
    pst.setString(1, obra.getTitulo());
    pst.setString(2, obra.getAutor());
    pst.setInt(3, obra.getCodigo());
    pst.executeUpdate();
    pst.close();
    conexao.close();
}
public void delete(int codigo)throws SQLException{
  PreparedStatement pst = conexao.getConexao().prepareStatement("delete from obra " + "where (codigo = ?)");
    pst.setInt(1, codigo);
    pst.executeUpdate();
    pst.close();
    conexao.close();  
}
public int getCodigoBancoObra()throws SQLException{   
    int codigo = 0;
    String sql = "select max(codigo) codigo from obra";

    try (PreparedStatement pstmt = conexao.getConexao().prepareStatement(sql)) {

        // Executa a query e obtém os resultados
        try (ResultSet rs = pstmt.executeQuery()) {
           while (rs.next()) {
               codigo = rs.getInt("codigo");                    
           }
       }

       } catch (Exception e) {
           e.printStackTrace();
       }
    System.out.println("código = " + codigo);
    return codigo;
}
/* public ArrayList<Obra> getAll()throws SQLException{
    /*Statement st =
    conexao.getConexao().createStatement();
    ResultSet rs = st.executeQuery("select * from obra");
    ArrayList<Obra> lista = new ArrayList<Obra>();
    int i=0;
    while (rs.next()){
        lista.add(new Obra(rs.getInt("codigo"),
          rs.getString("titulo"), 
          rs.getString("autor")));
        //buscar pareceres da obra
        ResultSet rp = st.executeQuery
       ("select * from pareceres where codobra = " +
               rs.getInt("codigo"));
        while (rp.next()){
           lista.get(i).setItemLista
           (new Parecer
           (rp.getInt("codigo"), 
            rp.getString("parecerista"),
            rp.getString("parecer"), 
            rp.getDate("data"),
            rp.getTime("hora"))); 
        }//laço parecer
       rp.close();
       i++;
    }//laço obra 
    rs.close();
    st.close();
    conexao.close();
    return lista;
}*/
}