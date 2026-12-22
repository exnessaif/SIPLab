package model;
import java.util.*; import java.time.*; import java.time.temporal.ChronoUnit;
public class AlatElektronik extends Alat {
  public AlatElektronik(){}
  public AlatElektronik(String k,String n,int s){super(k,n,s);}
  @Override public int hitungDenda(int hari,int jumlah){return hari*jumlah*5000;}
  @Override public String getJenis(){return "Elektronik";}
}
