/**
 * Proje Adı: Pati Dostları Barınak Yönetim Sistemi
 * Hazırlayan: Serdar Samet Argun
 * Öğrenci No: 0361524103
 * Okul/Bölüm: Marmara Üniversitesi - Bilgisayar Programcılığı
 */

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class VeritabaniYardimcisi {
    
    // SQLite veritabanı dosya yolu (Proje ana klasöründe barinak.db dosyası oluşur)
    private static final String URL = "jdbc:sqlite:barinak.db";
    private static final String DRIVER_CLASS = "org.sqlite.JDBC";

    // Veritabanı bağlantısı oluşturur
    public static Connection baglan() {
        Connection conn = null;
        try {
            // Sürücüyü elle yükleme (Eclipse/Java ortamlarında garanti olması için)
            Class.forName(DRIVER_CLASS);
            conn = DriverManager.getConnection(URL);
        } catch (ClassNotFoundException e) {
            System.err.println("SQLite JDBC Sürücüsü bulunamadı: " + e.getMessage());
        } catch (SQLException e) {
            System.err.println("Veritabanına bağlanırken hata oluştu: " + e.getMessage());
        }
        return conn;
    }

    // Gerekli tabloları otomatik oluşturur
    public static void tabloOlustur() {
        String sql = "CREATE TABLE IF NOT EXISTS hayvanlar ("
                   + "  id INTEGER PRIMARY KEY AUTOINCREMENT,"
                   + "  ad TEXT NOT NULL,"
                   + "  tur TEXT NOT NULL," // 'Kedi' veya 'Kopek'
                   + "  yas INTEGER NOT NULL,"
                   + "  aclikSeviyesi INTEGER NOT NULL,"
                   + "  saglikliMi INTEGER NOT NULL," // SQLite'ta boolean için 0 veya 1 tutulur
                   + "  hastalik TEXT"
                   + ");";

        try (Connection conn = baglan();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            
            // Eğer veritabanı önceden oluşturulmuşsa ve yeni hastalik sütunu yoksa tabloyu güncelliyoruz (Migration)
            try {
                stmt.execute("ALTER TABLE hayvanlar ADD COLUMN hastalik TEXT;");
            } catch (SQLException e) {
                // Sütun zaten varsa hata fırlatabilir, güvenle yoksayabiliriz.
            }
        } catch (SQLException e) {
            System.err.println("Tablo oluşturulurken hata: " + e.getMessage());
        }
    }

    // Yeni hayvanı SQL veritabanına kaydeder
    public static int hayvanEkle(Hayvan h) {
        String sql = "INSERT INTO hayvanlar(ad, tur, yas, aclikSeviyesi, saglikliMi, hastalik) VALUES(?, ?, ?, ?, ?, ?)";
        int generatedId = -1;

        try (Connection conn = baglan();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, h.getAd());
            
            // Polimorfizm/Sınıf türüne göre veritabanına türü yazıyoruz
            String tur = (h instanceof Kedi) ? "Kedi" : "Kopek";
            pstmt.setString(2, tur);
            
            pstmt.setInt(3, h.getYas());
            pstmt.setInt(4, h.getAclikSeviyesi());
            pstmt.setInt(5, h.isSaglikliMi() ? 1 : 0);
            pstmt.setString(6, h.getHastalik());
            
            pstmt.executeUpdate();
            
            // Veritabanının oluşturduğu otomatik id değerini alıp nesnemize atıyoruz
            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) {
                    generatedId = rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            System.err.println("Hayvan veritabanına eklenirken hata: " + e.getMessage());
        }
        return generatedId;
    }

    // Hayvan durumları güncellendiğinde (Besleme/Tedavi) SQL veritabanını günceller
    public static void hayvanGuncelle(Hayvan h) {
        String sql = "UPDATE hayvanlar SET aclikSeviyesi = ?, saglikliMi = ?, hastalik = ? WHERE id = ?";

        try (Connection conn = baglan();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, h.getAclikSeviyesi());
            pstmt.setInt(2, h.isSaglikliMi() ? 1 : 0);
            pstmt.setString(3, h.getHastalik());
            pstmt.setInt(4, h.getId());
            
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Hayvan veritabanında güncellenirken hata: " + e.getMessage());
        }
    }

    // Veritabanındaki tüm hayvanları ArrayList olarak getirir
    public static ArrayList<Hayvan> tumHayvanlariGetir() {
        ArrayList<Hayvan> liste = new ArrayList<>();
        String sql = "SELECT * FROM hayvanlar";

        try (Connection conn = baglan();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                int id = rs.getInt("id");
                String ad = rs.getString("ad");
                String tur = rs.getString("tur");
                int yas = rs.getInt("yas");
                int aclik = rs.getInt("aclikSeviyesi");
                boolean saglikliMi = rs.getInt("saglikliMi") == 1;
                String hastalik = rs.getString("hastalik");

                Hayvan h;
                if ("Kedi".equalsIgnoreCase(tur)) {
                    h = new Kedi(ad, yas, aclik, saglikliMi, hastalik);
                } else {
                    h = new Kopek(ad, yas, aclik, saglikliMi, hastalik);
                }
                h.setId(id); // Veritabanından gelen ID'yi nesneye atıyoruz
                liste.add(h);
            }
        } catch (SQLException e) {
            System.err.println("Veritabanından veriler çekilirken hata: " + e.getMessage());
        }
        return liste;
    }
}
