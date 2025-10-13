# 🌐 Java Socket ile Basit Web Sunucu

Java Socket programlama kullanılarak geliştirilmiş basit bir HTTP web sunucusu projesidir. Bu proje, düşük seviyeli ağ programlama kavramlarını ve HTTP protokolünü anlamak için tasarlanmıştır.

## 📋 Proje Hakkında

Bu web sunucu, **1989** portunda çalışır ve herhangi bir web tarayıcıdan erişilebilir. Sunucu, öğrenci profil bilgilerini içeren özel tasarlanmış bir HTML sayfası sunar.

### ✨ Özellikler

- ✅ Socket programlama ile HTTP isteklerini dinleme
- ✅ HTTP/1.1 protokolü desteği
- ✅ Modern ve responsive HTML/CSS tasarımı
- ✅ Gradient arka plan ve özel stilizasyon
- ✅ Öğrenci bilgileri, sertifikalar ve hedefler görüntüleme
- ✅ Her bağlantı için konsol logları

## 🚀 Kurulum ve Çalıştırma

### Gereksinimler

- Java Development Kit (JDK) 8 veya üzeri
- Herhangi bir metin editörü veya IDE

### Adımlar

1. **Projeyi klonlayın veya indirin**
```bash
git clone <https://github.com/fsudesnmz/SimpleWebServer/tree/main>
cd SimpleWebServer
```

2. **Java dosyasını derleyin**
```bash
javac SimpleWebServer.java
```

3. **Sunucuyu başlatın**
```bash
java SimpleWebServer
```

4. **Tarayıcınızda açın**
```
http://localhost:1989
```

## 💻 Kullanım

Sunucu başlatıldığında, konsola aşağıdaki gibi bir çıktı verecektir:

```
Web Sunucu başlatılıyor...
Port: 1989
Tarayıcınızda http://localhost:1989 adresini ziyaret edin
Sunucuyu durdurmak için Ctrl+C tuşlarına basın.
```

Her yeni bağlantıda şu şekilde log kaydı oluşturulur:
```
Yeni bağlantı: 127.0.0.1 - Mon Oct 13 15:30:45 TRT 2025
İstek: GET / HTTP/1.1
```

## 📂 Proje Yapısı

```
simple-web-server/
│
├── SimpleWebServer.java    # Ana sunucu dosyası
└── README.md               # Proje dokümantasyonu
```

## 🔧 Kod Yapısı

### Ana Bileşenler

- **`main()`**: ServerSocket oluşturur ve istemci bağlantılarını dinler
- **`handleClient()`**: Her istemci isteğini işler ve HTTP yanıtı gönderir
- **`generateHTML()`**: Dinamik HTML içeriği oluşturur

### HTTP Yanıt Formatı

```http
HTTP/1.1 200 OK
Content-Type: text/html; charset=UTF-8
Content-Length: [boyut]
Connection: close

[HTML içeriği]
```

## 🎨 HTML İçeriği

Sunucu tarafından oluşturulan HTML sayfası şunları içerir:

- **H1 Başlık**: Öğrenci adı (Fatma Sude Sönmez)
- **H2 Başlık**: Öğrenci numarası (1240505073)
- **Biyografi**: Kişisel bilgiler ve eğitim durumu
- **Sertifikalar**: BTK Akademi ve üniversite sertifikaları
- **İlgi Alanları**: Programlama ve teknoloji ilgi alanları
- **Hedefler**: Kariyer hedefleri

## 🎓 Eğitim Amaçlı Kullanım

Bu proje, aşağıdaki konuları öğrenmek için idealdir:

- Java Socket programlama
- TCP/IP iletişimi
- HTTP protokolü temel yapısı
- Web sunucu çalışma mantığı
- HTML/CSS temel tasarım

## ⚙️ Özelleştirme

HTML içeriğini değiştirmek için `generateHTML()` metodundaki StringBuilder içeriğini düzenleyebilirsiniz:

```java
private static String generateHTML() {
    StringBuilder html = new StringBuilder();
    
    // HTML içeriğinizi buraya ekleyin
    html.append("<!DOCTYPE html>\n");
    // ...
    
    return html.toString();
}
```

Port numarasını değiştirmek için:

```java
private static final int PORT = 1989; // İstediğiniz port numarası
```

## 🛡️ Güvenlik Notları

⚠️ **DİKKAT**: Bu proje eğitim amaçlıdır ve üretim ortamında kullanılmamalıdır!

- Güvenlik kontrolü yoktur
- HTTPS desteği yoktur
- Statik dosya servisi yoktur
- Sadece GET isteklerini destekler
- Eşzamanlı bağlantı yönetimi yoktur

## 📄 Lisans

Bu proje eğitim amaçlı olarak geliştirilmiştir ve serbestçe kullanılabilir.
---
