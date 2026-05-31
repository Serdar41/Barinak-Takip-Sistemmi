/**
 * Proje Adı: Pati Dostları Barınak Yönetim Sistemi
 * Hazırlayan: Serdar Samet Argun
 * Öğrenci No: 0361524103
 * Okul/Bölüm: Marmara Üniversitesi - Bilgisayar Programcılığı
 */

public abstract class Hayvan {
    // Kapsülleme (Encapsulation) kurallarına göre değişkenler private tanımlanmıştır.
    private int id; // Veritabanı ID'si
    private String ad;
    private int yas;
    private int aclikSeviyesi; // 0 (Tamamen Tok) ile 100 (Tamamen Aç) arası
    private boolean saglikliMi;
    private String hastalik; // Hayvanın rahatsızlığı/hastalığı (Sağlıklıysa "Yok" yazılır)

    // Kurucu Metot (Constructor)
    public Hayvan(String ad, int yas, int aclikSeviyesi, boolean saglikliMi, String hastalik) {
        this.ad = ad;
        this.yas = yas;
        setAclikSeviyesi(aclikSeviyesi); // Sınır kontrolü için setter üzerinden atandı
        this.saglikliMi = saglikliMi;
        this.hastalik = (hastalik == null || hastalik.trim().isEmpty()) ? "Yok" : hastalik;
    }

    // Hayvanı besleme metodu (Açlık seviyesini düşürür)
    public void besle() {
        if (aclikSeviyesi <= 0) {
            System.out.println(ad + " zaten tamamen tok! (Açlık Seviyesi: 0/100)");
        } else {
            int eskiAclik = aclikSeviyesi;
            setAclikSeviyesi(aclikSeviyesi - 20); // Açlık seviyesini 20 birim düşürür
            System.out.println(ad + " beslendi. Açlık Seviyesi: " + eskiAclik + " -> " + aclikSeviyesi + "/100");
        }
    }

    // Hasta hayvanı tedavi etme metodu (sağlık durumunu sağlıklıya çevirir)
    public void tedaviEt() {
        if (saglikliMi) {
            System.out.println(ad + " zaten sağlıklı durumda.");
        } else {
            this.saglikliMi = true;
            this.hastalik = "Yok"; // Tedavi sonrası hastalık durumu temizlenir
            System.out.println(ad + " başarıyla tedavi edildi ve sağlığına kavuştu!");
        }
    }

    // Polimorfizm (Çok biçimlilik) için ezilecek (override) soyut metot
    public abstract void sesCikar();

    // GETTER ve SETTER Metotları (Encapsulation)

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getHastalik() {
        return hastalik;
    }

    public void setHastalik(String hastalik) {
        this.hastalik = (hastalik == null || hastalik.trim().isEmpty()) ? "Yok" : hastalik;
    }

    public String getAd() {
        return ad;
    }

    public void setAd(String ad) {
        this.ad = ad;
    }

    public int getYas() {
        return yas;
    }

    public void setYas(int yas) {
        if (yas >= 0) {
            this.yas = yas;
        } else {
            System.out.println("Yaş değeri negatif olamaz!");
        }
    }

    public int getAclikSeviyesi() {
        return aclikSeviyesi;
    }

    public void setAclikSeviyesi(int aclikSeviyesi) {
        if (aclikSeviyesi < 0) {
            this.aclikSeviyesi = 0;
        } else if (aclikSeviyesi > 100) {
            this.aclikSeviyesi = 100;
        } else {
            this.aclikSeviyesi = aclikSeviyesi;
        }
    }

    public boolean isSaglikliMi() {
        return saglikliMi;
    }

    public void setSaglikliMi(boolean saglikliMi) {
        this.saglikliMi = saglikliMi;
    }

    @Override
    public String toString() {
        return "Ad: " + ad + 
               " | Yaş: " + yas + 
               " | Açlık Seviyesi: " + aclikSeviyesi + "/100" + 
               " | Sağlık Durumu: " + (saglikliMi ? "Sağlıklı" : "Hasta (Rahatsızlık: " + hastalik + ")");
    }
}
