import javax.swing.*; // untuk komponen non-layout
import java.awt.*; // untuk layout manager dan warna
import java.awt.event.*; // untuk event handling

// mengimplements 2 interface
public class TokoKartuPokemon implements ActionListener, MouseListener {

    // data produk
    String[] namaPack  = {"Scarlet & Violet", "30th Anniversery", "Delta Reign", "Pikachu Deck", "Charizard Box", "Mewtwo Tin"};
    int[]    hargaPack = {60000, 85000, 70000, 150000, 350000, 200000};
    int[]    jumlah    = new int[6]; // jumlah pesanan tiap pack, awalnya 0 semua

    Color merahPoke   = new Color(227, 53, 13);
    Color kuningPoke  = new Color(255, 203, 5);
    Color kuningGelap = new Color(218, 165, 32);
    Color biruPoke    = new Color(52, 102, 175);
    Color abuTerang   = new Color(240, 240, 240);
    Color hijauMuda   = new Color(76, 175, 80);

    // komponen GUI
    JFrame frame;
    JPanel panelUtama, panelAtas, panelHeader, panelData, panelProduk, panelKeranjang, panelTombol;
    JLabel labelJudul, labelNama, labelMember, labelDaftar, labelTotal;
    JTextField textNama;
    JComboBox<String> comboMember;
    JButton[] tombolPack = new JButton[6];
    JButton tombolBeli, tombolReset;
    JTextArea areaKeranjang;
    JScrollPane scroll;

    int total = 0; // menyimpan total belanja

    public TokoKartuPokemon() {
        // top level container
        frame = new JFrame("Toko Kartu Pokemon");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(850, 500);
        frame.setLocationRelativeTo(null); // frame muncul di tengah layar

        // intermediate containers
        // panel header (judul)
        panelHeader = new JPanel();
        panelHeader.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 15));
        panelHeader.setBackground(merahPoke);

        labelJudul = new JLabel("POKEMON TCG STORE");
        labelJudul.setFont(new Font("Arial", Font.BOLD, 26));
        labelJudul.setForeground(Color.WHITE);
        panelHeader.add(labelJudul);

        // panel data pembeli
        panelData = new JPanel();
        panelData.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panelData.setBackground(abuTerang);

        labelNama = new JLabel("Nama Pembeli:");
        textNama = new JTextField(15);
        labelMember = new JLabel("Tipe Member:");

        String[] tipeMember = {"Non-Member", "Trainer (Silver)", "Gym Leader (Gold)", "Champion (Platinum)"};
        comboMember = new JComboBox<>(tipeMember);

        panelData.add(labelNama);
        panelData.add(textNama);
        panelData.add(labelMember);
        panelData.add(comboMember);

        // panel atas (gabungan header dan data pembeli)
        panelAtas = new JPanel();
        panelAtas.setLayout(new GridLayout(2, 1));
        panelAtas.add(panelHeader);
        panelAtas.add(panelData);

        // pengaturan layout untuk daftar produk
        GridLayout layoutProduk = new GridLayout(3, 2);
        layoutProduk.setHgap(10);
        layoutProduk.setVgap(10);

        // panel produk (tempat tombol kartu)
        panelProduk = new JPanel();
        panelProduk.setLayout(layoutProduk);
        panelProduk.setBackground(abuTerang);
        panelProduk.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // membuat 6 tombol produk dengan perulangan
        for (int i = 0; i < 6; i++) {
            tombolPack[i] = new JButton(namaPack[i] + " - Rp " + hargaPack[i]);
            tombolPack[i].setFont(new Font("Arial", Font.BOLD, 14));
            tombolPack[i].setBackground(kuningPoke);
            tombolPack[i].setForeground(biruPoke);
            tombolPack[i].setOpaque(true);
            tombolPack[i].setBorderPainted(false);
            panelProduk.add(tombolPack[i]);
        }

        // panel keranjang belanja
        panelKeranjang = new JPanel();
        panelKeranjang.setLayout(new BorderLayout(5, 5));
        panelKeranjang.setBackground(abuTerang);
        panelKeranjang.setPreferredSize(new Dimension(280, 0));
        panelKeranjang.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 10));

        labelDaftar = new JLabel("Keranjang Belanja:");
        labelDaftar.setFont(new Font("Arial", Font.BOLD, 14));
        labelDaftar.setForeground(biruPoke);

        areaKeranjang = new JTextArea();
        areaKeranjang.setEditable(false); // tidak bisa diketik manual
        areaKeranjang.setFont(new Font("Monospaced", Font.PLAIN, 13));
        scroll = new JScrollPane(areaKeranjang); // tambahkan scrollbar

        labelTotal = new JLabel("Total: Rp 0");
        labelTotal.setFont(new Font("Arial", Font.BOLD, 18));
        labelTotal.setForeground(merahPoke);

        panelKeranjang.add(labelDaftar, BorderLayout.NORTH);
        panelKeranjang.add(scroll, BorderLayout.CENTER);
        panelKeranjang.add(labelTotal, BorderLayout.SOUTH);

        // panel tombol aksi bawah
        panelTombol = new JPanel();
        panelTombol.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 10));
        panelTombol.setBackground(biruPoke);

        tombolBeli = new JButton("Beli Sekarang");
        tombolBeli.setBackground(hijauMuda);
        tombolBeli.setForeground(Color.WHITE);
        tombolBeli.setOpaque(true);
        tombolBeli.setBorderPainted(false);

        tombolReset = new JButton("Kosongkan Keranjang");
        tombolReset.setBackground(merahPoke);
        tombolReset.setForeground(Color.WHITE);
        tombolReset.setOpaque(true);
        tombolReset.setBorderPainted(false);

        panelTombol.add(tombolBeli);
        panelTombol.add(tombolReset);

        // panel utama (menggabungkan semua bagian)
        panelUtama = new JPanel();
        panelUtama.setLayout(new BorderLayout());
        panelUtama.add(panelAtas, BorderLayout.NORTH);
        panelUtama.add(panelProduk, BorderLayout.CENTER);
        panelUtama.add(panelKeranjang, BorderLayout.EAST);
        panelUtama.add(panelTombol, BorderLayout.SOUTH);
        frame.getContentPane().add(panelUtama);

        // menambahkan event listener ke tombol produk dan tombol aksi
        for (int i = 0; i < 6; i++) {
            tombolPack[i].addActionListener(this);
            tombolPack[i].addMouseListener(this);
        }
        tombolBeli.addActionListener(this);
        tombolReset.addActionListener(this);

        frame.setVisible(true);
    }

    // method main
    public static void main(String[] args) {
        new TokoKartuPokemon();
    }

    // method untuk mengupdate teks di keranjang
    public void tampilkanKeranjang() {
        String isi = "";
        total = 0;

        for (int i = 0; i < 6; i++) {
            if (jumlah[i] > 0) {
                int subtotal = hargaPack[i] * jumlah[i];
                isi = isi + namaPack[i] + "\n  " + jumlah[i] + " x " + hargaPack[i]
                        + " = Rp " + subtotal + "\n";
                total = total + subtotal;
            }
        }

        areaKeranjang.setText(isi);
        labelTotal.setText("Total: Rp " + total);
    }

    // method untuk mengembalikan semua ke awal
    public void resetKeranjang() {
        for (int i = 0; i < 6; i++) {
            jumlah[i] = 0;
        }
        textNama.setText("");
        comboMember.setSelectedIndex(0);
        tampilkanKeranjang();
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        // jika yang diklik adalah tombol produk kartu
        for (int i = 0; i < 6; i++) {
            if (e.getSource() == tombolPack[i]) {
                jumlah[i] = jumlah[i] + 1; // tambah jumlah pesanan
                tampilkanKeranjang();
            }
        }

        // jika tombol beli diklik
        if (e.getSource() == tombolBeli) {
            String nama = textNama.getText().trim();

            if (nama.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Isi nama pembeli dulu!",
                        "Peringatan", JOptionPane.WARNING_MESSAGE);
            } else if (total == 0) {
                JOptionPane.showMessageDialog(frame, "Keranjang masih kosong!",
                        "Peringatan", JOptionPane.WARNING_MESSAGE);
            } else {
                String member = (String) comboMember.getSelectedItem();
                JOptionPane.showMessageDialog(frame,
                        "Terima kasih, " + nama + " (" + member + ")!\n"
                        + "Kartu Pokemon kamu segera dikirim.\nTotal Bayar: Rp " + total,
                        "Pembelian Sukses", JOptionPane.INFORMATION_MESSAGE);
                resetKeranjang();
            }

        // jika tombol reset diklik
        } else if (e.getSource() == tombolReset) {
            resetKeranjang();
        }
    }

 
    @Override
    public void mouseEntered(MouseEvent e) {
        // saat kursor masuk ke atas tombol produk, warna jadi gelap sedikit
        JButton tombol = (JButton) e.getSource();
        tombol.setBackground(kuningGelap);
    }

    @Override
    public void mouseExited(MouseEvent e) {
        // saat kursor keluar dari tombol produk, warna kembali normal
        JButton tombol = (JButton) e.getSource();
        tombol.setBackground(kuningPoke);
    }

    @Override
    public void mouseClicked(MouseEvent e) {}

    @Override
    public void mousePressed(MouseEvent e) {}

    @Override
    public void mouseReleased(MouseEvent e) {}
}