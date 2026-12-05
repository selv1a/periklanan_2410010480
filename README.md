# Aplikasi Periklanan

Aplikasi desktop berbasis **Java Swing** untuk mengelola pemesanan iklan (misalnya iklan radio): data pelanggan, bentuk iklan, waktu dan jam tayang, order, kontrak, sampai konfirmasi pembayaran. Data disimpan di database **MySQL** melalui JDBC dan dibuat dengan **NetBeans**.

| | |
|---|---|
| Nama | Selvia Maharani |
| NPM | 2410010480 |
| Kelas | 5E TI REG BJM |
| Topik | Periklanan |

## Fitur

- CRUD (simpan, ubah, hapus, tampil) untuk **8 data**: User, Iklan, Waktu Tayang, Jam Tayang, Orders, Detail Order, Kontrak, dan Konfirmasi.
- Menu utama yang membuka tiap form data.
- Tabel di setiap form langsung diperbarui setelah simpan, ubah, atau hapus.
- Form terisi otomatis dengan **klik baris tabel** atau dengan **mengetik ID** pada kolom ID.
- Validasi isian kosong dan format angka, tanggal, serta jam.
- Deteksi data duplikasi saat menyimpan.
- Pesan yang mudah dipahami saat data tidak bisa dihapus karena masih dipakai tabel lain, atau saat ID induk belum ada.

## Teknologi

- Java dan Swing (NetBeans GUI Builder)
- JDBC dengan `mysql-connector-java-5.1.23`
- MySQL / MariaDB (bisa lewat XAMPP)

## Struktur proyek

```
periklanan_2410010480/
├── src/
│   ├── CRUD/CRUD.java                       koneksi database dan semua perintah CRUD
│   ├── frame/                               form (JFrame): frameUtama, frameUser, frameIklan,
│   │                                        frameWaktuTayang, frameJamTayang, frameOrders,
│   │                                        frameDetailOrder, frameKontrak, frameKonfirmasi
│   └── periklanan_2410010480/
│       └── Periklanan_2410010480.java       kelas utama (main)
├── lib/                                     mysql-connector-java-5.1.23-bin.jar
├── database/
│   └── periklanan_2410010480.sql            struktur dan data database
└── nbproject/                               pengaturan proyek NetBeans
```

## Database

Nama database: **`periklanan_2410010480`**

| Tabel | Kolom |
|---|---|
| `user` | id_user, nama_user, alamat, username, password, level, jenis_promosi |
| `iklan` | id_iklan, bentuk_iklan, durasi, ket |
| `waktutayang` | id_waktutayang, jenis_waktu |
| `jamtayang` | id_jamtayang, id_waktutayang, jam |
| `orders` | id_order, id_user, id_iklan, id_waktutayang, tgl_order, lama_kontrak, awal_siar |
| `detail_order` | id_detailorder, id_order, id_jamtayang |
| `kontrak` | id_kontrak, id_user, mulai_siar, akhir_siar, status |
| `konfirmasi` | id_konfirmasi, id_kontrak, id_order, id_user, bukti_konfirmasi |

Kolom `id_...` yang mengacu ke tabel lain (misalnya `orders.id_user`) harus sudah ada di tabel induknya.

## Cara menjalankan

1. Pasang **JDK**, **NetBeans**, dan **XAMPP** (atau MySQL).
2. Jalankan **MySQL** dari XAMPP Control Panel.
3. Buka phpMyAdmin, buat database `periklanan_2410010480`, lalu **Import** file `database/periklanan_2410010480.sql`.
4. Buka NetBeans, pilih **File → Open Project**, lalu pilih folder proyek ini.
5. Pastikan library `mysql-connector-java-5.1.23-bin.jar` terpasang: klik kanan **Libraries → Add JAR/Folder**, pilih jar di folder `lib`.
6. Sesuaikan pengaturan koneksi di `src/CRUD/CRUD.java` bila perlu:
   ```java
   private String username = "root";
   private String password = "";
   private String urlDatabase = "jdbc:mysql://localhost:3306/periklanan_2410010480";
   ```
7. Jalankan proyek (tombol **Run** atau F6). Kelas utamanya `periklanan_2410010480.Periklanan_2410010480`.

## Cara memakai

**Urutan mengisi data.** Karena sebagian tabel mengacu ke tabel lain, isi dengan urutan ini:

1. User, Iklan, dan Waktu Tayang
2. Jam Tayang (butuh Waktu Tayang)
3. Orders (butuh User, Iklan, Waktu Tayang)
4. Detail Order (butuh Orders dan Jam Tayang) dan Kontrak (butuh User)
5. Konfirmasi (butuh Kontrak, Orders, dan User)

**Tombol di tiap form**

- **Simpan**: isi semua kolom (kolom ID tidak perlu), lalu klik Simpan. ID dibuat otomatis oleh database.
- **Ubah**: pilih baris di tabel (atau ketik ID), ubah isiannya, lalu klik Ubah.
- **Hapus**: pilih baris di tabel (atau ketik ID), lalu klik Hapus.

**Format isian**

| Isian | Format | Contoh |
|---|---|---|
| Tanggal | `yyyy-mm-dd` | `2026-10-10` |
| Jam | `hh:mm` atau `hh:mm:ss` | `10:00` |
| ID dan angka | hanya digit | `1` |

## Catatan

- Aplikasi ini dibuat untuk latihan praktikum, jadi password disimpan dan ditampilkan apa adanya (tidak dienkripsi).
