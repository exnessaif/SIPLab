package dao;
import java.sql.*; import java.time.LocalDate; import java.util.*; import model.*;
public class PeminjamanDao {
  static Object[] baris(ResultSet r) throws SQLException { Object[] o=new Object[r.getMetaData().getColumnCount()]; for(int i=0;i<o.length;i++)o[i]=r.getObject(i+1); return o; }
  public int simpan(Connection c,Peminjaman p) throws SQLException {
    int no;
    try(PreparedStatement s=Db.siap(c,"INSERT INTO peminjaman(tanggal,anggota_id,petugas_id,status) VALUES(?,?,?,'DIPINJAM')",p.getTanggal(),p.getAnggota().getId(),p.getPetugas().getId())){
      s.executeUpdate(); try(ResultSet r=s.getGeneratedKeys()){r.next();no=r.getInt(1);} }
    for(DetailPeminjaman d:p.getDetail()) Db.ubah(c,"INSERT INTO detail_peminjaman(no,kode_alat,jumlah) VALUES(?,?,?)",no,d.getAlat().getKode(),d.getJumlah());
    return no; }
  public int unitAktif(Connection c,String id) throws SQLException { return Db.daftar(c,r->r.getInt(1),"SELECT COALESCE(SUM(d.jumlah),0) FROM peminjaman p JOIN detail_peminjaman d ON d.no=p.no WHERE p.anggota_id=? AND p.status='DIPINJAM'",id).get(0); }
  public Peminjaman muat(Connection c,int no) throws SQLException {
    var h=Db.daftar(c,r->new Peminjaman(r.getDate("tanggal").toLocalDate(),AnggotaDao.baca(r),new Petugas(r.getInt("petugas_id"),null,null,r.getString("petugas"))),
      "SELECT p.tanggal,p.petugas_id,t.nama petugas,a.* FROM peminjaman p JOIN anggota a ON a.id=p.anggota_id JOIN petugas t ON t.id=p.petugas_id WHERE p.no=?",no);
    if(h.isEmpty()) throw new IllegalArgumentException("Transaksi tidak ditemukan");
    Peminjaman p=h.get(0);
    Db.daftar(c,r->{p.tambahDetail(AlatDao.baca(r),r.getInt("jumlah"));return 0;},"SELECT a.*,d.jumlah FROM detail_peminjaman d JOIN alat a ON a.kode=d.kode_alat WHERE d.no=?",no);
    return p; }
  public List<Object[]> semua() throws SQLException { return Db.daftar(PeminjamanDao::baris,"SELECT p.no,p.tanggal,a.nama,p.status,SUM(d.denda) FROM peminjaman p JOIN anggota a ON a.id=p.anggota_id JOIN detail_peminjaman d ON d.no=p.no GROUP BY p.no,p.tanggal,a.nama,p.status ORDER BY p.no DESC"); }
  public List<Object[]> rekap(LocalDate a,LocalDate b) throws SQLException { return Db.daftar(PeminjamanDao::baris,"SELECT a.id,a.nama,COUNT(DISTINCT p.no),SUM(d.jumlah),SUM(d.denda) FROM peminjaman p JOIN anggota a ON a.id=p.anggota_id JOIN detail_peminjaman d ON d.no=p.no WHERE p.tanggal BETWEEN ? AND ? GROUP BY a.id,a.nama ORDER BY a.nama",a,b); }
}
