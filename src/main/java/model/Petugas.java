package model;
import java.util.*; import java.time.*; import java.time.temporal.ChronoUnit;
public class Petugas {
  private int id; private String username,password,nama;
  public Petugas(){}
  public Petugas(int id,String u,String p,String n){this.id=id;username=u;password=p;nama=n;}
  public int getId(){return id;} public String getNama(){return nama;}
}
