package dao;
import java.sql.*; import java.util.*; import model.*;
public class AlatDao implements Dao<Alat> {
  static Alat baca(ResultSet r) throws SQLException {
    String k=r.getString("kode"),n=r.getString("nama"); int s=r.getInt("stok");
    return r.getString("jenis").equals("Elektronik")?new AlatElektronik(k,n,s):new AlatNonElektronik(k,n,s); }
  public void simpan(Alat a) throws SQLException { if(a.getStok()<0) throw new IllegalArgumentException("Stok tidak boleh negatif"); Db.ubah("INSERT INTO alat VALUES(?,?,?,?)",a.getKode(),a.getJenis(),a.getNama(),a.getStok()); }
  public void ubah(Alat a) throws SQLException { if(a.getStok()<0) throw new IllegalArgumentException("Stok tidak boleh negatif"); if(Db.ubah("UPDATE alat SET jenis=?,nama=?,stok=? WHERE kode=?",a.getJenis(),a.getNama(),a.getStok(),a.getKode())==0) throw new IllegalArgumentException("Kode tidak ditemukan"); }
  public void hapus(String k) throws SQLException { Db.ubah("DELETE FROM alat WHERE kode=?",k); }
  public List<Alat> cariSemua() throws SQLException { return cari(""); }
  public List<Alat> cari(String k) throws SQLException { return cari(k,"%"); }
  public List<Alat> cari(String k,String j) throws SQLException { return Db.daftar(AlatDao::baca,"SELECT * FROM alat WHERE (kode LIKE ? OR nama LIKE ?) AND jenis LIKE ?","%"+k+"%","%"+k+"%",j); }
}
