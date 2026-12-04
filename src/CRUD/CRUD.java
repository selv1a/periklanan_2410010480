package CRUD;

import java.sql.*;
import javax.swing.JOptionPane;

public class CRUD {

    private String username = "root";
    private String password = "";
    private String urlDatabase = "jdbc:mysql://localhost:3306/periklanan_2410010480";
    public Connection koneksidb;
    public String VAR_ID_USER,VAR_NAMA_USER,VAR_ALAMAT,VAR_USERNAME,VAR_PASSWORD,VAR_LEVEL,VAR_JENIS_PROMOSI=null;
    public String VAR_ID_IKLAN,VAR_BENTUK_IKLAN,VAR_DURASI,VAR_KET=null;
    public String VAR_ID_WAKTUTAYANG,VAR_JENIS_WAKTU=null;
    public String VAR_ID_JAMTAYANG,VAR_JAM=null;
    public String VAR_ID_ORDER,VAR_TGL_ORDER,VAR_LAMA_KONTRAK,VAR_AWAL_SIAR=null;
    public String VAR_ID_DETAILORDER=null;
    public String VAR_ID_KONTRAK,VAR_MULAI_SIAR,VAR_AKHIR_SIAR,VAR_STATUS=null;
    public String VAR_ID_KONFIRMASI,VAR_BUKTI_KONFIRMASI=null;
    public boolean DUPLIKASI=false;

    public CRUD() {
        try {
            Driver driverku = new com.mysql.jdbc.Driver();
            DriverManager.registerDriver(driverku);
            this.koneksidb = DriverManager.getConnection(this.urlDatabase, this.username, this.password);
            System.out.print("database terkoneksi ");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public CRUD(String username, String password) {
        try {
            Driver driverku = new com.mysql.jdbc.Driver();
            DriverManager.registerDriver(driverku);
            this.koneksidb = DriverManager.getConnection(this.urlDatabase, username, password);
            System.out.print("database terkoneksi ");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // ===================== user =====================
    public void simpanUser(String namaUser, String alamat, String username, String password, String level, String jenisPromosi) {
        try {
            String sqlSimpan = "insert into user (nama_user, alamat, username, password, level, jenis_promosi) "
                    + "values(?,?,?,?,?,?)";

            String duplikasi = "SELECT * FROM user WHERE username = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, username);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_ID_USER = data.getString("id_user");
                this.VAR_NAMA_USER = data.getString("nama_user");
                this.VAR_ALAMAT = data.getString("alamat");
                this.VAR_USERNAME = data.getString("username");
                this.VAR_PASSWORD = data.getString("password");
                this.VAR_LEVEL = data.getString("level");
                this.VAR_JENIS_PROMOSI = data.getString("jenis_promosi");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setString(1, namaUser);
                perintah.setString(2, alamat);
                perintah.setString(3, username);
                perintah.setString(4, password);
                perintah.setString(5, level);
                perintah.setString(6, jenisPromosi);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
            }

        } catch (Exception e) {
            pesanError(e);
        }
    }

    public void saveUser(String namaUser, String alamat, String username, String password, String level, String jenisPromosi) {
        try {
            String sql = "INSERT INTO user (nama_user,alamat,username,password,level,jenis_promosi) value"
                    + "('" + namaUser + "', '" + alamat + "', '" + username + "', '" + password + "', '" + level + "', '" + jenisPromosi + "')";
            Statement stm = this.koneksidb.createStatement();
            stm.execute(sql);
            JOptionPane.showMessageDialog(null, "data berhasil disimpan");
        } catch (Exception e) {
            pesanError(e);
        }
    }

    public void ubahUser(int idUser, String namaUser, String alamat, String username, String password, String level, String jenisPromosi) {
        try {
            String sqlUbah = "update user set nama_user=?, alamat=?, username=?, password=?, level=?, jenis_promosi=? "
                    + "where id_user=?";

            String duplikasi = "SELECT * FROM user WHERE id_user = ? AND nama_user = ? AND alamat = ? AND username = ? AND password = ? AND level = ? AND jenis_promosi = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setInt(1, idUser);
            cekduplikasi.setString(2, namaUser);
            cekduplikasi.setString(3, alamat);
            cekduplikasi.setString(4, username);
            cekduplikasi.setString(5, password);
            cekduplikasi.setString(6, level);
            cekduplikasi.setString(7, jenisPromosi);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_ID_USER = data.getString("id_user");
                this.VAR_NAMA_USER = data.getString("nama_user");
                this.VAR_ALAMAT = data.getString("alamat");
                this.VAR_USERNAME = data.getString("username");
                this.VAR_PASSWORD = data.getString("password");
                this.VAR_LEVEL = data.getString("level");
                this.VAR_JENIS_PROMOSI = data.getString("jenis_promosi");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
                perintah.setString(1, namaUser);
                perintah.setString(2, alamat);
                perintah.setString(3, username);
                perintah.setString(4, password);
                perintah.setString(5, level);
                perintah.setString(6, jenisPromosi);
                perintah.setInt(7, idUser);
                int jumlah = perintah.executeUpdate();
                if (jumlah > 0) {
                    JOptionPane.showMessageDialog(null, "data berhasil diubah");
                } else {
                    JOptionPane.showMessageDialog(null, "data tidak ditemukan");
                }
            }
        } catch (Exception e) {
            pesanError(e);
        }
    }

    public void hapusUser(int idUser) {
        try {
            String sqlHapus = "delete from user where id_user = ?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setInt(1, idUser);
            int jumlah = perintah.executeUpdate();
            if (jumlah > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil dihapus");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }

        } catch (Exception e) {
            pesanError(e);
        }
    }

    public void tampilUser() {
        try {
            String sqlTampil = "select * from user";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlTampil);
            ResultSet hasil = perintah.executeQuery();

            System.out.println("=== Data User ===");
            while (hasil.next()) {
                System.out.println(
                        "Id User: " + hasil.getString("id_user")
                        + " | Nama: " + hasil.getString("nama_user")
                        + " | Alamat: " + hasil.getString("alamat")
                        + " | Username: " + hasil.getString("username")
                        + " | Password: " + hasil.getString("password")
                        + " | Level: " + hasil.getString("level")
                        + " | Jenis Promosi: " + hasil.getString("jenis_promosi")
                );
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // ===================== iklan =====================
    public void simpanIklan(String bentukIklan, String durasi, String ket) {
        try {
            String sqlSimpan = "insert into iklan (bentuk_iklan, durasi, ket) "
                    + "values(?,?,?)";

            String duplikasi = "SELECT * FROM iklan WHERE bentuk_iklan = ? AND durasi = ? AND ket = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, bentukIklan);
            cekduplikasi.setString(2, durasi);
            cekduplikasi.setString(3, ket);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_ID_IKLAN = data.getString("id_iklan");
                this.VAR_BENTUK_IKLAN = data.getString("bentuk_iklan");
                this.VAR_DURASI = data.getString("durasi");
                this.VAR_KET = data.getString("ket");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setString(1, bentukIklan);
                perintah.setString(2, durasi);
                perintah.setString(3, ket);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
            }

        } catch (Exception e) {
            pesanError(e);
        }
    }

    public void saveIklan(String bentukIklan, String durasi, String ket) {
        try {
            String sql = "INSERT INTO iklan (bentuk_iklan,durasi,ket) value"
                    + "('" + bentukIklan + "', '" + durasi + "', '" + ket + "')";
            Statement stm = this.koneksidb.createStatement();
            stm.execute(sql);
            JOptionPane.showMessageDialog(null, "data berhasil disimpan");
        } catch (Exception e) {
            pesanError(e);
        }
    }

    public void ubahIklan(int idIklan, String bentukIklan, String durasi, String ket) {
        try {
            String sqlUbah = "update iklan set bentuk_iklan=?, durasi=?, ket=? "
                    + "where id_iklan=?";

            String duplikasi = "SELECT * FROM iklan WHERE id_iklan = ? AND bentuk_iklan = ? AND durasi = ? AND ket = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setInt(1, idIklan);
            cekduplikasi.setString(2, bentukIklan);
            cekduplikasi.setString(3, durasi);
            cekduplikasi.setString(4, ket);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_ID_IKLAN = data.getString("id_iklan");
                this.VAR_BENTUK_IKLAN = data.getString("bentuk_iklan");
                this.VAR_DURASI = data.getString("durasi");
                this.VAR_KET = data.getString("ket");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
                perintah.setString(1, bentukIklan);
                perintah.setString(2, durasi);
                perintah.setString(3, ket);
                perintah.setInt(4, idIklan);
                int jumlah = perintah.executeUpdate();
                if (jumlah > 0) {
                    JOptionPane.showMessageDialog(null, "data berhasil diubah");
                } else {
                    JOptionPane.showMessageDialog(null, "data tidak ditemukan");
                }
            }
        } catch (Exception e) {
            pesanError(e);
        }
    }

    public void hapusIklan(int idIklan) {
        try {
            String sqlHapus = "delete from iklan where id_iklan = ?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setInt(1, idIklan);
            int jumlah = perintah.executeUpdate();
            if (jumlah > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil dihapus");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }

        } catch (Exception e) {
            pesanError(e);
        }
    }

    public void tampilIklan() {
        try {
            String sqlTampil = "select * from iklan";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlTampil);
            ResultSet hasil = perintah.executeQuery();

            System.out.println("=== Data Iklan ===");
            while (hasil.next()) {
                System.out.println(
                        "Id Iklan: " + hasil.getString("id_iklan")
                        + " | Bentuk Iklan: " + hasil.getString("bentuk_iklan")
                        + " | Durasi: " + hasil.getString("durasi")
                        + " | Keterangan: " + hasil.getString("ket")
                );
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // ===================== waktutayang =====================
    public void simpanWaktuTayang(String jenisWaktu) {
        try {
            String sqlSimpan = "insert into waktutayang (jenis_waktu) "
                    + "values(?)";

            String duplikasi = "SELECT * FROM waktutayang WHERE jenis_waktu = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, jenisWaktu);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_ID_WAKTUTAYANG = data.getString("id_waktutayang");
                this.VAR_JENIS_WAKTU = data.getString("jenis_waktu");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setString(1, jenisWaktu);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
            }

        } catch (Exception e) {
            pesanError(e);
        }
    }

    public void saveWaktuTayang(String jenisWaktu) {
        try {
            String sql = "INSERT INTO waktutayang (jenis_waktu) value"
                    + "('" + jenisWaktu + "')";
            Statement stm = this.koneksidb.createStatement();
            stm.execute(sql);
            JOptionPane.showMessageDialog(null, "data berhasil disimpan");
        } catch (Exception e) {
            pesanError(e);
        }
    }

    public void ubahWaktuTayang(int idWaktutayang, String jenisWaktu) {
        try {
            String sqlUbah = "update waktutayang set jenis_waktu=? "
                    + "where id_waktutayang=?";

            String duplikasi = "SELECT * FROM waktutayang WHERE id_waktutayang = ? AND jenis_waktu = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setInt(1, idWaktutayang);
            cekduplikasi.setString(2, jenisWaktu);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_ID_WAKTUTAYANG = data.getString("id_waktutayang");
                this.VAR_JENIS_WAKTU = data.getString("jenis_waktu");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
                perintah.setString(1, jenisWaktu);
                perintah.setInt(2, idWaktutayang);
                int jumlah = perintah.executeUpdate();
                if (jumlah > 0) {
                    JOptionPane.showMessageDialog(null, "data berhasil diubah");
                } else {
                    JOptionPane.showMessageDialog(null, "data tidak ditemukan");
                }
            }
        } catch (Exception e) {
            pesanError(e);
        }
    }

    public void hapusWaktuTayang(int idWaktutayang) {
        try {
            String sqlHapus = "delete from waktutayang where id_waktutayang = ?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setInt(1, idWaktutayang);
            int jumlah = perintah.executeUpdate();
            if (jumlah > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil dihapus");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }

        } catch (Exception e) {
            pesanError(e);
        }
    }

    public void tampilWaktuTayang() {
        try {
            String sqlTampil = "select * from waktutayang";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlTampil);
            ResultSet hasil = perintah.executeQuery();

            System.out.println("=== Data Waktu Tayang ===");
            while (hasil.next()) {
                System.out.println(
                        "Id Waktu Tayang: " + hasil.getString("id_waktutayang")
                        + " | Jenis Waktu: " + hasil.getString("jenis_waktu")
                );
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // ===================== jamtayang =====================
    public void simpanJamTayang(int idWaktutayang, Time jam) {
        try {
            String sqlSimpan = "insert into jamtayang (id_waktutayang, jam) "
                    + "values(?,?)";

            String duplikasi = "SELECT * FROM jamtayang WHERE id_waktutayang = ? AND jam = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setInt(1, idWaktutayang);
            cekduplikasi.setTime(2, jam);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_ID_JAMTAYANG = data.getString("id_jamtayang");
                this.VAR_ID_WAKTUTAYANG = data.getString("id_waktutayang");
                this.VAR_JAM = data.getString("jam");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setInt(1, idWaktutayang);
                perintah.setTime(2, jam);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
            }

        } catch (Exception e) {
            pesanError(e);
        }
    }

    public void saveJamTayang(int idWaktutayang, Time jam) {
        try {
            String sql = "INSERT INTO jamtayang (id_waktutayang,jam) value"
                    + "('" + idWaktutayang + "', '" + jam + "')";
            Statement stm = this.koneksidb.createStatement();
            stm.execute(sql);
            JOptionPane.showMessageDialog(null, "data berhasil disimpan");
        } catch (Exception e) {
            pesanError(e);
        }
    }

    public void ubahJamTayang(int idJamtayang, int idWaktutayang, Time jam) {
        try {
            String sqlUbah = "update jamtayang set id_waktutayang=?, jam=? "
                    + "where id_jamtayang=?";

            String duplikasi = "SELECT * FROM jamtayang WHERE id_jamtayang = ? AND id_waktutayang = ? AND jam = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setInt(1, idJamtayang);
            cekduplikasi.setInt(2, idWaktutayang);
            cekduplikasi.setTime(3, jam);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_ID_JAMTAYANG = data.getString("id_jamtayang");
                this.VAR_ID_WAKTUTAYANG = data.getString("id_waktutayang");
                this.VAR_JAM = data.getString("jam");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
                perintah.setInt(1, idWaktutayang);
                perintah.setTime(2, jam);
                perintah.setInt(3, idJamtayang);
                int jumlah = perintah.executeUpdate();
                if (jumlah > 0) {
                    JOptionPane.showMessageDialog(null, "data berhasil diubah");
                } else {
                    JOptionPane.showMessageDialog(null, "data tidak ditemukan");
                }
            }
        } catch (Exception e) {
            pesanError(e);
        }
    }

    public void hapusJamTayang(int idJamtayang) {
        try {
            String sqlHapus = "delete from jamtayang where id_jamtayang = ?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setInt(1, idJamtayang);
            int jumlah = perintah.executeUpdate();
            if (jumlah > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil dihapus");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }

        } catch (Exception e) {
            pesanError(e);
        }
    }

    public void tampilJamTayang() {
        try {
            String sqlTampil = "select * from jamtayang";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlTampil);
            ResultSet hasil = perintah.executeQuery();

            System.out.println("=== Data Jam Tayang ===");
            while (hasil.next()) {
                System.out.println(
                        "Id Jam Tayang: " + hasil.getString("id_jamtayang")
                        + " | Id Waktu Tayang: " + hasil.getString("id_waktutayang")
                        + " | Jam: " + hasil.getString("jam")
                );
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // ===================== orders =====================
    public void simpanOrders(int idUser, int idIklan, int idWaktutayang, Date tglOrder, int lamaKontrak, Date awalSiar) {
        try {
            String sqlSimpan = "insert into orders (id_user, id_iklan, id_waktutayang, tgl_order, lama_kontrak, awal_siar) "
                    + "values(?,?,?,?,?,?)";

            String duplikasi = "SELECT * FROM orders WHERE id_user = ? AND id_iklan = ? AND id_waktutayang = ? AND tgl_order = ? AND lama_kontrak = ? AND awal_siar = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setInt(1, idUser);
            cekduplikasi.setInt(2, idIklan);
            cekduplikasi.setInt(3, idWaktutayang);
            cekduplikasi.setDate(4, tglOrder);
            cekduplikasi.setInt(5, lamaKontrak);
            cekduplikasi.setDate(6, awalSiar);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_ID_ORDER = data.getString("id_order");
                this.VAR_ID_USER = data.getString("id_user");
                this.VAR_ID_IKLAN = data.getString("id_iklan");
                this.VAR_ID_WAKTUTAYANG = data.getString("id_waktutayang");
                this.VAR_TGL_ORDER = data.getString("tgl_order");
                this.VAR_LAMA_KONTRAK = data.getString("lama_kontrak");
                this.VAR_AWAL_SIAR = data.getString("awal_siar");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setInt(1, idUser);
                perintah.setInt(2, idIklan);
                perintah.setInt(3, idWaktutayang);
                perintah.setDate(4, tglOrder);
                perintah.setInt(5, lamaKontrak);
                perintah.setDate(6, awalSiar);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
            }

        } catch (Exception e) {
            pesanError(e);
        }
    }

    public void saveOrders(int idUser, int idIklan, int idWaktutayang, Date tglOrder, int lamaKontrak, Date awalSiar) {
        try {
            String sql = "INSERT INTO orders (id_user,id_iklan,id_waktutayang,tgl_order,lama_kontrak,awal_siar) value"
                    + "('" + idUser + "', '" + idIklan + "', '" + idWaktutayang + "', '" + tglOrder + "', '" + lamaKontrak + "', '" + awalSiar + "')";
            Statement stm = this.koneksidb.createStatement();
            stm.execute(sql);
            JOptionPane.showMessageDialog(null, "data berhasil disimpan");
        } catch (Exception e) {
            pesanError(e);
        }
    }

    public void ubahOrders(int idOrder, int idUser, int idIklan, int idWaktutayang, Date tglOrder, int lamaKontrak, Date awalSiar) {
        try {
            String sqlUbah = "update orders set id_user=?, id_iklan=?, id_waktutayang=?, tgl_order=?, lama_kontrak=?, awal_siar=? "
                    + "where id_order=?";

            String duplikasi = "SELECT * FROM orders WHERE id_order = ? AND id_user = ? AND id_iklan = ? AND id_waktutayang = ? AND tgl_order = ? AND lama_kontrak = ? AND awal_siar = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setInt(1, idOrder);
            cekduplikasi.setInt(2, idUser);
            cekduplikasi.setInt(3, idIklan);
            cekduplikasi.setInt(4, idWaktutayang);
            cekduplikasi.setDate(5, tglOrder);
            cekduplikasi.setInt(6, lamaKontrak);
            cekduplikasi.setDate(7, awalSiar);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_ID_ORDER = data.getString("id_order");
                this.VAR_ID_USER = data.getString("id_user");
                this.VAR_ID_IKLAN = data.getString("id_iklan");
                this.VAR_ID_WAKTUTAYANG = data.getString("id_waktutayang");
                this.VAR_TGL_ORDER = data.getString("tgl_order");
                this.VAR_LAMA_KONTRAK = data.getString("lama_kontrak");
                this.VAR_AWAL_SIAR = data.getString("awal_siar");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
                perintah.setInt(1, idUser);
                perintah.setInt(2, idIklan);
                perintah.setInt(3, idWaktutayang);
                perintah.setDate(4, tglOrder);
                perintah.setInt(5, lamaKontrak);
                perintah.setDate(6, awalSiar);
                perintah.setInt(7, idOrder);
                int jumlah = perintah.executeUpdate();
                if (jumlah > 0) {
                    JOptionPane.showMessageDialog(null, "data berhasil diubah");
                } else {
                    JOptionPane.showMessageDialog(null, "data tidak ditemukan");
                }
            }
        } catch (Exception e) {
            pesanError(e);
        }
    }

    public void hapusOrders(int idOrder) {
        try {
            String sqlHapus = "delete from orders where id_order = ?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setInt(1, idOrder);
            int jumlah = perintah.executeUpdate();
            if (jumlah > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil dihapus");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }

        } catch (Exception e) {
            pesanError(e);
        }
    }

    public void tampilOrders() {
        try {
            String sqlTampil = "select * from orders";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlTampil);
            ResultSet hasil = perintah.executeQuery();

            System.out.println("=== Data Orders ===");
            while (hasil.next()) {
                System.out.println(
                        "Id Order: " + hasil.getString("id_order")
                        + " | Id User: " + hasil.getString("id_user")
                        + " | Id Iklan: " + hasil.getString("id_iklan")
                        + " | Id Waktu Tayang: " + hasil.getString("id_waktutayang")
                        + " | Tanggal Order: " + hasil.getString("tgl_order")
                        + " | Lama Kontrak: " + hasil.getString("lama_kontrak")
                        + " | Awal Siar: " + hasil.getString("awal_siar")
                );
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // ===================== detail_order =====================
    public void simpanDetailOrder(int idOrder, int idJamtayang) {
        try {
            String sqlSimpan = "insert into detail_order (id_order, id_jamtayang) "
                    + "values(?,?)";

            String duplikasi = "SELECT * FROM detail_order WHERE id_order = ? AND id_jamtayang = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setInt(1, idOrder);
            cekduplikasi.setInt(2, idJamtayang);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_ID_DETAILORDER = data.getString("id_detailorder");
                this.VAR_ID_ORDER = data.getString("id_order");
                this.VAR_ID_JAMTAYANG = data.getString("id_jamtayang");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setInt(1, idOrder);
                perintah.setInt(2, idJamtayang);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
            }

        } catch (Exception e) {
            pesanError(e);
        }
    }

    public void saveDetailOrder(int idOrder, int idJamtayang) {
        try {
            String sql = "INSERT INTO detail_order (id_order,id_jamtayang) value"
                    + "('" + idOrder + "', '" + idJamtayang + "')";
            Statement stm = this.koneksidb.createStatement();
            stm.execute(sql);
            JOptionPane.showMessageDialog(null, "data berhasil disimpan");
        } catch (Exception e) {
            pesanError(e);
        }
    }

    public void ubahDetailOrder(int idDetailorder, int idOrder, int idJamtayang) {
        try {
            String sqlUbah = "update detail_order set id_order=?, id_jamtayang=? "
                    + "where id_detailorder=?";

            String duplikasi = "SELECT * FROM detail_order WHERE id_detailorder = ? AND id_order = ? AND id_jamtayang = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setInt(1, idDetailorder);
            cekduplikasi.setInt(2, idOrder);
            cekduplikasi.setInt(3, idJamtayang);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_ID_DETAILORDER = data.getString("id_detailorder");
                this.VAR_ID_ORDER = data.getString("id_order");
                this.VAR_ID_JAMTAYANG = data.getString("id_jamtayang");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
                perintah.setInt(1, idOrder);
                perintah.setInt(2, idJamtayang);
                perintah.setInt(3, idDetailorder);
                int jumlah = perintah.executeUpdate();
                if (jumlah > 0) {
                    JOptionPane.showMessageDialog(null, "data berhasil diubah");
                } else {
                    JOptionPane.showMessageDialog(null, "data tidak ditemukan");
                }
            }
        } catch (Exception e) {
            pesanError(e);
        }
    }

    public void hapusDetailOrder(int idDetailorder) {
        try {
            String sqlHapus = "delete from detail_order where id_detailorder = ?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setInt(1, idDetailorder);
            int jumlah = perintah.executeUpdate();
            if (jumlah > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil dihapus");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }

        } catch (Exception e) {
            pesanError(e);
        }
    }

    public void tampilDetailOrder() {
        try {
            String sqlTampil = "select * from detail_order";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlTampil);
            ResultSet hasil = perintah.executeQuery();

            System.out.println("=== Data Detail Order ===");
            while (hasil.next()) {
                System.out.println(
                        "Id Detail Order: " + hasil.getString("id_detailorder")
                        + " | Id Order: " + hasil.getString("id_order")
                        + " | Id Jam Tayang: " + hasil.getString("id_jamtayang")
                );
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // ===================== kontrak =====================
    public void simpanKontrak(int idUser, Date mulaiSiar, Date akhirSiar, String status) {
        try {
            String sqlSimpan = "insert into kontrak (id_user, mulai_siar, akhir_siar, status) "
                    + "values(?,?,?,?)";

            String duplikasi = "SELECT * FROM kontrak WHERE id_user = ? AND mulai_siar = ? AND akhir_siar = ? AND status = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setInt(1, idUser);
            cekduplikasi.setDate(2, mulaiSiar);
            cekduplikasi.setDate(3, akhirSiar);
            cekduplikasi.setString(4, status);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_ID_KONTRAK = data.getString("id_kontrak");
                this.VAR_ID_USER = data.getString("id_user");
                this.VAR_MULAI_SIAR = data.getString("mulai_siar");
                this.VAR_AKHIR_SIAR = data.getString("akhir_siar");
                this.VAR_STATUS = data.getString("status");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setInt(1, idUser);
                perintah.setDate(2, mulaiSiar);
                perintah.setDate(3, akhirSiar);
                perintah.setString(4, status);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
            }

        } catch (Exception e) {
            pesanError(e);
        }
    }

    public void saveKontrak(int idUser, Date mulaiSiar, Date akhirSiar, String status) {
        try {
            String sql = "INSERT INTO kontrak (id_user,mulai_siar,akhir_siar,status) value"
                    + "('" + idUser + "', '" + mulaiSiar + "', '" + akhirSiar + "', '" + status + "')";
            Statement stm = this.koneksidb.createStatement();
            stm.execute(sql);
            JOptionPane.showMessageDialog(null, "data berhasil disimpan");
        } catch (Exception e) {
            pesanError(e);
        }
    }

    public void ubahKontrak(int idKontrak, int idUser, Date mulaiSiar, Date akhirSiar, String status) {
        try {
            String sqlUbah = "update kontrak set id_user=?, mulai_siar=?, akhir_siar=?, status=? "
                    + "where id_kontrak=?";

            String duplikasi = "SELECT * FROM kontrak WHERE id_kontrak = ? AND id_user = ? AND mulai_siar = ? AND akhir_siar = ? AND status = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setInt(1, idKontrak);
            cekduplikasi.setInt(2, idUser);
            cekduplikasi.setDate(3, mulaiSiar);
            cekduplikasi.setDate(4, akhirSiar);
            cekduplikasi.setString(5, status);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_ID_KONTRAK = data.getString("id_kontrak");
                this.VAR_ID_USER = data.getString("id_user");
                this.VAR_MULAI_SIAR = data.getString("mulai_siar");
                this.VAR_AKHIR_SIAR = data.getString("akhir_siar");
                this.VAR_STATUS = data.getString("status");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
                perintah.setInt(1, idUser);
                perintah.setDate(2, mulaiSiar);
                perintah.setDate(3, akhirSiar);
                perintah.setString(4, status);
                perintah.setInt(5, idKontrak);
                int jumlah = perintah.executeUpdate();
                if (jumlah > 0) {
                    JOptionPane.showMessageDialog(null, "data berhasil diubah");
                } else {
                    JOptionPane.showMessageDialog(null, "data tidak ditemukan");
                }
            }
        } catch (Exception e) {
            pesanError(e);
        }
    }

    public void hapusKontrak(int idKontrak) {
        try {
            String sqlHapus = "delete from kontrak where id_kontrak = ?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setInt(1, idKontrak);
            int jumlah = perintah.executeUpdate();
            if (jumlah > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil dihapus");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }

        } catch (Exception e) {
            pesanError(e);
        }
    }

    public void tampilKontrak() {
        try {
            String sqlTampil = "select * from kontrak";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlTampil);
            ResultSet hasil = perintah.executeQuery();

            System.out.println("=== Data Kontrak ===");
            while (hasil.next()) {
                System.out.println(
                        "Id Kontrak: " + hasil.getString("id_kontrak")
                        + " | Id User: " + hasil.getString("id_user")
                        + " | Mulai Siar: " + hasil.getString("mulai_siar")
                        + " | Akhir Siar: " + hasil.getString("akhir_siar")
                        + " | Status: " + hasil.getString("status")
                );
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // ===================== konfirmasi =====================
    public void simpanKonfirmasi(int idKontrak, int idOrder, int idUser, String buktiKonfirmasi) {
        try {
            String sqlSimpan = "insert into konfirmasi (id_kontrak, id_order, id_user, bukti_konfirmasi) "
                    + "values(?,?,?,?)";

            String duplikasi = "SELECT * FROM konfirmasi WHERE id_kontrak = ? AND id_order = ? AND id_user = ? AND bukti_konfirmasi = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setInt(1, idKontrak);
            cekduplikasi.setInt(2, idOrder);
            cekduplikasi.setInt(3, idUser);
            cekduplikasi.setString(4, buktiKonfirmasi);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_ID_KONFIRMASI = data.getString("id_konfirmasi");
                this.VAR_ID_KONTRAK = data.getString("id_kontrak");
                this.VAR_ID_ORDER = data.getString("id_order");
                this.VAR_ID_USER = data.getString("id_user");
                this.VAR_BUKTI_KONFIRMASI = data.getString("bukti_konfirmasi");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setInt(1, idKontrak);
                perintah.setInt(2, idOrder);
                perintah.setInt(3, idUser);
                perintah.setString(4, buktiKonfirmasi);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
            }

        } catch (Exception e) {
            pesanError(e);
        }
    }

    public void saveKonfirmasi(int idKontrak, int idOrder, int idUser, String buktiKonfirmasi) {
        try {
            String sql = "INSERT INTO konfirmasi (id_kontrak,id_order,id_user,bukti_konfirmasi) value"
                    + "('" + idKontrak + "', '" + idOrder + "', '" + idUser + "', '" + buktiKonfirmasi + "')";
            Statement stm = this.koneksidb.createStatement();
            stm.execute(sql);
            JOptionPane.showMessageDialog(null, "data berhasil disimpan");
        } catch (Exception e) {
            pesanError(e);
        }
    }

    public void ubahKonfirmasi(int idKonfirmasi, int idKontrak, int idOrder, int idUser, String buktiKonfirmasi) {
        try {
            String sqlUbah = "update konfirmasi set id_kontrak=?, id_order=?, id_user=?, bukti_konfirmasi=? "
                    + "where id_konfirmasi=?";

            String duplikasi = "SELECT * FROM konfirmasi WHERE id_konfirmasi = ? AND id_kontrak = ? AND id_order = ? AND id_user = ? AND bukti_konfirmasi = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setInt(1, idKonfirmasi);
            cekduplikasi.setInt(2, idKontrak);
            cekduplikasi.setInt(3, idOrder);
            cekduplikasi.setInt(4, idUser);
            cekduplikasi.setString(5, buktiKonfirmasi);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_ID_KONFIRMASI = data.getString("id_konfirmasi");
                this.VAR_ID_KONTRAK = data.getString("id_kontrak");
                this.VAR_ID_ORDER = data.getString("id_order");
                this.VAR_ID_USER = data.getString("id_user");
                this.VAR_BUKTI_KONFIRMASI = data.getString("bukti_konfirmasi");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
                perintah.setInt(1, idKontrak);
                perintah.setInt(2, idOrder);
                perintah.setInt(3, idUser);
                perintah.setString(4, buktiKonfirmasi);
                perintah.setInt(5, idKonfirmasi);
                int jumlah = perintah.executeUpdate();
                if (jumlah > 0) {
                    JOptionPane.showMessageDialog(null, "data berhasil diubah");
                } else {
                    JOptionPane.showMessageDialog(null, "data tidak ditemukan");
                }
            }
        } catch (Exception e) {
            pesanError(e);
        }
    }

    public void hapusKonfirmasi(int idKonfirmasi) {
        try {
            String sqlHapus = "delete from konfirmasi where id_konfirmasi = ?";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setInt(1, idKonfirmasi);
            int jumlah = perintah.executeUpdate();
            if (jumlah > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil dihapus");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }

        } catch (Exception e) {
            pesanError(e);
        }
    }

    public void tampilKonfirmasi() {
        try {
            String sqlTampil = "select * from konfirmasi";

            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlTampil);
            ResultSet hasil = perintah.executeQuery();

            System.out.println("=== Data Konfirmasi ===");
            while (hasil.next()) {
                System.out.println(
                        "Id Konfirmasi: " + hasil.getString("id_konfirmasi")
                        + " | Id Kontrak: " + hasil.getString("id_kontrak")
                        + " | Id Order: " + hasil.getString("id_order")
                        + " | Id User: " + hasil.getString("id_user")
                        + " | Bukti Konfirmasi: " + hasil.getString("bukti_konfirmasi")
                );
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // Pesan error yang lebih mudah dipahami untuk kesalahan foreign key
    private void pesanError(Exception e) {
        if (e instanceof SQLException) {
            int kode = ((SQLException) e).getErrorCode();
            if (kode == 1451) {
                JOptionPane.showMessageDialog(null, "Data tidak bisa dihapus/diubah karena masih dipakai di tabel lain.\nHapus dulu data turunannya yang memakai ID ini.");
                return;
            } else if (kode == 1452) {
                JOptionPane.showMessageDialog(null, "ID yang diisi belum ada di tabel induknya.\nIsi dulu data induknya (misal User, Iklan, Waktu Tayang, dst).");
                return;
            }
        }
        JOptionPane.showMessageDialog(null, e.getMessage());
    }
}