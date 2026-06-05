package DAO;

import BEAN.Mascota;
import UTIL.DbBean;
import java.sql.ResultSet;
import java.util.Vector;

public class MascotaDAO {
    public MascotaDAO(){
    }
    public Vector<Mascota> listaMascotas(String cad){
        ResultSet resultMasc;
        Vector<Mascota> listMasc;
        listMasc = new Vector<Mascota>();
        DbBean con = new DbBean();
        String sql;
        try{
            sql = "select * from mascota ";
            if(!cad.isEmpty()){
                sql = sql + " where descMascota like '"+ cad +"%'";
            }
            resultMasc = con.resultadoSQL(sql);
            while(resultMasc.next()){
                Mascota masc = new Mascota();
                masc.setId_Mascota(resultMasc.getInt(1));
                masc.setDescMascota(resultMasc.getString(2));
                listMasc.addElement(masc);
            }
        }catch(java.sql.SQLException e){
            e.printStackTrace();
        }
        try{
            con.desconecta();
        }catch(java.sql.SQLException e){
            e.printStackTrace();
        }
        return listMasc;
    }
    public void insertaMascota(Mascota masc){
        DbBean con = new DbBean();
        String sql;
        try{
            sql = "insert into mascota values (";
            sql += ""+ masc.getId_Mascota() +", '"+ masc.getDescMascota() +"')";
            con.ejecutaSQL(sql);
        }catch(java.sql.SQLException e){
            e.printStackTrace();
        }
        try{
            con.desconecta();
        }catch(java.sql.SQLException e){
            e.printStackTrace();
        }
    }
    public void actualizaMascota(Mascota masc){
        DbBean con = new DbBean();
        String sql;
        try{
            sql = "update mascota set descMascota = '"+ masc.getDescMascota() +"' ";
            sql = sql + " where id_mascota = "+ masc.getId_Mascota() +"";
            con.ejecutaSQL(sql);
        }catch(java.sql.SQLException e){
            e.printStackTrace();
        }
        try{
            con.desconecta();
        }catch(java.sql.SQLException e){
            e.printStackTrace();
        }
    }
    public void eliminaMascota(){
        //delete
    }
}
