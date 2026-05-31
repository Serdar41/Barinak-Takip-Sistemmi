/**
 * Proje Adı: Pati Dostları Barınak Yönetim Sistemi
 * Hazırlayan: Serdar Samet Argun
 * Öğrenci No: 0361524103
 * Okul/Bölüm: Marmara Üniversitesi - Bilgisayar Programcılığı
 */

import java.util.ArrayList;
import java.util.Scanner;

public class BarinakYonetici {
    // Hayvanları dinamik olarak saklamak için ArrayList yapısı kullanılmıştır.
    public static ArrayList<Hayvan> hayvanlar = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // SQL Veritabanı ve tablosunu başlatıyoruz
        VeritabaniYardimcisi.tabloOlustur();

        // SQL Veritabanındaki verileri ArrayList'e çekiyoruz
        hayvanlar = VeritabaniYardimcisi.tumHayvanlariGetir();

        // Eğer veritabanı boşsa (ilk çalıştırma), varsayılan test verilerini ekle
        if (hayvanlar.isEmpty()) {
            System.out.println("SQL Veritabanı boş, varsayılan test verileri ekleniyor...");
            Hayvan h1 = new Kedi("Pamuk", 2, 60, true, "Yok");
            Hayvan h2 = new Kopek("Karabaş", 3, 80, false, "Kulak Uyuzu");
            
            int id1 = VeritabaniYardimcisi.hayvanEkle(h1);
            int id2 = VeritabaniYardimcisi.hayvanEkle(h2);
            
            h1.setId(id1);
            h2.setId(id2);
            
            hayvanlar.add(h1);
            hayvanlar.add(h2);
            System.out.println("Varsayılan veriler SQL'e yazıldı.");
        }

        boolean calisiyor = true;

        while (calisiyor) {
            System.out.println("\n==================================================================");
            System.out.println("            PATİ DOSTLARI BARINAK YÖNETİM SİSTEMİ");
            System.out.println("  Hazırlayan: Serdar Samet Argun | Öğrenci No: 0361524103");
            System.out.println("  Marmara Üniversitesi - Bilgisayar Programcılığı");
            System.out.println("==================================================================");
            System.out.println("1. Yeni Hayvan Ekle (Kayıt Modülü)");
            System.out.println("2. Barınaktaki Hayvanları Listele (Raporlama Modülü)");
            System.out.println("3. Hayvan Besle (Etkileşim Modülü)");
            System.out.println("4. Hayvan Tedavi Et (Etkileşim Modülü)");
            System.out.println("5. Hayvana Ses Çıkarttır (Polimorfizm Gösterimi)");
            System.out.println("6. Sistemden Çıkış");
            System.out.println("==================================================================");
            System.out.print("Lütfen bir işlem seçiniz (1-6): ");

            String secimStr = scanner.nextLine().trim();
            System.out.println();

            switch (secimStr) {
                case "1":
                    hayvanEkle();
                    break;
                case "2":
                    hayvanlariListele();
                    break;
                case "3":
                    hayvanBesle();
                    break;
                case "4":
                    hayvanTedaviEt();
                    break;
                case "5":
                    hayvanaSesCikart();
                    break;
                case "6":
                    System.out.println("Sistemden çıkış yapılıyor... Pati dostlarımızı ziyaret etmeyi unutmayın!");
                    System.out.println("------------------------------------------------------------------");
                    System.out.println("Geliştirici: Serdar Samet Argun (0361524103)");
                    System.out.println("------------------------------------------------------------------");
                    calisiyor = false;
                    break;
                default:
                    System.out.println("Geçersiz seçim! Lütfen 1 ile 6 arasında bir sayı giriniz.");
            }
        }
    }

    // 1. Hayvan Ekleme İşlemi (Kayıt Modülü)
    private static void hayvanEkle() {
        System.out.println("=== YENİ HAYVAN EKLE ===");
        System.out.print("Hayvan Türü (1: Kedi, 2: Köpek): ");
        String turSecim = scanner.nextLine().trim();

        if (!turSecim.equals("1") && !turSecim.equals("2")) {
            System.out.println("Hata: Geçersiz tür seçimi!");
            return;
        }

        System.out.print("Adı: ");
        String ad = scanner.nextLine().trim();
        if (ad.isEmpty()) {
            System.out.println("Hata: Hayvan adı boş bırakılamaz!");
            return;
        }

        int yas = -1;
        while (yas < 0) {
            System.out.print("Yaşı: ");
            try {
                yas = Integer.parseInt(scanner.nextLine().trim());
                if (yas < 0) {
                    System.out.println("Hata: Yaş değeri negatif olamaz!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Hata: Lütfen geçerli bir sayısal yaş değeri giriniz!");
            }
        }

        int aclik = -1;
        while (aclik < 0 || aclik > 100) {
            System.out.print("Başlangıç Açlık Seviyesi (0-100): ");
            try {
                aclik = Integer.parseInt(scanner.nextLine().trim());
                if (aclik < 0 || aclik > 100) {
                    System.out.println("Hata: Açlık seviyesi 0 ile 100 arasında olmalıdır!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Hata: Lütfen geçerli bir sayısal değer giriniz!");
            }
        }

        boolean saglikliMi = true;
        String hastalik = "Yok";
        
        while (true) {
            System.out.println("Sağlık Durumu Seçin:");
            System.out.println("  1: Sağlıklı");
            System.out.println("  2: Hasta / Tedavi Gerekli");
            System.out.print("Seçiminiz (1 veya 2): ");
            String saglikSecim = scanner.nextLine().trim();
            
            if (saglikSecim.equals("1")) {
                saglikliMi = true;
                hastalik = "Yok";
                break;
            } else if (saglikSecim.equals("2")) {
                saglikliMi = false;
                System.out.print("Hayvanın Rahatsızlığı/Hastalığı Nedir?: ");
                hastalik = scanner.nextLine().trim();
                if (hastalik.isEmpty()) {
                    hastalik = "Belirtilmemiş Rahatsızlık";
                }
                break;
            } else {
                System.out.println("Hata: Geçersiz seçim! Lütfen 1 veya 2 yazınız.\n");
            }
        }

        Hayvan yeniHayvan;
        if (turSecim.equals("1")) {
            yeniHayvan = new Kedi(ad, yas, aclik, saglikliMi, hastalik);
        } else {
            yeniHayvan = new Kopek(ad, yas, aclik, saglikliMi, hastalik);
        }
        
        // Veritabanına kaydet ve atanan ID'yi al
        int dbId = VeritabaniYardimcisi.hayvanEkle(yeniHayvan);
        yeniHayvan.setId(dbId);
        
        // Bellekteki ArrayList'e ekle
        hayvanlar.add(yeniHayvan);
        
        if (turSecim.equals("1")) {
            System.out.println("\n🐾 " + ad + " isimli Kedi hem SQL veritabanına hem de sisteme başarıyla kaydedildi!");
        } else {
            System.out.println("\n🐾 " + ad + " isimli Köpek hem SQL veritabanına hem de sisteme başarıyla kaydedildi!");
        }
    }

    // 2. Hayvanları Listeleme (Raporlama Modülü)
    private static void hayvanlariListele() {
        System.out.println("=== BARINAKTAKİ TÜM HAYVANLAR ===");
        if (hayvanlar.isEmpty()) {
            System.out.println("Barınakta kayıtlı hayvan bulunmamaktadır.");
            return;
        }

        for (int i = 0; i < hayvanlar.size(); i++) {
            System.out.println((i + 1) + ". " + hayvanlar.get(i).toString());
        }
    }

    // 3. Hayvan Besleme (Etkileşim Modülü)
    private static void hayvanBesle() {
        System.out.println("=== HAYVAN BESLE ===");
        if (hayvanlar.isEmpty()) {
            System.out.println("Barınakta beslenecek hayvan yok.");
            return;
        }

        hayvanlariListele();
        System.out.print("\nBeslemek istediğiniz hayvanın numarasını seçiniz: ");
        try {
            int secim = Integer.parseInt(scanner.nextLine().trim());
            if (secim > 0 && secim <= hayvanlar.size()) {
                Hayvan secilen = hayvanlar.get(secim - 1);
                secilen.besle();
                // SQL veritabanındaki açlık seviyesini güncelle
                VeritabaniYardimcisi.hayvanGuncelle(secilen);
            } else {
                System.out.println("Hata: Listede bu numaralı bir hayvan yok.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Hata: Lütfen geçerli bir sayı giriniz!");
        }
    }

    // 4. Hayvan Tedavi Etme (Etkileşim Modülü)
    private static void hayvanTedaviEt() {
        System.out.println("=== HAYVAN TEDAVİ ET ===");
        if (hayvanlar.isEmpty()) {
            System.out.println("Barınakta tedavi edilecek hayvan yok.");
            return;
        }

        hayvanlariListele();
        System.out.print("\nTedavi etmek istediğiniz hayvanın numarasını seçiniz: ");
        try {
            int secim = Integer.parseInt(scanner.nextLine().trim());
            if (secim > 0 && secim <= hayvanlar.size()) {
                Hayvan secilen = hayvanlar.get(secim - 1);
                secilen.tedaviEt();
                // SQL veritabanındaki sağlık durumunu güncelle
                VeritabaniYardimcisi.hayvanGuncelle(secilen);
            } else {
                System.out.println("Hata: Listede bu numaralı bir hayvan yok.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Hata: Lütfen geçerli bir sayı giriniz!");
        }
    }

    // 5. Hayvana Ses Çıkarttırma (Polimorfizm Gösterimi)
    private static void hayvanaSesCikart() {
        System.out.println("=== HAYVANA SES ÇIKARTTIR ===");
        if (hayvanlar.isEmpty()) {
            System.out.println("Barınakta ses çıkartacak hayvan yok.");
            return;
        }

        hayvanlariListele();
        System.out.print("\nSesini duymak istediğiniz hayvanın numarasını seçiniz: ");
        try {
            int secim = Integer.parseInt(scanner.nextLine().trim());
            if (secim > 0 && secim <= hayvanlar.size()) {
                Hayvan secilen = hayvanlar.get(secim - 1);
                secilen.sesCikar(); // Polimorfik çağrı (Çok biçimlilik)
            } else {
                System.out.println("Hata: Listede bu numaralı bir hayvan yok.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Hata: Lütfen geçerli bir sayı giriniz!");
        }
    }
}
