package model;
import java.util.*; import java.time.*; import java.time.temporal.ChronoUnit;
public class Peminjaman {
  private int no; private LocalDate tanggal; private Anggota anggota; private Petugas petugas; private String status="DIPINJAM";
  private final List<DetailPeminjaman> detail=new ArrayList<>();
  public Peminjaman(){}
  public Peminjaman(LocalDate t,Anggota a,Petugas p){tanggal=t;anggota=a;petugas=p;}
  public void tambahDetail(Alat a,int jumlah){
    for(DetailPeminjaman d:detail) if(d.getAlat().getKode().equals(a.getKode())) throw new IllegalArgumentException("Alat sudah ada di daftar");
    detail.add(new DetailPeminjaman(a,jumlah)); }
  public int getTotalDenda(){return detail.stream().mapToInt(DetailPeminjaman::getDenda).sum();}
  public int getTotalUnit(){return detail.stream().mapToInt(DetailPeminjaman::getJumlah).sum();}
  public LocalDate getTanggal(){return tanggal;} public Anggota getAnggota(){return anggota;} public Petugas getPetugas(){return petugas;}
  public List<DetailPeminjaman> getDetail(){return detail;}
}
