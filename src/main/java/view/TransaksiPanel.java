package view;
import dao.*; import java.awt.*; import java.time.LocalDate; import javax.swing.*; import model.*; import service.PeminjamanService;
class TransaksiPanel extends JPanel {
  private Peminjaman draf;
  TransaksiPanel(Petugas petugas){
    super(new GridLayout(2,1));
    var service=new PeminjamanService(); var dao=new PeminjamanDao();
    var ag=new JComboBox<Anggota>(); var al=new JComboBox<Alat>();
    var tgl=new JTextField(LocalDate.now().toString(),9); var jml=new JTextField("1",3); var kembali=new JTextField(LocalDate.now().toString(),9);
    var item=Ui.model("Alat","Jumlah"); var list=Ui.model("No","Tanggal","Anggota","Status","Denda"); JTable t=new JTable(list);
    Ui.Aksi muat=()->{ ag.removeAllItems(); al.removeAllItems(); for(var a:new AnggotaDao().cariSemua())ag.addItem(a); for(var a:new AlatDao().cariSemua())al.addItem(a); Ui.isi(list,dao.semua()); };
    Runnable reset=()->{draf=null;item.setRowCount(0);};
    java.util.function.IntSupplier pilih=()->{ if(t.getSelectedRow()<0) throw new IllegalArgumentException("Pilih transaksi dulu"); return ((Number)list.getValueAt(t.getSelectedRow(),0)).intValue(); };
    JPanel atas=new JPanel(new BorderLayout());
    atas.add(Ui.baris("Anggota",ag,"Tanggal",tgl,"Alat",al,"Jumlah",jml),BorderLayout.NORTH);
    atas.add(new JScrollPane(new JTable(item)));
    atas.add(Ui.baris(
      Ui.tombol("Tambah Alat",()->{ Anggota a=(Anggota)ag.getSelectedItem();
        if(draf==null||!draf.getAnggota().getId().equals(a.getId())){reset.run();draf=new Peminjaman(LocalDate.parse(tgl.getText()),a,petugas);}
        Alat x=(Alat)al.getSelectedItem(); int n=Integer.parseInt(jml.getText()); draf.tambahDetail(x,n); item.addRow(new Object[]{x,n}); }),
      Ui.tombol("Simpan Pinjam",()->{ if(draf==null) throw new IllegalArgumentException("Tambahkan alat dulu");
        Peminjaman p=new Peminjaman(LocalDate.parse(tgl.getText()),(Anggota)ag.getSelectedItem(),petugas);
        for(var d:draf.getDetail())p.tambahDetail(d.getAlat(),d.getJumlah());
        Ui.pesan("Tersimpan, No "+service.pinjam(p)); reset.run(); muat.jalan(); }),
      Ui.tombol("Batal",reset::run),Ui.tombol("Muat Ulang",()->{reset.run();muat.jalan();})),BorderLayout.SOUTH);
    JPanel bawah=new JPanel(new BorderLayout()); bawah.add(new JScrollPane(t));
    bawah.add(Ui.baris("Tgl kembali",kembali,
      Ui.tombol("Kembalikan",()->{ Ui.pesan("Total denda: Rp"+service.kembali(pilih.getAsInt(),LocalDate.parse(kembali.getText()))); muat.jalan(); }),
      Ui.tombol("Bukti",()->{ JTextArea x=new JTextArea(service.bukti(pilih.getAsInt()),15,45); x.setEditable(false);
        if(JOptionPane.showOptionDialog(this,new JScrollPane(x),"Preview",0,-1,null,new String[]{"Cetak","Tutup"},"Tutup")==0) x.print(); })),BorderLayout.SOUTH);
    add(atas); add(bawah); Ui.aman(muat);
  }
}
