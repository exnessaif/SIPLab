package model;
import java.util.*; import java.time.*; import java.time.temporal.ChronoUnit;
public class DetailPeminjaman {
  private Alat alat; private int jumlah,denda; private LocalDate tglKembali;
  public DetailPeminjaman(){}
  public DetailPeminjaman(Alat a,int j){ if(j<1) throw new IllegalArgumentException("Jumlah minimal 1"); alat=a; jumlah=j; }
  public Alat getAlat(){return alat;} public int getJumlah(){return jumlah;} public int getDenda(){return denda;}
  public void kembalikan(LocalDate tgl,LocalDate jatuhTempo){ tglKembali=tgl; denda=alat.hitungDenda((int)Math.max(0,ChronoUnit.DAYS.between(jatuhTempo,tgl)),jumlah); }
}
