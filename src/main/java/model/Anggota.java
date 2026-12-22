package model;
import java.util.*; import java.time.*; import java.time.temporal.ChronoUnit;
public abstract class Anggota {
  private String id,nama,noHp;
  public Anggota(){}
  public Anggota(String id,String nama,String noHp){setId(id);setNama(nama);setNoHp(noHp);}
  public String getId(){return id;} public String getNama(){return nama;} public String getNoHp(){return noHp;}
  public void setId(String v){id=Cek.isi(v,"ID");} public void setNama(String v){nama=Cek.isi(v,"Nama");}
  public void setNoHp(String v){ if(!Cek.isi(v,"No HP").matches("\\d{3,15}")) throw new IllegalArgumentException("No HP harus angka"); noHp=v.trim();}
  public abstract int getBatasPinjam(); public abstract int getLamaPinjam();
  public abstract String getJenis(); public abstract String getNomorInduk(); public abstract String getProdiUnit();
  @Override public String toString(){return id+" - "+nama;}
}
