# Proje 4: Öğrenci Not ve Devamsızlık Takip Sistemi (Java)

## 1. Girdi - İşlem - Çıktı (IPO) Tablosu

| Girdiler (Input) | İşlemler (Process) | Çıktılar (Output) |
| :--- | :--- | :--- |
| Öğrenci Adı ('String')<br>Vize Notu ('double')<br>Final Notu ('double')<br>Devamsızlık ('int') | 1. 'devamsızlık > 10' ise doğrudan kaldı say.<br>2. Değilse 'ortalama = (vize * 0.40) + (final * 0.60)' hesapla.<br>3. 'ortalama >= 50' ise geçti, değilse kaldı belirle. | Öğrenci Karne Özeti, Ortalama ve Geçme/Kalma Durumu |

## 2. Türkçe Sözde Kod (Pseudocode)
1. BAŞLA
2. Kullanıcıdan 'adSoyad', 'vize', 'finalNotu' ve 'devamsizlik' bilgilerini al.
3. 'Ogrenci' nesnesini oluştur.
4. EĞER 'devamsizlik > 10' İSE:
4.1. Durumu "Devamsızlıktan Kaldı" olarak belirle.
5. DEĞİLSE:
5.1. 'ortalama = (vize *0.40) + (finalNotu *0.60)' hesapla.
5.2. EĞER 'ortalama >= 50.0' İSE:
     Durumu "sınıfı Geçti" olarak belirle.
5.3. DEĞİLSE:
     Durumu "Ortalamadan Kaldı" olarak belirle.
6. Öğrenci bilgilerini, ortalamasını ve son durumunu ekrana yazdır.
7. BİTİR

## 3. Mermaid Akış Diyagramı 
'''mermaid
flowchart ID
    A([Başla]) --> B[/Ad, Vize, Final, Devamsızlık Gir/]
    B --> C{Devamsızlık > 10 gün mü?}
    C -- Evet --> D[Durum: Devamsızlıktan Kaldı]
    C -- Hayır --> E[Ortalama = Vize*0.4 + Final*0.6]
    E --> F{Ortalama >= 50 mi?}
    F -- Evet --> G[Durum: Sınıfı Geçti]
    F -- Hayır --> H[Durum: Ortalamadan Kaldı]
    D --> I[/karne Sonucunu Yazdır/]
    G --> I
    H --> I
    I --> Z([BİTİR])
'''
