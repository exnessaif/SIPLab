package model;
import java.util.*; import java.time.*; import java.time.temporal.ChronoUnit;
public class Cek { public static String isi(String s,String n){ if(s==null||s.isBlank()) throw new IllegalArgumentException(n+" wajib diisi"); return s.trim(); } }
