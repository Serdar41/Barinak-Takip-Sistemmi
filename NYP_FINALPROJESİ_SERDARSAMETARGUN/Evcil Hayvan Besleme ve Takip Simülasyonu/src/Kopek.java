/**
 * Proje Adı: Pati Dostları Barınak Yönetim Sistemi
 * Hazırlayan: Serdar Samet Argun
 * Öğrenci No: 0361524103
 * Okul/Bölüm: Marmara Üniversitesi - Bilgisayar Programcılığı
 */

public class Kopek extends Hayvan {

    // Köpek sınıfı kurucu metodu (Super class'ın constructor'ını çağırır)
    public Kopek(String ad, int yas, int aclikSeviyesi, boolean saglikliMi, String hastalik) {
        super(ad, yas, aclikSeviyesi, saglikliMi, hastalik);
    }

    // Çok biçimlilik (Polimorfizm) prensibine uygun olarak ata sınıftaki soyut sesCikar metodu ezilmiştir (Override).
    @Override
    public void sesCikar() {
        System.out.println(getAd() + " Havladı: Hav! Hav! 🐾");
    }

    @Override
    public String toString() {
        return "[Köpek] " + super.toString();
    }
}
