==================================================================
           PATİ DOSTLARI BARINAK YÖNETİM SİSTEMİ
            EVCİL HAYVAN BESLEME VE TAKİP SİMÜLASYONU
==================================================================

------------------------------------------------------------------
1. PROJE SAHİBİ BİLGİLERİ
------------------------------------------------------------------
Adı Soyadı : Serdar Samet Argun
Öğrenci No : 0361524103
Okul/Bölüm : Marmara Üniversitesi - Bilgisayar Programcılığı
Ders       : Nesne Yönelimli Programlama ve Veritabanı Uygulamaları

------------------------------------------------------------------
2. PROJE AÇIKLAMASI
------------------------------------------------------------------
Bu proje, bir hayvan barınağındaki evcil hayvanların (Kedi ve Köpek) 
dijital kayıtlarını tutmak, beslenme (açlık) seviyelerini ve sağlık 
durumlarını dinamik olarak takip etmek amacıyla geliştirilmiş 
etkileşimli bir konsol simülasyonudur.

Proje, Nesne Yönelimli Programlama (OOP) prensiplerini uygulamalı 
olarak göstermektedir:
- Kapsülleme (Encapsulation): Değişkenlerin private tutulması ve 
  getter/setter metotlarıyla korunması.
- Kalıtım (Inheritance): Soyut Hayvan super class'ından türeyen 
  Kedi ve Kopek alt sınıfları.
- Çok Biçimlilik (Polimorfizm): sesCikar() soyut metodunun alt 
  sınıflarda ezilmesi (Override) ve çalışma zamanında tetiklenmesi.
- SQL Kalıcılık: SQLite veritabanı sayesinde verilerin uygulama 
  kapatılsa dahi kaybolmaması.

------------------------------------------------------------------
3. KULLANILAN TEKNOLOJİLER
------------------------------------------------------------------
- Programlama Dili : Java (JDK 17+)
- IDE              : Eclipse IDE
- Veritabanı       : SQLite (Dosya tabanlı lokal ilişkisel SQL veritabanı)
- Kütüphane        : SQLite JDBC Driver (sqlite-jdbc-3.36.0.3.jar)
- Veri Yapısı      : ArrayList (Bellek içi dinamik hayvan listesi)

------------------------------------------------------------------
4. KURULUM ADIMLARI (ECLIPSE IDE)
------------------------------------------------------------------
Projeyi Eclipse ortamına sorunsuz aktarmak için aşağıdaki adımları 
takip edin:

1. Eclipse IDE'nizi açın.
2. Üst menüden "File" -> "Import..." seçeneğine tıklayın.
3. Çıkan pencerede "General" -> "Existing Projects into Workspace" 
   seçeneğini seçin ve "Next" butonuna basın.
4. "Select root directory" kısmındaki "Browse..." butonuna tıklayarak 
   klasördeki "Evcil Hayvan Besleme ve Takip Simülasyonu" klasörünü 
   seçin.
5. Projeyi seçili hale getirdikten sonra "Finish" butonuna tıklayın.
6. Proje sol panelde göründüğünde üzerine sağ tıklayıp "Refresh (F5)" 
   yapın. (Bu işlem kütüphane bağlantılarını güncelleyecektir).

------------------------------------------------------------------
5. ÇALIŞTIRMA TALİMATLARI
------------------------------------------------------------------
1. Eclipse sol panelindeki "src" klasörünün altında bulunan 
   "BarinakYonetici.java" dosyasına çift tıklayarak açın.
2. Dosya açıkken en üst araç çubuğundaki yeşil oynatma (▶ / Run) 
   butonuna basın veya klavyeden "Ctrl + F11" kısayolunu kullanın.
3. Eclipse penceresinin altındaki "Console" sekmesinde interaktif 
   barınak yönetim menüsü başlayacaktır.
4. Menü seçeneklerinden (1-6) yapmak istediğiniz işlemin numarasını 
   yazıp "Enter" tuşuna basarak simülasyonu yönetebilirsiniz.

*Not: Veritabanı dosyası ("barinak.db") program ilk çalıştığında proje 
klasörünüzde otomatik olarak oluşturulacaktır ve varsayılan test verileri 
yüklenecektir.
==================================================================
