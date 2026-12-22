package model;
import java.util.*; import java.time.*; import java.time.temporal.ChronoUnit;
public class Dosen extends Anggota {
  private String nidn,unit;
  public Dosen(){}
  public Dosen(String id,String nama,String hp,String nidn,String unit){ super(id,nama,hp); this.nidn=Cek.isi(nidn,"nidn"); this.unit=Cek.isi(unit,"unit"); }
  @Override public int getBatasPinjam(){return 5;}
  @Override public int getLamaPinjam(){return 7;}
  @Override public String getJenis(){return "Dosen";}
  @Override public String getNomorInduk(){return nidn;}
  @Override public String getProdiUnit(){return unit;}
}
