package dao;
import java.sql.SQLException; import java.util.List;
public interface Dao<T> {
  void simpan(T o) throws SQLException; void ubah(T o) throws SQLException; void hapus(String id) throws SQLException;
  List<T> cariSemua() throws SQLException; List<T> cari(String kata) throws SQLException; List<T> cari(String kata,String jenis) throws SQLException;
}
