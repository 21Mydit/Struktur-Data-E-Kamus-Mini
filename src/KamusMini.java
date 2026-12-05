import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

/**
 * Kamus Mini - aplikasi kamus Bahasa Inggris ke Bahasa Indonesia.
 * Menggunakan HashMap sebagai struktur penyimpanan pasangan Key dan Value.
 */
public class KamusMini extends JFrame {
    private final HashMap<String, String> kamus = new HashMap<>();

    private final JTextField inputKata = new JTextField();
    private final JLabel labelKata = new JLabel("Belum ada pencarian");
    private final JLabel labelArti = new JLabel("Arti kata akan ditampilkan di sini.");
    private final JLabel labelStatus = new JLabel("Siap membantu kamu belajar kosakata.");
    private final JLabel labelJumlah = new JLabel("0 kosakata");

    private final Color navy = new Color(22, 35, 58);
    private final Color blue = new Color(58, 112, 220);
    private final Color muted = new Color(112, 125, 145);

    public KamusMini() {
        isiKamus();
        buatTampilan();
    }

    private void isiKamus() {
        kamus.put("ability", "kemampuan");
        kamus.put("able", "mampu");
        kamus.put("about", "tentang");
        kamus.put("above", "di atas");
        kamus.put("accept", "menerima");
        kamus.put("accident", "kecelakaan");
        kamus.put("account", "akun");
        kamus.put("achieve", "mencapai");
        kamus.put("across", "melintasi");
        kamus.put("action", "tindakan");
        kamus.put("active", "aktif");
        kamus.put("activity", "aktivitas");
        kamus.put("actually", "sebenarnya");
        kamus.put("add", "menambahkan");
        kamus.put("address", "alamat");
        kamus.put("admire", "mengagumi");
        kamus.put("advice", "nasihat");
        kamus.put("afraid", "takut");
        kamus.put("after", "setelah");
        kamus.put("afternoon", "sore");
        kamus.put("again", "lagi");
        kamus.put("against", "melawan");
        kamus.put("age", "usia");
        kamus.put("agree", "setuju");
        kamus.put("air", "udara");
        kamus.put("airport", "bandara");
        kamus.put("all", "semua");
        kamus.put("allow", "mengizinkan");
        kamus.put("almost", "hampir");
        kamus.put("alone", "sendirian");
        kamus.put("already", "sudah");
        kamus.put("also", "juga");
        kamus.put("always", "selalu");
        kamus.put("amazing", "menakjubkan");
        kamus.put("among", "di antara");
        kamus.put("amount", "jumlah");
        kamus.put("angry", "marah");
        kamus.put("animal", "hewan");
        kamus.put("answer", "jawaban");
        kamus.put("any", "apa pun");
        kamus.put("anyone", "siapa pun");
        kamus.put("anything", "apa saja");
        kamus.put("apartment", "apartemen");
        kamus.put("appear", "muncul");
        kamus.put("apple", "apel");
        kamus.put("area", "daerah");
        kamus.put("arrive", "tiba");
        kamus.put("art", "seni");
        kamus.put("ask", "bertanya");
        kamus.put("attack", "menyerang");
        kamus.put("attention", "perhatian");
        kamus.put("aunt", "bibi");
        kamus.put("available", "tersedia");
        kamus.put("avoid", "menghindari");
        kamus.put("away", "jauh");
        kamus.put("baby", "bayi");
        kamus.put("back", "kembali");
        kamus.put("bad", "buruk");
        kamus.put("bag", "tas");
        kamus.put("balance", "keseimbangan");
        kamus.put("ball", "bola");
        kamus.put("banana", "pisang");
        kamus.put("beautiful", "cantik / indah");
        kamus.put("because", "karena");
        kamus.put("become", "menjadi");
        kamus.put("bed", "tempat tidur");
        kamus.put("before", "sebelum");
        kamus.put("begin", "memulai");
        kamus.put("believe", "percaya");
        kamus.put("below", "di bawah");
        kamus.put("best", "terbaik");
        kamus.put("better", "lebih baik");
        kamus.put("between", "di antara");
        kamus.put("big", "besar");
        kamus.put("bird", "burung");
        kamus.put("birthday", "ulang tahun");
        kamus.put("black", "hitam");
        kamus.put("blue", "biru");
        kamus.put("body", "tubuh");
        kamus.put("book", "buku");
        kamus.put("both", "keduanya");
        kamus.put("boy", "anak laki-laki");
        kamus.put("break", "istirahat / memecahkan");
        kamus.put("bring", "membawa");
        kamus.put("brother", "saudara laki-laki");
        kamus.put("build", "membangun");
        kamus.put("busy", "sibuk");
        kamus.put("buy", "membeli");
        kamus.put("call", "memanggil");
        kamus.put("camera", "kamera");
        kamus.put("can", "bisa");
        kamus.put("car", "mobil");
        kamus.put("care", "peduli");
        kamus.put("careful", "hati-hati");
        kamus.put("carry", "membawa");
        kamus.put("cat", "kucing");
        kamus.put("change", "mengubah");
        kamus.put("cheap", "murah");
        kamus.put("child", "anak");
        kamus.put("choose", "memilih");
        kamus.put("city", "kota");
        kamus.put("class", "kelas");
        kamus.put("clean", "bersih");
        kamus.put("clear", "jelas");
        kamus.put("close", "menutup / dekat");
        kamus.put("clothes", "pakaian");
        kamus.put("cloud", "awan");
        kamus.put("coffee", "kopi");
        kamus.put("cold", "dingin");
        kamus.put("color", "warna");
        kamus.put("come", "datang");
        kamus.put("comfortable", "nyaman");
        kamus.put("computer", "komputer");
        kamus.put("continue", "melanjutkan");
        kamus.put("cook", "memasak");
        kamus.put("country", "negara");
        kamus.put("create", "menciptakan");
        kamus.put("culture", "budaya");
        kamus.put("curious", "penasaran");
        kamus.put("customer", "pelanggan");

    }

    private void buatTampilan() {
        setTitle("Kamus Mini | English - Indonesia");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(760, 570);
        setMinimumSize(new Dimension(650, 520));
        setLocationRelativeTo(null);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(new Color(244, 247, 252));

        // Header dengan gradasi warna.
        GradientPanel header = new GradientPanel(navy, new Color(43, 75, 125));
        header.setLayout(new BorderLayout());
        header.setBorder(new EmptyBorder(28, 38, 28, 38));

        JPanel brand = new JPanel();
        brand.setOpaque(false);
        brand.setLayout(new BoxLayout(brand, BoxLayout.Y_AXIS));

        JLabel eyebrow = new JLabel("ENGLISH  →  INDONESIA");
        eyebrow.setFont(new Font("SansSerif", Font.BOLD, 11));
        eyebrow.setForeground(new Color(174, 198, 239));

        JLabel title = new JLabel("Kamus Mini");
        title.setFont(new Font("SansSerif", Font.BOLD, 32));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel("Temukan arti kata dengan cepat dan mudah.");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 14));
        subtitle.setForeground(new Color(220, 229, 244));

        brand.add(eyebrow);
        brand.add(Box.createVerticalStrut(7));
        brand.add(title);
        brand.add(Box.createVerticalStrut(5));
        brand.add(subtitle);

        JLabel bookIcon = new JLabel("Aa");
        bookIcon.setHorizontalAlignment(SwingConstants.CENTER);
        bookIcon.setFont(new Font("Serif", Font.BOLD, 30));
        bookIcon.setForeground(Color.WHITE);
        bookIcon.setPreferredSize(new Dimension(76, 76));
        bookIcon.setOpaque(true);
        bookIcon.setBackground(new Color(255, 255, 255, 35));
        bookIcon.setBorder(BorderFactory.createLineBorder(new Color(255,255,255,90), 1));

        header.add(brand, BorderLayout.CENTER);
        header.add(bookIcon, BorderLayout.EAST);

        // Area konten utama.
        JPanel content = new JPanel();
        content.setOpaque(false);
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBorder(new EmptyBorder(28, 38, 22, 38));

        JLabel searchTitle = new JLabel("Cari terjemahan");
        searchTitle.setFont(new Font("SansSerif", Font.BOLD, 20));
        searchTitle.setForeground(navy);
        searchTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel searchHint = new JLabel("Ketik kosakata Bahasa Inggris yang ingin kamu ketahui.");
        searchHint.setFont(new Font("SansSerif", Font.PLAIN, 13));
        searchHint.setForeground(muted);
        searchHint.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel searchRow = new JPanel(new BorderLayout(10, 0));
        searchRow.setOpaque(false);
        searchRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        searchRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 52));

        inputKata.setFont(new Font("SansSerif", Font.PLAIN, 15));
        inputKata.setForeground(navy);
        inputKata.setBackground(Color.WHITE);
        inputKata.setCaretColor(blue);
        inputKata.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(218, 225, 236), 1),
            new EmptyBorder(12, 15, 12, 15)
        ));
        inputKata.setToolTipText("Contoh: beautiful, computer, ability");

        RoundedButton tombolCari = new RoundedButton("Cari Kata", blue);
        tombolCari.setPreferredSize(new Dimension(132, 48));
        tombolCari.addActionListener(e -> cariKata());
        inputKata.addActionListener(e -> cariKata());

        searchRow.add(inputKata, BorderLayout.CENTER);
        searchRow.add(tombolCari, BorderLayout.EAST);

        RoundedPanel resultCard = new RoundedPanel(20, Color.WHITE);
        resultCard.setLayout(new BoxLayout(resultCard, BoxLayout.Y_AXIS));
        resultCard.setBorder(new EmptyBorder(20, 22, 20, 22));
        resultCard.setAlignmentX(Component.LEFT_ALIGNMENT);
        resultCard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 175));

        JLabel resultCaption = new JLabel("HASIL TERJEMAHAN");
        resultCaption.setFont(new Font("SansSerif", Font.BOLD, 10));
        resultCaption.setForeground(blue);

        labelKata.setFont(new Font("SansSerif", Font.BOLD, 21));
        labelKata.setForeground(navy);

        labelArti.setFont(new Font("SansSerif", Font.PLAIN, 17));
        labelArti.setForeground(new Color(48, 137, 111));

        resultCard.add(resultCaption);
        resultCard.add(Box.createVerticalStrut(12));
        resultCard.add(labelKata);
        resultCard.add(Box.createVerticalStrut(8));
        resultCard.add(labelArti);

        JPanel bottomInfo = new JPanel(new BorderLayout());
        bottomInfo.setOpaque(false);
        bottomInfo.setAlignmentX(Component.LEFT_ALIGNMENT);
        labelStatus.setFont(new Font("SansSerif", Font.PLAIN, 12));
        labelStatus.setForeground(muted);
        labelJumlah.setFont(new Font("SansSerif", Font.BOLD, 12));
        labelJumlah.setForeground(blue);
        bottomInfo.add(labelStatus, BorderLayout.WEST);
        bottomInfo.add(labelJumlah, BorderLayout.EAST);

        JButton tombolReset = new JButton("Bersihkan");
        tombolReset.setFont(new Font("SansSerif", Font.PLAIN, 12));
        tombolReset.setForeground(muted);
        tombolReset.setBorderPainted(false);
        tombolReset.setContentAreaFilled(false);
        tombolReset.setFocusPainted(false);
        tombolReset.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        tombolReset.addActionListener(e -> bersihkan());

        JPanel resetRow = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        resetRow.setOpaque(false);
        resetRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        resetRow.add(tombolReset);

        content.add(searchTitle);
        content.add(Box.createVerticalStrut(6));
        content.add(searchHint);
        content.add(Box.createVerticalStrut(18));
        content.add(searchRow);
        content.add(Box.createVerticalStrut(22));
        content.add(resultCard);
        content.add(Box.createVerticalStrut(12));
        content.add(resetRow);
        content.add(Box.createVerticalStrut(10));
        content.add(bottomInfo);

        JLabel footer = new JLabel("KAMUS MINI  •  Aplikasi pembelajaran kosakata");
        footer.setFont(new Font("SansSerif", Font.PLAIN, 11));
        footer.setForeground(new Color(145, 155, 170));
        footer.setHorizontalAlignment(SwingConstants.CENTER);
        footer.setBorder(new EmptyBorder(12, 10, 15, 10));

        root.add(header, BorderLayout.NORTH);
        root.add(content, BorderLayout.CENTER);
        root.add(footer, BorderLayout.SOUTH);
        setContentPane(root);

        labelJumlah.setText(kamus.size() + " kosakata tersedia");
    }

    private void cariKata() {
        String kata = inputKata.getText().trim().toLowerCase();

        if (kata.isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "Silakan masukkan kata terlebih dahulu.",
                "Input kosong",
                JOptionPane.WARNING_MESSAGE
            );
            inputKata.requestFocus();
            return;
        }

        // Mengambil Value berdasarkan Key dari HashMap.
        String arti = kamus.get(kata);

        // Jika get(k) menghasilkan null, kata tidak tersedia di kamus.
        if (arti == null) {
            labelKata.setText("Kata: " + kata);
            labelArti.setText("Tidak ditemukan");
            labelStatus.setText("Pencarian tidak menemukan hasil.");
            JOptionPane.showMessageDialog(
                this,
                "Kata tidak ada di kamus",
                "Peringatan",
                JOptionPane.WARNING_MESSAGE
            );
        } else {
            labelKata.setText(kata);
            labelArti.setText(arti);
            labelStatus.setText("Terjemahan berhasil ditemukan.");
        }
    }

    private void bersihkan() {
        inputKata.setText("");
        labelKata.setText("Belum ada pencarian");
        labelArti.setText("Arti kata akan ditampilkan di sini.");
        labelStatus.setText("Siap membantu kamu belajar kosakata.");
        inputKata.requestFocus();
    }

    // Panel dengan sudut membulat.
    private static class RoundedPanel extends JPanel {
        private final int radius;
        private final Color color;

        RoundedPanel(int radius, Color color) {
            this.radius = radius;
            this.color = color;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(color);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    // Panel header dengan gradasi.
    private static class GradientPanel extends JPanel {
        private final Color start;
        private final Color end;

        GradientPanel(Color start, Color end) {
            this.start = start;
            this.end = end;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setPaint(new GradientPaint(0, 0, start, getWidth(), getHeight(), end));
            g2.fillRect(0, 0, getWidth(), getHeight());
            g2.dispose();
            super.paintComponent(g);
        }
    }

    // Tombol dengan sudut membulat.
    private static class RoundedButton extends JButton {
        private final Color backgroundColor;

        RoundedButton(String text, Color backgroundColor) {
            super(text);
            this.backgroundColor = backgroundColor;
            setFont(new Font("SansSerif", Font.BOLD, 13));
            setForeground(Color.WHITE);
            setFocusPainted(false);
            setBorderPainted(false);
            setContentAreaFilled(false);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            setMargin(new Insets(12, 18, 12, 18));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            Color color = getModel().isRollover()
                ? backgroundColor.darker() : backgroundColor;
            g2.setColor(color);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 16, 16);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            KamusMini aplikasi = new KamusMini();
            aplikasi.setVisible(true);
        });
    }
}
