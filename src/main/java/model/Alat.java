package model;
import java.util.*; import java.time.*; import java.time.temporal.ChronoUnit;
public abstract class Alat {
  private String kode,nama; private int stok;
  public Alat(){}
  public Alat(String kode,String nama,int stok){setKode(kode);setNama(nama);setStok(stok);}
  public String getKode(){return kode;} public String getNama(){return nama;} public int getStok(){return stok;}
  public void setKode(String v){kode=Cek.isi(v,"Kode");} public void setNama(String v){nama=Cek.isi(v,"Nama");}
  public void setStok(int v){ if(v<0) throw new IllegalArgumentException("Stok tidak boleh negatif"); stok=v;}
  public abstract int hitungDenda(int hari,int jumlah); public abstract String getJenis();
  @Override public String toString(){return kode+" - "+nama;}
}
