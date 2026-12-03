import javax.swing.*;
import java.awt.*;

public class KamusGUI extends JFrame {

    private KamusData data = new KamusData();

    private JTextField tfKata = new JTextField(15);
    private JTextField tfTerjemahan = new JTextField(15);
    private JButton btnTerjemah = new JButton("Terjemahkan");

    public KamusGUI() {
        setTitle("Kamus Mini");
        setSize(380, 320);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // tampil di tengah layar
        setLayout(new BorderLayout());

        // ---- Judul (atas) ----
        JLabel judul = new JLabel("Kamus Mini", SwingConstants.CENTER);
        judul.setFont(new Font("Arial", Font.BOLD, 22));
        judul.setBorder(BorderFactory.createEmptyBorder(15, 0, 5, 0));
        add(judul, BorderLayout.NORTH);

        // ---- Form (tengah) ----
        JPanel form = new JPanel(new GridLayout(3, 2, 10, 15));
        form.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        form.add(new JLabel("Kata"));
        form.add(tfKata);

        form.add(new JLabel("Terjemahan"));
        tfTerjemahan.setEditable(false); // hanya untuk menampilkan hasil
        form.add(tfTerjemahan);

        form.add(new JLabel(""));        // sel kosong supaya tombol rata kanan
        form.add(btnTerjemah);

        add(form, BorderLayout.CENTER);

        // ---- Footer (bawah) ----
        JLabel footer = new JLabel(
                "Total kosakata: " + data.jumlahKata() + "  |  Kelompok X - 2026",
                SwingConstants.CENTER);
        footer.setBorder(BorderFactory.createEmptyBorder(5, 0, 10, 0));
        add(footer, BorderLayout.SOUTH);

        // ---- Aksi ----
        btnTerjemah.addActionListener(e -> terjemahkan());
        tfKata.addActionListener(e -> terjemahkan()); // tekan Enter juga bisa
    }

    private void terjemahkan() {
        String kata = tfKata.getText();

        // Kasus 1: input kosong
        if (kata.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Masukkan kata terlebih dahulu!",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String hasil = data.cari(kata);

        // Kasus 2: kata tidak ditemukan (get(k) == null)
        if (hasil == null) {
            tfTerjemahan.setText("");
            JOptionPane.showMessageDialog(this,
                    "Kata tidak ada di kamus",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
        } else {
            // Kasus 3: ditemukan
            tfTerjemahan.setText(hasil);
        }
    }
}