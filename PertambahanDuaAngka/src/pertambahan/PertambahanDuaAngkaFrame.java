package pertambahan;
import javax.swing.*;
import java.awt.event.*;
public class PertambahanDuaAngkaFrame extends javax.swing.JFrame {
    public PertambahanDuaAngkaFrame() { initComponents(); setLocationRelativeTo(null); }
    private void initComponents() {
        jPanel1 = new javax.swing.JPanel();
        jLabelJudul = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        angka1Field = new javax.swing.JTextField();
        angka2Field = new javax.swing.JTextField();
        hasilField = new javax.swing.JTextField();
        btnTambah = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnKeluar = new javax.swing.JButton();
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Aplikasi Pertambahan Dua Angka");
        jLabelJudul.setText("Aplikasi Pertambahan Dua Angka");
        jLabel1.setText("Angka 1"); jLabel2.setText("Angka 2"); jLabel3.setText("Hasil");
        hasilField.setEditable(false);
        btnTambah.setText("Tambah");
        btnTambah.addActionListener(evt->btnTambahActionPerformed(evt));
        btnHapus.setText("Hapus");
        btnHapus.addActionListener(evt->btnHapusActionPerformed(evt));
        btnKeluar.setText("Keluar");
        btnKeluar.addActionListener(evt->System.exit(0));
        javax.swing.GroupLayout layout=new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(layout);
        layout.setAutoCreateGaps(true); layout.setAutoCreateContainerGaps(true);
        layout.setHorizontalGroup(
            layout.createParallelGroup()
            .addComponent(jLabelJudul)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup()
                    .addComponent(jLabel1).addComponent(jLabel2).addComponent(jLabel3))
                .addGroup(layout.createParallelGroup()
                    .addComponent(angka1Field).addComponent(angka2Field).addComponent(hasilField)))
            .addGroup(layout.createSequentialGroup()
                .addComponent(btnTambah).addComponent(btnHapus).addComponent(btnKeluar))
        );
        layout.setVerticalGroup(
            layout.createSequentialGroup()
            .addComponent(jLabelJudul)
            .addGroup(layout.createParallelGroup().addComponent(jLabel1).addComponent(angka1Field))
            .addGroup(layout.createParallelGroup().addComponent(jLabel2).addComponent(angka2Field))
            .addGroup(layout.createParallelGroup().addComponent(jLabel3).addComponent(hasilField))
            .addGroup(layout.createParallelGroup().addComponent(btnTambah).addComponent(btnHapus).addComponent(btnKeluar))
        );
        getContentPane().add(jPanel1); pack();
    }
    private void btnTambahActionPerformed(java.awt.event.ActionEvent evt){
        try{
            double a=Double.parseDouble(angka1Field.getText());
            double b=Double.parseDouble(angka2Field.getText());
            hasilField.setText(String.valueOf(a+b));
        }catch(Exception e){ JOptionPane.showMessageDialog(this,"Input salah"); }
    }
    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt){
        angka1Field.setText(""); angka2Field.setText(""); hasilField.setText("");
    }
    private javax.swing.JTextField angka1Field, angka2Field, hasilField;
    private javax.swing.JButton btnTambah, btnHapus, btnKeluar;
    private javax.swing.JLabel jLabel1, jLabel2, jLabel3, jLabelJudul;
    private javax.swing.JPanel jPanel1;
}