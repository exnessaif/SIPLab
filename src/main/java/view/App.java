package view;
import dao.*; import java.awt.*; import java.time.LocalDate; import javax.swing.*; import model.*;
public class App {
  public static void login(){
    JTextField u=new JTextField(); JPasswordField p=new JPasswordField();
    while(JOptionPane.showConfirmDialog(null,new Object[]{"Username",u,"Password",p},"Login SIPLab",JOptionPane.OK_CANCEL_OPTION)==0){
      try{ var l=Db.daftar(r->new Petugas(r.getInt(1),r.getString(2),r.getString(3),r.getString(4)),"SELECT id,username,password,nama FROM petugas WHERE username=? AND password=?",u.getText(),new String(p.getPassword()));
        if(!l.isEmpty()){menu(l.get(0));return;} Ui.pesan("Username atau password salah"); }
      catch(java.sql.SQLException e){Ui.pesan("MySQL tidak terhubung. Cek server dan db.properties.\n"+e.getMessage());} } }
  static void menu(Petugas petugas){
    JFrame f=new JFrame("SIPLab - "+petugas.getNama()); JTabbedPane t=new JTabbedPane();
    t.add("Anggota",new CrudPanel<Anggota>(new AnggotaDao(),new String[]{"ID","Jenis","Nama","No HP","NIM/NIDN","Prodi/Unit"},new String[]{"Mahasiswa","Dosen"},
      x->x[1].equals("Dosen")?new Dosen(x[0],x[2],x[3],x[4],x[5]):new Mahasiswa(x[0],x[2],x[3],x[4],x[5]),
      a->new Object[]{a.getId(),a.getJenis(),a.getNama(),a.getNoHp(),a.getNomorInduk(),a.getProdiUnit()}));
    t.add("Alat",new CrudPanel<Alat>(new AlatDao(),new String[]{"Kode","Jenis","Nama","Stok"},new String[]{"Elektronik","NonElektronik"},
      x->x[1].equals("Elektronik")?new AlatElektronik(x[0],x[2],Integer.parseInt(x[3])):new AlatNonElektronik(x[0],x[2],Integer.parseInt(x[3])),
      a->new Object[]{a.getKode(),a.getJenis(),a.getNama(),a.getStok()}));
    t.add("Peminjaman",new TransaksiPanel(petugas));
    var m=Ui.model("ID","Anggota","Jml Transaksi","Total Unit","Total Denda"); JTable tb=new JTable(m);
    JTextField a=new JTextField(LocalDate.now().withDayOfMonth(1).toString(),9),b=new JTextField(LocalDate.now().toString(),9);
    JPanel lap=new JPanel(new BorderLayout());
    lap.add(Ui.baris("Dari",a,"Sampai",b,Ui.tombol("Tampilkan",()->Ui.isi(m,new PeminjamanDao().rekap(LocalDate.parse(a.getText()),LocalDate.parse(b.getText())))),
      Ui.tombol("Cetak",()->tb.print(JTable.PrintMode.FIT_WIDTH,new java.text.MessageFormat("Rekap "+a.getText()+" s.d. "+b.getText()),null))),BorderLayout.NORTH);
    lap.add(new JScrollPane(tb)); t.add("Laporan",lap);
    f.add(t); f.setSize(900,600); f.setLocationRelativeTo(null); f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); f.setVisible(true); }
}
