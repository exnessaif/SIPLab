package model;
import java.util.*; import java.time.*; import java.time.temporal.ChronoUnit;
public class Mahasiswa extends Anggota {
  private String nim,prodi;
  public Mahasiswa(){}
  public Mahasiswa(String id,String nama,String hp,String nim,String prodi){ super(id,nama,hp); this.nim=Cek.isi(nim,"nim"); this.prodi=Cek.isi(prodi,"prodi"); }
  @Override public int getBatasPinjam(){return 2;}
  @Override public int getLamaPinjam(){return 3;}
  @Override public String getJenis(){return "Mahasiswa";}
  @Override public String getNomorInduk(){return nim;}
  @Override public String getProdiUnit(){return prodi;}
}
