import java.awt.*;
import javax.swing.*;

public class DataMahasiswa extends JFrame {
    public DataMahasiswa(String dataTerima) {
        setTitle("Data Mahasiswa");
        setSize(350, 300);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);

        JLabel lblInfo = new JLabel("Data Mahasiswa Telah Terdaftar:", JLabel.CENTER);
        lblInfo.setFont(new Font("Arial", Font.BOLD, 14));
        add(lblInfo, BorderLayout.NORTH);

        JTextArea areaData = new JTextArea(dataTerima);
        areaData.setEditable(false);
        areaData.setMargin(new Insets(10, 10, 10, 10));
        add(new JScrollPane(areaData), BorderLayout.CENTER);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setVisible(true);
    }
}