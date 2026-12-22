package dao;
import java.sql.*; import java.util.*; import util.Koneksi;
public class Db {
  public interface Map<T>{T baca(ResultSet r) throws SQLException;}
  static PreparedStatement siap(Connection c,String sql,Object... p) throws SQLException {
    PreparedStatement s=c.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS);
    for(int i=0;i<p.length;i++)s.setObject(i+1,p[i]); return s; }
  public static int ubah(Connection c,String sql,Object... p) throws SQLException { try(PreparedStatement s=siap(c,sql,p)){return s.executeUpdate();} }
  public static int ubah(String sql,Object... p) throws SQLException { try(Connection c=Koneksi.buka()){return ubah(c,sql,p);} }
  public static <T> List<T> daftar(Connection c,Map<T> m,String sql,Object... p) throws SQLException {
    try(PreparedStatement s=siap(c,sql,p);ResultSet r=s.executeQuery()){ List<T> l=new ArrayList<>(); while(r.next())l.add(m.baca(r)); return l; } }
  public static <T> List<T> daftar(Map<T> m,String sql,Object... p) throws SQLException { try(Connection c=Koneksi.buka()){return daftar(c,m,sql,p);} }
}
