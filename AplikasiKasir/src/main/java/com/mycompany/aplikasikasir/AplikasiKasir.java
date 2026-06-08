package com.mycompany.aplikasikasir;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

class Barang {
    private String namaBarang;
    private double hargaBarang;
    private int jumlahBeli;

    public Barang(String namaBarang, double hargaBarang, int jumlahBeli) {
        this.namaBarang = namaBarang;
        this.hargaBarang = hargaBarang;
        this.jumlahBeli = jumlahBeli;
    }

    public String getNamaBarang() { return namaBarang; }
    public void setNamaBarang(String namaBarang) { this.namaBarang = namaBarang; }

    public double getHargaBarang() { return hargaBarang; }
    public void setHargaBarang(double hargaBarang) { this.hargaBarang = hargaBarang; }

    public int getJumlahBeli() { return jumlahBeli; }
    public void setJumlahBeli(int jumlahBeli) { this.jumlahBeli = jumlahBeli; }

    public double hitungTotal() {
        return hargaBarang * jumlahBeli;
    }

    public double hitungDiskon() {
        return 0;
    }
}


class Makanan extends Barang {
    public Makanan(String namaBarang, double hargaBarang, int jumlahBeli) {
        super(namaBarang, hargaBarang, jumlahBeli);
    }

    @Override
    public double hitungDiskon() {
        return super.hitungTotal() * 0.10; 
    }
}

class Minuman extends Barang {
    public Minuman(String namaBarang, double hargaBarang, int jumlahBeli) {
        super(namaBarang, hargaBarang, jumlahBeli);
    }

    @Override
    public double hitungDiskon() {
        return super.hitungTotal() * 0.05; 
    }
}

public class AplikasiKasir extends JFrame {
    
    private JTextField txtNama, txtHarga, txtJumlah;
    private JComboBox<String> cmbJenis;
    private JButton btnTambah, btnHitung;
    private JTable tblKeranjang;
    private DefaultTableModel tableModel;
    private JLabel lblTotalBayar;
    
    private ArrayList<Barang> daftarBelanja = new ArrayList<>();

    public AplikasiKasir() {
        setTitle("Aplikasi Kasir");
        setSize(750, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        JPanel panelUtama = new JPanel();
        panelUtama.setBackground(new Color(240, 240, 240));
        panelUtama.setLayout(null); 
        add(panelUtama);

        Font fontUmum = new Font("SansSerif", Font.PLAIN, 14);

        JLabel lblNama = new JLabel("Nama Barang");
        lblNama.setFont(fontUmum);
        lblNama.setBounds(30, 40, 100, 25);
        panelUtama.add(lblNama);

        txtNama = new JTextField();
        txtNama.setFont(fontUmum);
        txtNama.setBounds(150, 40, 160, 25);
        panelUtama.add(txtNama);

        JLabel lblHarga = new JLabel("Harga");
        lblHarga.setFont(fontUmum);
        lblHarga.setBounds(30, 80, 100, 25);
        panelUtama.add(lblHarga);

        txtHarga = new JTextField();
        txtHarga.setFont(fontUmum);
        txtHarga.setBounds(150, 80, 160, 25);
        panelUtama.add(txtHarga);

        JLabel lblJumlah = new JLabel("Jumlah");
        lblJumlah.setFont(fontUmum);
        lblJumlah.setBounds(30, 120, 100, 25);
        panelUtama.add(lblJumlah);

        txtJumlah = new JTextField();
        txtJumlah.setFont(fontUmum);
        txtJumlah.setBounds(150, 120, 160, 25);
        panelUtama.add(txtJumlah);

        JLabel lblJenis = new JLabel("Jenis");
        lblJenis.setFont(fontUmum);
        lblJenis.setBounds(30, 160, 100, 25);
        panelUtama.add(lblJenis);

        cmbJenis = new JComboBox<>(new String[]{"Makanan", "Minuman"});
        cmbJenis.setFont(fontUmum);
        cmbJenis.setBounds(150, 160, 160, 25);
        panelUtama.add(cmbJenis);

        btnTambah = new JButton("Tambah");
        btnTambah.setFont(fontUmum);
        btnTambah.setBounds(30, 215, 120, 30);
        panelUtama.add(btnTambah);

        btnHitung = new JButton("Hitung Total");
        btnHitung.setFont(fontUmum);
        btnHitung.setBounds(165, 215, 120, 30);
        panelUtama.add(btnHitung);

        String[] kolom = {"Nama", "Jenis", "Harga", "Jumlah", "Diskon", "Total"};
        tableModel = new DefaultTableModel(kolom, 0);
        tblKeranjang = new JTable(tableModel);
        tblKeranjang.setFont(fontUmum);
        tblKeranjang.setRowHeight(22);
        
        JTableHeader header = tblKeranjang.getTableHeader();
        header.setFont(new Font("SansSerif", Font.PLAIN, 13));
        
        JScrollPane scrollPane = new JScrollPane(tblKeranjang);
        scrollPane.setBounds(30, 265, 680, 180);
        panelUtama.add(scrollPane);

        lblTotalBayar = new JLabel("Total Bayar : Rp 0");
        lblTotalBayar.setFont(new Font("SansSerif", Font.BOLD, 15));
        lblTotalBayar.setBounds(30, 465, 300, 30);
        panelUtama.add(lblTotalBayar);

        
        btnTambah.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String nama = txtNama.getText();
                    double harga = Double.parseDouble(txtHarga.getText());
                    int jumlah = Integer.parseInt(txtJumlah.getText());
                    String jenis = cmbJenis.getSelectedItem().toString();

                    Barang item;
                    if (jenis.equalsIgnoreCase("Makanan")) {
                        item = new Makanan(nama, harga, jumlah);
                    } else {
                        item = new Minuman(nama, harga, jumlah);
                    }

                    daftarBelanja.add(item);

                    double totalKotor = item.hitungTotal();
                    double diskon = item.hitungDiskon();
                    double totalBersih = totalKotor - diskon;

                    tableModel.addRow(new Object[]{
                        item.getNamaBarang(),
                        jenis,
                        "Rp " + item.getHargaBarang(),
                        item.getJumlahBeli(),
                        "Rp " + diskon,
                        "Rp " + totalBersih
                    });

                    txtNama.setText("");
                    txtHarga.setText("");
                    txtJumlah.setText("");
                    txtNama.requestFocus();

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(AplikasiKasir.this, "Masukkan input angka yang valid pada kolom Harga dan Jumlah!");
                }
            }
        });

        btnHitung.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                double grandTotal = 0;
                for (Barang item : daftarBelanja) {
                    double totalBersihItem = item.hitungTotal() - item.hitungDiskon();
                    grandTotal += totalBersihItem;
                }
                lblTotalBayar.setText("Total Bayar : Rp " + grandTotal);
            }
        });
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new AplikasiKasir().setVisible(true);
            }
        });
    }
}
