package view;
import dao.Dao; import java.awt.*; import java.util.function.Function; import javax.swing.*;
class CrudPanel<T> extends JPanel {
  CrudPanel(Dao<T> dao,String[] kolom,String[] jenis,Function<String[],T> buat,Function<T,Object[]> baris){
    super(new BorderLayout());
    var m=Ui.model(kolom); JTable t=new JTable(m);
    JComboBox<String> cb=new JComboBox<>(jenis); JTextField[] f=new JTextField[kolom.length];
    JPanel form=new JPanel(new GridLayout(0,2,4,4));
    for(int i=0;i<kolom.length;i++){ f[i]=new JTextField(); form.add(new JLabel(kolom[i])); form.add(i==1?cb:f[i]); }
    JTextField cari=new JTextField(15);
    JComboBox<String> filter=new JComboBox<>(); filter.addItem("Semua"); for(String j:jenis)filter.addItem(j);
    Ui.Aksi muat=()->{ m.setRowCount(0); String j=(String)filter.getSelectedItem();
      for(T o:j.equals("Semua")?dao.cari(cari.getText()):dao.cari(cari.getText(),j)) m.addRow(baris.apply(o)); };
    Function<Void,T> ambil=v->{ String[] x=new String[kolom.length]; for(int i=0;i<x.length;i++)x[i]=f[i].getText().trim(); x[1]=(String)cb.getSelectedItem();
      for(String s:x) if(s.isEmpty()) throw new IllegalArgumentException("Semua kolom wajib diisi");
      return buat.apply(x); };
    t.getSelectionModel().addListSelectionListener(e->{int r=t.getSelectedRow(); if(r<0)return; for(int i=0;i<kolom.length;i++)f[i].setText(String.valueOf(m.getValueAt(r,i))); cb.setSelectedItem(m.getValueAt(r,1));});
    JPanel atas=new JPanel(new BorderLayout()); atas.add(form);
    atas.add(Ui.baris(
      Ui.tombol("Simpan",()->{dao.simpan(ambil.apply(null));muat.jalan();}),
      Ui.tombol("Ubah",()->{dao.ubah(ambil.apply(null));muat.jalan();}),
      Ui.tombol("Hapus",()->{ if(f[0].getText().isBlank()) throw new IllegalArgumentException("Pilih data dulu");
        if(JOptionPane.showConfirmDialog(this,"Hapus data?","Konfirmasi",JOptionPane.YES_NO_OPTION)==0){dao.hapus(f[0].getText());muat.jalan();} }),
      "Cari:",cari,filter,Ui.tombol("Cari",muat)),BorderLayout.SOUTH);
    add(atas,BorderLayout.NORTH); add(new JScrollPane(t)); Ui.aman(muat);
  }
}