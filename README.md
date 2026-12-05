# Kamus Mini — English to Indonesian

Aplikasi kamus desktop sederhana yang dibuat menggunakan **Java Swing** dan struktur data **`HashMap`**. Program ini merupakan implementasi tugas Struktur Data (Pertemuan 12).

## Daftar Anggota Kelompok
- Rahmat Hadi Wijaya - 202510370110171
- Raditya Putra Widiarso - 202510370110208

## Fitur

- Mencari terjemahan kosakata Bahasa Inggris ke Bahasa Indonesia.
- Menyimpan **120 kosakata** menggunakan `HashMap<String, String>`.
- Pencarian dapat dilakukan dengan tombol **Cari Kata** atau tombol **Enter**.
- Pencarian tidak membedakan huruf kapital dan huruf kecil.
- Menampilkan peringatan **"Kata tidak ada di kamus"** ketika `HashMap.get(k)` menghasilkan `null`.
- Menampilkan peringatan jika kolom pencarian kosong.
- Tombol **Bersihkan** untuk mengosongkan pencarian dan mengembalikan tampilan awal.

## Teknologi

- Java Development Kit (JDK)
- Java Swing (`javax.swing`)
- Java AWT (`java.awt`)
- `java.util.HashMap`
- Visual Studio Code (IDE yang digunakan)

## Struktur Folder

```text
KamusMini/
├── src/
│   └── KamusMini.java
├── screenshot/
│   ├── tampilan-awal.png
│   ├── hasil-pencarian.png
│   └── kata-tidak-ditemukan.png
└── README.md
```

> Folder `screenshot` disiapkan untuk dokumentasi. Tambahkan screenshot asli aplikasi setelah program dijalankan.

## Cara Menjalankan

Pastikan JDK sudah terpasang. Periksa melalui terminal:

```bash
java -version
javac -version
```

Buka terminal pada folder utama project, lalu jalankan:

**1. Kompilasi source code**

```bash
javac -encoding UTF-8 -d out src/KamusMini.java
```

**2. Jalankan aplikasi**

```bash
java -cp out KamusMini
```

## Implementasi HashMap

Program menggunakan deklarasi:

```java
private final HashMap<String, String> kamus = new HashMap<>();
```

- **Key (`String`)**: kata dalam Bahasa Inggris.
- **Value (`String`)**: arti kata dalam Bahasa Indonesia.

Contoh penambahan data:

```java
kamus.put("beautiful", "cantik / indah");
kamus.put("computer", "komputer");
```

Contoh pencarian data:

```java
String arti = kamus.get(kata);

if (arti == null) {
    JOptionPane.showMessageDialog(
        this,
        "Kata tidak ada di kamus",
        "Peringatan",
        JOptionPane.WARNING_MESSAGE
    );
} else {
    labelArti.setText(arti);
}
```

Method `put(key, value)` digunakan untuk menyimpan pasangan data. Method `get(key)` digunakan untuk mengambil Value berdasarkan Key. Jika Key tidak ditemukan, `get(key)` mengembalikan `null`, lalu program menampilkan peringatan sesuai spesifikasi tugas.

## Pengujian

| No. | Input | Hasil yang diharapkan |
|---|---|---|
| 1 | `beautiful` | `cantik / indah` |
| 2 | `computer` | `komputer` |
| 3 | `ability` | `kemampuan` |
| 4 | `BEAUTIFUL` | `cantik / indah` |
| 5 | `university` | Peringatan `Kata tidak ada di kamus` |
| 6 | Input kosong | Peringatan untuk memasukkan kata |

## Dokumentasi Tampilan

Berikut adalah dokumentasi tampilan dari program Kamus Mini.

### Tampilan awal

![Tampilan awal aplikasi](ScreenShot/tampilan-awal.png)

### Hasil pencarian

![Hasil pencarian](ScreenShot/hasil-pencarian.png)

### Kata tidak ditemukan

![Peringatan kata tidak ditemukan](ScreenShot/kata-tidak-ditemukan.png)

## Informasi Tugas

- Mata kuliah: Struktur Data
- Materi: HashMap
- Tugas: Kamus Mini
- Arah terjemahan: Inggris → Indonesia

---

Dibuat untuk memenuhi tugas mata kuliah Struktur Data.

