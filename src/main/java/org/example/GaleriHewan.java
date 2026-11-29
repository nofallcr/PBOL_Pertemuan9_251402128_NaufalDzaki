// Menetapkan package sesuai lokasi folder src/main/java/org/example
package org.example;

// Mengimpor kelas AWT seperti BorderLayout, GridLayout, Color, Font, Image, dan Cursor
import java.awt.*;
// Mengimpor InputEvent untuk kombinasi tombol Ctrl pada shortcut menu
import java.awt.event.InputEvent;
// Mengimpor KeyEvent untuk menentukan tombol huruf/fungsi pada shortcut menu
import java.awt.event.KeyEvent;
// Mengimpor MouseAdapter agar kita hanya menulis event mouse yang diperlukan
import java.awt.event.MouseAdapter;
// Mengimpor MouseEvent untuk mendeteksi hover, klik kiri, dan klik kanan pada gambar
import java.awt.event.MouseEvent;
// Mengimpor WindowAdapter untuk menangkap klik tombol X pada jendela
import java.awt.event.WindowAdapter;
// Mengimpor WindowEvent sebagai parameter saat jendela hendak ditutup
import java.awt.event.WindowEvent;
// Mengimpor File untuk mengecek apakah file gambar ada sebelum dimuat agar tidak error
import java.io.File;
// Mengimpor komponen Swing seperti JFrame, JPanel, JLabel, JButton, JMenuBar, dan JOptionPane
import javax.swing.*;
// Mengimpor Border untuk menyimpan gaya garis tepi normal dan hover
import javax.swing.border.Border;

// Mendeklarasikan kelas utama yang mewarisi JFrame sebagai jendela aplikasi Galeri Hewan
public class GaleriHewan extends JFrame {

    // Menyiapkan warna latar kartu biru sangat muda sebagai efek hover tambahan
    private static final Color WARNA_HOVER_KARTU = new Color(240, 248, 255);

    // Konstruktor utama untuk merakit jendela, menu bar, kartu hewan, tombol sapa, dan konfirmasi keluar
    public GaleriHewan() {
        // Menetapkan judul jendela aplikasi sesuai ketentuan soal
        setTitle("Galeri Hewan");
        // Mengatur ukuran jendela menjadi 750x480 piksel sesuai spesifikasi
        setSize(750, 480);
        // Memunculkan jendela tepat di tengah layar saat program dijalankan
        setLocationRelativeTo(null);
        // Menahan tombol X agar tidak langsung menutup jendela sebelum konfirmasi keluar
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        // Menggunakan BorderLayout dengan jarak 10 piksel antarkomponen
        setLayout(new BorderLayout(10, 10));
        // Memasang menu bar File dan Bantuan ke bagian atas jendela
        setJMenuBar(buatMenuBar());

        // Membuat panel tengah dengan GridLayout 1 baris 3 kolom dan jarak antar kartu
        JPanel panelGaleri = new JPanel(new GridLayout(1, 3, 20, 10));
        // Mengatur latar belakang panel galeri menjadi putih sesuai tampilan soal
        panelGaleri.setBackground(Color.WHITE);
        // Memberi padding 20 piksel di setiap sisi agar kartu tidak menempel tepi jendela
        panelGaleri.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Memanggil method pembuat kartu untuk Anjing di kolom kiri
        panelGaleri.add(buatKartuHewan("Anjing", "Guk Guk", "dog.jpg", "Guk Guk! Ayo main lempar bola!"));
        // Memanggil method pembuat kartu untuk Kucing di kolom tengah
        panelGaleri.add(buatKartuHewan("Kucing", "Meow Meow", "cat.jpg", "Meow Meow! Jangan lupa kasih makan ya!"));
        // Memanggil method pembuat kartu untuk Hamster di kolom kanan
        panelGaleri.add(buatKartuHewan("Hamster", "Ciittt Cittt", "hamster.jpg", "Ciittt Cittt! Aku suka lari di roda putar!"));

        // Memasang panel galeri ke bagian tengah jendela
        add(panelGaleri, BorderLayout.CENTER);

        // Membuat tombol sapa yang akan membentang selebar bagian bawah jendela
        JButton tombolSapa = new JButton("Sapa Mereka!");
        // Mengatur huruf tombol menjadi tebal sesuai ketentuan soal
        tombolSapa.setFont(new Font("SansSerif", Font.BOLD, 13));
        // Mengubah kursor menjadi bentuk tangan saat diarahkan ke tombol
        tombolSapa.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        // Menampilkan dialog "Sapaan Terkirim" berisi 4 baris sapaan saat tombol diklik
        tombolSapa.addActionListener(e -> JOptionPane.showMessageDialog(
                this,
                "Halo teman-teman kecil!\nAnjing: Guk Guk!\nKucing: Meow Meow!\nHamster: Ciittt Cittt!",
                "Sapaan Terkirim",
                JOptionPane.INFORMATION_MESSAGE));
        // Memasang tombol di bagian bawah agar otomatis membentang selebar jendela
        add(tombolSapa, BorderLayout.SOUTH);

        // Mencegat tombol X agar memunculkan dialog konfirmasi keluar
        addWindowListener(new WindowAdapter() {
            // Menjalankan konfirmasi keluar saat pengguna menekan tombol X
            @Override
            public void windowClosing(WindowEvent e) {
                // Memanggil satu method terpusat agar perilakunya sama dengan menu Keluar
                konfirmasiKeluar();
            }
        });

        // Menampilkan jendela ke layar setelah semua komponen selesai dirakit
        setVisible(true);
    }

    // Method untuk menyusun menu bar beserta menu File, Bantuan, shortcut, dan aksinya
    private JMenuBar buatMenuBar() {
        // Membuat wadah menu bar utama
        JMenuBar menuBar = new JMenuBar();

        // Membuat menu File di posisi pertama
        JMenu menuFile = new JMenu("File");
        // Membuat item untuk menyapa semua hewan dari menu File
        JMenuItem itemSapaSemua = new JMenuItem("Sapa Semua Hewan");
        // Menambahkan shortcut Ctrl+S sebagai improvisasi akses cepat
        itemSapaSemua.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, InputEvent.CTRL_DOWN_MASK));
        // Menampilkan dialog pesan saat item "Sapa Semua Hewan" diklik
        itemSapaSemua.addActionListener(e -> JOptionPane.showMessageDialog(
                this, "Semua hewan senang disapa olehmu!", "Message", JOptionPane.INFORMATION_MESSAGE));

        // Membuat item Keluar untuk menutup aplikasi lewat konfirmasi
        JMenuItem itemKeluar = new JMenuItem("Keluar");
        // Menambahkan shortcut Ctrl+Q sebagai improvisasi keluar cepat
        itemKeluar.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q, InputEvent.CTRL_DOWN_MASK));
        // Memanggil method konfirmasi keluar yang sama dengan tombol X
        itemKeluar.addActionListener(e -> konfirmasiKeluar());

        // Memasukkan item "Sapa Semua Hewan" ke menu File
        menuFile.add(itemSapaSemua);
        // Memberi garis pemisah antara "Sapa Semua Hewan" dan "Keluar"
        menuFile.addSeparator();
        // Memasukkan item "Keluar" di bawah garis pemisah
        menuFile.add(itemKeluar);

        // Membuat menu Bantuan di posisi kedua
        JMenu menuBantuan = new JMenu("Bantuan");
        // Membuat item "Cara Interaksi" di dalam menu Bantuan
        JMenuItem itemCara = new JMenuItem("Cara Interaksi");
        // Menambahkan shortcut F1 sebagai improvisasi panduan cepat
        itemCara.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F1, 0));
        // Menampilkan dialog Petunjuk berisi 3 poin saat "Cara Interaksi" diklik
        itemCara.addActionListener(e -> JOptionPane.showMessageDialog(
                this,
                "\u2022 Arahkan kursor (hover) ke gambar hewan untuk efek sorotan.\n"
                        + "\u2022 Klik gambar hewan untuk menyapa masing-masing hewan.\n"
                        + "\u2022 Klik tombol 'Sapa Mereka!' di bagian bawah untuk menyapa semuanya.",
                "Petunjuk",
                JOptionPane.INFORMATION_MESSAGE));
        // Memasukkan item "Cara Interaksi" ke menu Bantuan
        menuBantuan.add(itemCara);

        // Memasang menu File ke dalam menu bar
        menuBar.add(menuFile);
        // Memasang menu Bantuan di sebelah kanan menu File
        menuBar.add(menuBantuan);
        // Mengembalikan menu bar yang sudah siap dipasang
        return menuBar;
    }

    // Method terpusat untuk membuat satu kartu hewan lengkap dengan gambar, suara, dan mouse event
    private JPanel buatKartuHewan(String nama, String suara, String namaFile, String sapaan) {
        // Membuat panel kartu dengan BorderLayout agar gambar di tengah dan suara di bawah
        JPanel kartu = new JPanel(new BorderLayout(0, 10));
        // Menyamakan warna latar kartu dengan latar putih panel galeri
        kartu.setBackground(Color.WHITE);

        // Membuat pembungkus GridBagLayout agar label gambar tetap 190x190 dan berada di tengah
        JPanel pembungkus = new JPanel(new GridBagLayout());
        // Menyamakan warna latar pembungkus dengan latar kartu
        pembungkus.setBackground(Color.WHITE);

        // Membuat label untuk menampung gambar hewan atau teks pengganti
        JLabel labelGambar = new JLabel("", SwingConstants.CENTER);
        // Menetapkan ukuran 196x196 agar muat gambar 190x190 ditambah border 3 piksel tiap sisi
        labelGambar.setPreferredSize(new Dimension(196, 196));
        // Mengubah kursor menjadi bentuk tangan untuk menandakan gambar bisa diklik
        labelGambar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        // Menyiapkan border kosong 3px saat normal agar gambar tidak bergeser saat di-hover
        Border borderNormal = BorderFactory.createEmptyBorder(3, 3, 3, 3);
        // Menyiapkan border biru 3px sebagai efek sorotan saat kursor masuk ke gambar
        Border borderHover = BorderFactory.createLineBorder(Color.BLUE, 3);
        // Memasang border normal pada kondisi awal
        labelGambar.setBorder(borderNormal);

        // Mengecek apakah file gambar tersedia di folder project agar program tidak error
        File fileGambar = new File(namaFile);
        // Jika file ada, ubah ukurannya ke 190x190 piksel tanpa memotong
        if (fileGambar.exists() && fileGambar.isFile()) {
            // Memuat gambar asli lalu mengubah skalanya menjadi 190x190 secara halus
            Image img = new ImageIcon(namaFile).getImage().getScaledInstance(190, 190, Image.SCALE_SMOOTH);
            // Memasang gambar hasil resize ke dalam label gambar
            labelGambar.setIcon(new ImageIcon(img));
        } else {
            // Menampilkan teks pengganti jika file gambar tidak ditemukan
            labelGambar.setText("[" + namaFile + " tidak ditemukan]");
            // Mengaktifkan opaque agar warna latar abu-abu pada label bisa tampil
            labelGambar.setOpaque(true);
            // Memberi latar abu-abu pada kotak teks pengganti sesuai ketentuan soal
            labelGambar.setBackground(Color.LIGHT_GRAY);
        }

        // Membuat label suara di bawah gambar dengan posisi rata tengah
        JLabel labelSuara = new JLabel(suara, SwingConstants.CENTER);
        // Mengatur huruf label suara menjadi tebal sesuai ketentuan
        labelSuara.setFont(new Font("SansSerif", Font.BOLD, 13));

        // Membuat popup menu klik kanan sebagai improvisasi interaksi tambahan
        JPopupMenu popup = new JPopupMenu();
        // Menambahkan item sapa pada popup klik kanan
        JMenuItem itemPopupSapa = new JMenuItem("Sapa " + nama);
        // Memunculkan dialog sapaan saat item popup diklik
        itemPopupSapa.addActionListener(e -> JOptionPane.showMessageDialog(
                this, nama + " berkata: \"" + sapaan + "\"", "Sapa " + nama, JOptionPane.INFORMATION_MESSAGE));
        // Memasukkan item ke dalam popup menu
        popup.add(itemPopupSapa);

        // Menambahkan MouseAdapter pada gambar untuk menangani hover, klik kiri, dan klik kanan
        labelGambar.addMouseListener(new MouseAdapter() {
            // Memberi border biru, teks biru, tanda seru, dan latar kartu lembut saat kursor masuk
            @Override
            public void mouseEntered(MouseEvent e) {
                // Memasang border biru pada gambar
                labelGambar.setBorder(borderHover);
                // Mengubah warna teks suara menjadi biru
                labelSuara.setForeground(Color.BLUE);
                // Menambahkan tanda seru di akhir teks suara
                labelSuara.setText(suara + "!");
                // Memberi efek hover latar biru sangat muda pada kartu
                kartu.setBackground(WARNA_HOVER_KARTU);
                // Menyamakan latar pembungkus gambar dengan efek hover kartu
                pembungkus.setBackground(WARNA_HOVER_KARTU);
            }

            // Mengembalikan tampilan gambar, teks suara, dan latar kartu saat kursor keluar
            @Override
            public void mouseExited(MouseEvent e) {
                // Mengembalikan border gambar ke normal
                labelGambar.setBorder(borderNormal);
                // Mengembalikan warna teks suara menjadi hitam
                labelSuara.setForeground(Color.BLACK);
                // Menghapus tanda seru pada teks suara
                labelSuara.setText(suara);
                // Mengembalikan warna latar kartu menjadi putih
                kartu.setBackground(Color.WHITE);
                // Mengembalikan warna latar pembungkus gambar menjadi putih
                pembungkus.setBackground(Color.WHITE);
            }

            // Menampilkan dialog sapaan hewan saat gambar diklik kiri
            @Override
            public void mouseClicked(MouseEvent e) {
                // Memastikan dialog hanya muncul untuk klik kiri mouse
                if (SwingUtilities.isLeftMouseButton(e)) {
                    // Menampilkan dialog dengan judul "Sapa <nama>" dan pesan sapaan hewan
                    JOptionPane.showMessageDialog(
                            GaleriHewan.this,
                            nama + " berkata: \"" + sapaan + "\"",
                            "Sapa " + nama,
                            JOptionPane.INFORMATION_MESSAGE);
                }
            }

            // Memunculkan popup klik kanan saat tombol mouse dilepas (Windows)
            @Override
            public void mouseReleased(MouseEvent e) {
                // Memeriksa apakah klik merupakan pemicu popup menu
                if (e.isPopupTrigger()) {
                    // Menampilkan popup tepat di posisi kursor
                    popup.show(e.getComponent(), e.getX(), e.getY());
                }
            }
        });

        // Memasukkan label gambar ke pembungkus tengah
        pembungkus.add(labelGambar);
        // Menempatkan pembungkus gambar di tengah kartu
        kartu.add(pembungkus, BorderLayout.CENTER);
        // Menempatkan label suara di bagian bawah kartu
        kartu.add(labelSuara, BorderLayout.SOUTH);
        // Mengembalikan panel kartu yang sudah lengkap
        return kartu;
    }

    // Method terpusat untuk dialog konfirmasi keluar (dipakai tombol X dan menu Keluar)
    private void konfirmasiKeluar() {
        // Menampilkan dialog Ya/Tidak sesuai judul dan pesan pada soal
        int pilihan = JOptionPane.showConfirmDialog(
                this, "Kamu yakin gamau sapa mereka :(", "Konfirmasi Keluar", JOptionPane.YES_NO_OPTION);
        // Menghentikan aplikasi hanya jika pengguna memilih Ya
        if (pilihan == JOptionPane.YES_OPTION) {
            // Menutup seluruh proses program dengan normal
            System.exit(0);
        }
    }


    // Method main sebagai titik masuk eksekusi program
    public static void main(String[] args) {
        // Menangani kemungkinan error saat memuat Look and Feel sistem operasi
        try {
            // Mengatur tampilan komponen agar mengikuti tema bawaan sistem operasi
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // Tetap menjalankan program dengan tema default jika tema OS gagal dimuat
        }
        // Membuat objek GaleriHewan untuk memunculkan jendela utama
        new GaleriHewan();
    }
}