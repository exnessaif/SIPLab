package view;
import java.awt.*; import java.sql.SQLException; import java.util.*; import javax.swing.*; import javax.swing.table.DefaultTableModel;
class Ui {
  interface Aksi{void jalan() throws Exception;}
  static void aman(Aksi a){
    try{a.jalan();}
    catch(SQLException e){ pesan(e.getErrorCode()==1062?"Kode/ID sudah dipakai":e.getErrorCode()==1451?"Data masih dipakai transaksi":"Kesalahan database: "+e.getMessage()); }
    catch(NumberFormatException e){pesan("Input angka salah");}
    catch(java.time.DateTimeException e){pesan("Format tanggal: YYYY-MM-DD");}
    catch(Exception e){pesan(e.getMessage());} }
  static void pesan(String s){JOptionPane.showMessageDialog(null,s);}
  static JButton tombol(String s,Aksi a){JButton b=new JButton(s);b.addActionListener(e->aman(a));return b;}
  static JPanel baris(Object... isi){JPanel p=new JPanel(new FlowLayout(FlowLayout.LEFT));for(Object o:isi)p.add(o instanceof Component c?c:new JLabel(o.toString()));return p;}
  static DefaultTableModel model(String... k){return new DefaultTableModel(k,0){public boolean isCellEditable(int r,int c){return false;}};}
  static void isi(DefaultTableModel m,java.util.List<Object[]> d){m.setRowCount(0);d.forEach(m::addRow);}
}
