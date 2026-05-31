/**
 * Proje Adı: Pati Dostları Barınak Yönetim Sistemi
 * Hazırlayan: Serdar Samet Argun
 * Öğrenci No: 0361524103
 * Okul/Bölüm: Marmara Üniversitesi - Bilgisayar Programcılığı
 */

public class Kedi extends Hayvan {

    // Kedi sınıfı kurucu metodu (Super class'ın constructor'ını çağırır)
    public Kedi(String ad, int yas, int aclikSeviyesi, boolean saglikliMi, String hastalik) {
        super(ad, yas, aclikSeviyesi, saglikliMi, hastalik);
    }

    // Çok biçimlilik (Polimorfizm) prensibine uygun olarak ata sınıftaki soyut sesCikar metodu ezilmiştir (Override).
    @Override
    public void sesCikar() {
        System.out.println(getAd() + " Miyavladı: Miyav! Miyav! 🐾");
    }

    @Override
    public String toString() {
        return "[Kedi] " + super.toString();
    }
}
