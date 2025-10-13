🌐 Simple Web Server (Java)

Bu proje, Java Socket Programlama kullanarak geliştirilmiş basit bir web sunucusudur.
Sunucu, istemciden gelen HTTP isteğini (örneğin tarayıcıdan) alır ve dinamik olarak oluşturulan bir HTML profil sayfası döndürür.

🚀 Özellikler

🌍 HTTP 1.1 protokolü ile temel web sunucu işlevi

💻 Socket tabanlı istemci–sunucu iletişimi

🧱 Statik HTML çıktısı üretimi (Java üzerinden dinamik olarak oluşturulur)

🎨 Modern, responsive ve sade bir HTML & CSS tasarımı

🧠 Öğrenme amaçlı: Java I/O, TCP bağlantıları, HTTP başlıkları

🧩 Kullanılan Bileşenler
Bileşen	Açıklama
ServerSocket	Belirtilen port üzerinden istemci bağlantılarını dinler.
Socket	Her yeni istemci bağlantısını temsil eder.
BufferedReader	İstemciden gelen HTTP isteğini okumak için kullanılır.
PrintWriter	HTTP başlıklarını ve metin yanıtını istemciye göndermek için kullanılır.
BufferedOutputStream	HTML içeriğini bayt olarak göndermek için kullanılır.
StringBuilder	HTML sayfasını dinamik olarak oluşturmak için kullanılır.
🛠️ Kurulum ve Çalıştırma
1️⃣ Adım: Projeyi klonla
git clone https://github.com/kullanici-adi/SimpleWebServer.git
cd SimpleWebServer

2️⃣ Adım: Derle
javac SimpleWebServer.java

3️⃣ Adım: Çalıştır
java SimpleWebServer

4️⃣ Adım: Tarayıcıdan aç

Aşağıdaki adresi ziyaret et:

http://localhost:1989

🧠 Çalışma Mantığı

Sunucu, ServerSocket ile 1989 portunda dinlemeye başlar.

Bir tarayıcı bağlantı kurduğunda (Socket), HTTP isteği alınır.

handleClient() metodu, gelen isteği işler ve HTML içeriği oluşturur.

Sunucu, HTTP yanıt başlıklarını ve HTML sayfasını geri gönderir.

Tarayıcı, oluşturulan öğrenci profil sayfasını görüntüler.

🎨 HTML Çıktısı

Sunucu çalıştırıldığında tarayıcıda aşağıdaki gibi bir profil sayfası görüntülenir:

Profil sayfası, Fatma Sude Sönmez’in eğitim bilgileri, ilgi alanları ve sertifikalarını şık bir tasarımla sunar.

🧾 Örnek Konsol Çıktısı
Web Sunucu başlatılıyor...
Port: 1989
Tarayıcınızda http://localhost:1989 adresini ziyaret edin
Sunucuyu durdurmak için Ctrl+C tuşlarına basın.

Yeni bağlantı: 127.0.0.1 - Sat Oct 11 17:20:30 TRT 2025
İstek: GET / HTTP/1.1

🧩 Öğrenme Kazanımları

Bu proje sayesinde:

Java’da TCP Socket programlamayı öğrenebilirsin.

HTTP isteği ve yanıt yapısını pratikte görebilirsin.

Java I/O sınıflarını etkili şekilde kullanmayı deneyimleyebilirsin.

Basit bir web sunucunun arka planda nasıl çalıştığını anlayabilirsin.

📜 Lisans

Bu proje MIT Lisansı ile lisanslanmıştır.
Aşağıdaki izinler geçerlidir:

✔️ Kopyalama, değiştirme, birleştirme, yayımlama, dağıtma, alt lisans verme veya satma serbesttir.

❗ Yazılım “OLDUĞU GİBİ” sunulur, herhangi bir garanti verilmez.
