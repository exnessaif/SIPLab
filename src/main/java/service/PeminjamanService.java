package service;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;

import dao.Db;
import dao.PeminjamanDao;
import model.DetailPeminjaman;
import model.Peminjaman;
import util.Koneksi;

public class PeminjamanService {
  private final PeminjamanDao dao=new PeminjamanDao();
  private interface Aksi{int jalan(Connection c) throws SQLException;}
  private int transaksi(Aksi a) throws SQLException {
    try(Connection c=Koneksi.buka()){ c.setAutoCommit(false);
      try{int h=a.jalan(c); c.commit(); return h;}
      catch(SQLException|RuntimeException e){c.rollback(); throw e;} } }
  private LocalDate jatuhTempo(Peminjaman p){
    return p.getTanggal().plusDays(p.getAnggota().getLamaPinjam()); }
  private void validasi(Peminjaman p){
    if(p.getDetail().isEmpty()) throw new IllegalArgumentException("Daftar alat masih kosong");
    for(DetailPeminjaman d:p.getDetail()) if(d.getJumlah()<=0) throw new IllegalArgumentException("Jumlah harus lebih dari 0"); }
  public int pinjam(Peminjaman p) throws SQLException {
    validasi(p);
    return transaksi(c->{
      Db.daftar(c,r->0,"SELECT id FROM anggota WHERE id=? FOR UPDATE",p.getAnggota().getId());
      if(dao.unitAktif(c,p.getAnggota().getId())+p.getTotalUnit()>p.getAnggota().getBatasPinjam()) throw new IllegalArgumentException("Melebihi batas pinjam: "+p.getAnggota().getBatasPinjam()+" alat");
      for(DetailPeminjaman d:p.getDetail())
        if(Db.ubah(c,"UPDATE alat SET stok=stok-? WHERE kode=? AND stok>=?",d.getJumlah(),d.getAlat().getKode(),d.getJumlah())==0) throw new IllegalArgumentException("Stok tidak cukup: "+d.getAlat().getNama());
      return dao.simpan(c,p); }); }
  public int kembali(int no,LocalDate tgl) throws SQLException {
    return transaksi(c->{
      if(Db.ubah(c,"UPDATE peminjaman SET status='KEMBALI' WHERE no=? AND status='DIPINJAM'",no)==0) throw new IllegalArgumentException("Sudah dikembalikan");
      Peminjaman p=dao.muat(c,no);
      if(tgl.isBefore(p.getTanggal())) throw new IllegalArgumentException("Tanggal kembali sebelum tanggal pinjam");
      for(DetailPeminjaman d:p.getDetail()){ d.kembalikan(tgl,jatuhTempo(p));
        Db.ubah(c,"UPDATE detail_peminjaman SET tgl_kembali=?,denda=? WHERE no=? AND kode_alat=?",tgl,d.getDenda(),no,d.getAlat().getKode());
        Db.ubah(c,"UPDATE alat SET stok=stok+? WHERE kode=?",d.getJumlah(),d.getAlat().getKode()); }
      return p.getTotalDenda(); }); }
  public String bukti(int no) throws SQLException {
    try(Connection c=Koneksi.buka()){ Peminjaman p=dao.muat(c,no);
      StringBuilder s=new StringBuilder("BUKTI PEMINJAMAN SIPLab\nNo: "+no+"\nTanggal: "+p.getTanggal()+"\nJatuh tempo: "+jatuhTempo(p)+"\nAnggota: "+p.getAnggota()+"\nPetugas: "+p.getPetugas().getNama()+"\n\n");
      for(DetailPeminjaman d:p.getDetail()) s.append(d.getAlat()).append("  x ").append(d.getJumlah()).append('\n');
      return s.toString(); } }
}