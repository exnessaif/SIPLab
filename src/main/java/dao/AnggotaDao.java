package dao;
import java.sql.*; import java.util.*; import model.*;
public class AnggotaDao implements Dao<Anggota> {
  static Anggota baca(ResultSet r) throws SQLException {
    String i=r.getString("id"),n=r.getString("nama"),h=r.getString("no_hp"),x=r.getString("nomor_induk"),u=r.getString("prodi_unit");
    return r.getString("jenis").equals("Dosen")?new Dosen(i,n,h,x,u):new Mahasiswa(i,n,h,x,u); }
  public void simpan(Anggota a) throws SQLException { Db.ubah("INSERT INTO anggota VALUES(?,?,?,?,?,?)",a.getId(),a.getJenis(),a.getNama(),a.getNoHp(),a.getNomorInduk(),a.getProdiUnit()); }
  public void ubah(Anggota a) throws SQLException { if(Db.ubah("UPDATE anggota SET jenis=?,nama=?,no_hp=?,nomor_induk=?,prodi_unit=? WHERE id=?",a.getJenis(),a.getNama(),a.getNoHp(),a.getNomorInduk(),a.getProdiUnit(),a.getId())==0) throw new IllegalArgumentException("ID tidak ditemukan"); }
  public void hapus(String id) throws SQLException { Db.ubah("DELETE FROM anggota WHERE id=?",id); }
  public List<Anggota> cariSemua() throws SQLException { return cari(""); }
  public List<Anggota> cari(String k) throws SQLException { return cari(k,"%"); }
  public List<Anggota> cari(String k,String j) throws SQLException { return Db.daftar(AnggotaDao::baca,"SELECT * FROM anggota WHERE (id LIKE ? OR nama LIKE ?) AND jenis LIKE ?","%"+k+"%","%"+k+"%",j); }
}
