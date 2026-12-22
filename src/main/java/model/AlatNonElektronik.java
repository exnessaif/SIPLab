package model;
import java.util.*; import java.time.*; import java.time.temporal.ChronoUnit;
public class AlatNonElektronik extends Alat {
  public AlatNonElektronik(){}
  public AlatNonElektronik(String k,String n,int s){super(k,n,s);}
  @Override public int hitungDenda(int hari,int jumlah){return hari*jumlah*2000;}
  @Override public String getJenis(){return "NonElektronik";}
}
