import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class FormPendaftaran extends JFrame {
    // Komponen GUI
    JLabel lblJudul, lblNama, lblTglLahir, lblNoReg, lblTelp, lblAlamat, lblEmail;
    JTextField txtNama, txtTglLahir, txtNoReg, txtTelp, txtEmail;
    JTextArea txtAlamat;
    JButton btnSubmit;

    public FormPendaftaran() {
        setTitle("Form Online Daftar Ulang Mahasiswa");
        setSize(400, 500);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        lblJudul = new JLabel("DAFTAR ULANG MAHASISWA BARU");
        lblJudul.setBounds(70, 20, 250, 20);
        lblJudul.setFont(new Font("Arial", Font.BOLD, 12));
        add(lblJudul);

        // Pengaturan label dan textfield
        lblNama = new JLabel("Nama Lengkap"); lblNama.setBounds(30, 60, 120, 20); add(lblNama);
        txtNama = new JTextField(); txtNama.setBounds(150, 60, 200, 20); add(txtNama);

        lblTglLahir = new JLabel("Tanggal Lahir"); lblTglLahir.setBounds(30, 90, 120, 20); add(lblTglLahir);
        txtTglLahir = new JTextField(); txtTglLahir.setBounds(150, 90, 200, 20); add(txtTglLahir);

        lblNoReg = new JLabel("No. Pendaftaran"); lblNoReg.setBounds(30, 120, 120, 20); add(lblNoReg);
        txtNoReg = new JTextField(); txtNoReg.setBounds(150, 120, 200, 20); add(txtNoReg);

        lblTelp = new JLabel("No. Telp"); lblTelp.setBounds(30, 150, 120, 20); add(lblTelp);
        txtTelp = new JTextField(); txtTelp.setBounds(150, 150, 200, 20); add(txtTelp);

        lblAlamat = new JLabel("Alamat"); lblAlamat.setBounds(30, 180, 120, 20); add(lblAlamat);
        txtAlamat = new JTextArea();
        JScrollPane scrollAlamat = new JScrollPane(txtAlamat);
        scrollAlamat.setBounds(150, 180, 200, 60);
        add(scrollAlamat);

        lblEmail = new JLabel("E-mail"); lblEmail.setBounds(30, 250, 120, 20); add(lblEmail);
        txtEmail = new JTextField(); txtEmail.setBounds(150, 250, 200, 20); add(txtEmail);

        btnSubmit = new JButton("Submit");
        btnSubmit.setBounds(150, 300, 100, 30);
        add(btnSubmit);

        // Aksi Tombol Submit
        btnSubmit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Validasi: Cek apakah ada kolom yang kosong 
                if (txtNama.getText().isEmpty() || txtTglLahir.getText().isEmpty() || 
                    txtNoReg.getText().isEmpty() || txtTelp.getText().isEmpty() || 
                    txtAlamat.getText().isEmpty() || txtEmail.getText().isEmpty()) {
                    
                    JOptionPane.showMessageDialog(null, "Semua kolom harus terisi!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                } else {
                    // Konfirmasi Data 
                    int pilihan = JOptionPane.showConfirmDialog(null, 
                        "Apakah anda yakin data yang Anda isi sudah benar?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
                    
                    if (pilihan == JOptionPane.YES_OPTION) {
                        // Tampilkan jendela baru berisi data 
                        String data = "Nama: " + txtNama.getText() +
                                     "\nTgl Lahir: " + txtTglLahir.getText() +
                                     "\nNo Reg: " + txtNoReg.getText() +
                                     "\nNo Telp: " + txtTelp.getText() +
                                     "\nAlamat: " + txtAlamat.getText() +
                                     "\nEmail: " + txtEmail.getText();
                        new DataMahasiswa(data);
                    }
                }
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new FormPendaftaran();
    }
}