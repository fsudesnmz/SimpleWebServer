import java.io.*;
import java.net.*;
import java.util.Date;

public class SimpleWebServer {
    private static final int PORT = 1989;

    public static void main(String[] args) {
        System.out.println("Web Sunucu başlatılıyor...");
        System.out.println("Port: " + PORT);
        System.out.println("Tarayıcınızda http://localhost:" + PORT + " adresini ziyaret edin");
        System.out.println("Sunucuyu durdurmak için Ctrl+C tuşlarına basın.\n");

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            while (true) {
                try {
                    // İstemci bağlantısını kabul et
                    Socket clientSocket = serverSocket.accept();
                    System.out.println("Yeni bağlantı: " +
                            clientSocket.getInetAddress().getHostAddress() +
                            " - " + new Date());

                    // İstemci isteğini işle
                    handleClient(clientSocket);

                } catch (IOException e) {
                    System.err.println("İstemci işlenirken hata: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.err.println("Sunucu hatası: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void handleClient(Socket clientSocket) {
        try (
                BufferedReader in = new BufferedReader(
                        new InputStreamReader(clientSocket.getInputStream()));
                PrintWriter out = new PrintWriter(clientSocket.getOutputStream());
                BufferedOutputStream dataOut = new BufferedOutputStream(
                        clientSocket.getOutputStream())
        ) {
            // HTTP isteğini oku
            String requestLine = in.readLine();
            if (requestLine != null) {
                System.out.println("İstek: " + requestLine);
            }

            // Geri kalan başlıkları oku (boş satıra kadar)
            String headerLine;
            while ((headerLine = in.readLine()) != null && !headerLine.isEmpty()) {
                // Başlıkları işle (gerekirse)
            }

            // HTML içeriğini oluştur
            String htmlContent = generateHTML();

            // HTTP yanıt başlıklarını gönder
            out.println("HTTP/1.1 200 OK");
            out.println("Content-Type: text/html; charset=UTF-8");
            out.println("Content-Length: " + htmlContent.getBytes("UTF-8").length);
            out.println("Connection: close");
            out.println(); // Boş satır (başlıkların sonu)
            out.flush();

            // HTML içeriğini gönder
            dataOut.write(htmlContent.getBytes("UTF-8"));
            dataOut.flush();

        } catch (IOException e) {
            System.err.println("İstemci iletişim hatası: " + e.getMessage());
        } finally {
            try {
                clientSocket.close();
            } catch (IOException e) {
                System.err.println("Socket kapatma hatası: " + e.getMessage());
            }
        }
    }

    private static String generateHTML() {
        StringBuilder html = new StringBuilder();

        html.append("<!DOCTYPE html>\n");
        html.append("<html lang=\"tr\">\n");
        html.append("<head>\n");
        html.append("    <meta charset=\"UTF-8\">\n");
        html.append("    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n");
        html.append("    <title>Öğrenci Profili</title>\n");
        html.append("    <style>\n");
        html.append("        body {\n");
        html.append("            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;\n");
        html.append("            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);\n");
        html.append("            margin: 0;\n");
        html.append("            padding: 20px;\n");
        html.append("            min-height: 100vh;\n");
        html.append("            display: flex;\n");
        html.append("            justify-content: center;\n");
        html.append("            align-items: center;\n");
        html.append("        }\n");
        html.append("        .container {\n");
        html.append("            background-color: white;\n");
        html.append("            border-radius: 15px;\n");
        html.append("            box-shadow: 0 10px 40px rgba(0,0,0,0.2);\n");
        html.append("            padding: 40px;\n");
        html.append("            max-width: 800px;\n");
        html.append("            width: 100%;\n");
        html.append("        }\n");
        html.append("        h1 {\n");
        html.append("            color: #667eea;\n");
        html.append("            font-size: 2.5em;\n");
        html.append("            margin-bottom: 10px;\n");
        html.append("            text-align: center;\n");
        html.append("            text-shadow: 2px 2px 4px rgba(0,0,0,0.1);\n");
        html.append("        }\n");
        html.append("        h2 {\n");
        html.append("            color: #764ba2;\n");
        html.append("            font-size: 1.8em;\n");
        html.append("            margin-bottom: 30px;\n");
        html.append("            text-align: center;\n");
        html.append("            font-weight: 500;\n");
        html.append("        }\n");
        html.append("        .bio {\n");
        html.append("            line-height: 1.8;\n");
        html.append("            color: #333;\n");
        html.append("            font-size: 1.1em;\n");
        html.append("            text-align: justify;\n");
        html.append("        }\n");
        html.append("        .highlight {\n");
        html.append("            background-color: #fff3cd;\n");
        html.append("            padding: 2px 6px;\n");
        html.append("            border-radius: 3px;\n");
        html.append("            font-weight: bold;\n");
        html.append("            color: #856404;\n");
        html.append("        }\n");
        html.append("        .emphasis {\n");
        html.append("            color: #667eea;\n");
        html.append("            font-weight: bold;\n");
        html.append("        }\n");
        html.append("        ul {\n");
        html.append("            margin-top: 20px;\n");
        html.append("            padding-left: 25px;\n");
        html.append("        }\n");
        html.append("        li {\n");
        html.append("            margin: 10px 0;\n");
        html.append("            color: #555;\n");
        html.append("        }\n");
        html.append("        .footer {\n");
        html.append("            margin-top: 30px;\n");
        html.append("            text-align: center;\n");
        html.append("            color: #999;\n");
        html.append("            font-size: 0.9em;\n");
        html.append("            border-top: 1px solid #eee;\n");
        html.append("            padding-top: 20px;\n");
        html.append("        }\n");
        html.append("    </style>\n");
        html.append("</head>\n");
        html.append("<body>\n");
        html.append("    <div class=\"container\">\n");
        html.append("        <h1>Fatma Sude Sönmez</h1>\n");
        html.append("        <h2>Öğrenci No: 1240505073</h2>\n");
        html.append("        \n");
        html.append("        <div class=\"bio\">\n");
        html.append("            <p>\n");
        html.append("                Merhaba! Ben <span class=\"emphasis\">Fatma Sude Sönmez</span>, ");
        html.append("<span class=\"highlight\">Kırklareli Üniversitesi</span> ");
        html.append("<span class=\"highlight\">Yazılım Mühendisliği</span> bölümünde ");
        html.append("2. sınıf öğrencisiyim. Teknolojiye olan tutkum ve problem çözme becerilerim ");
        html.append("beni bu alana yönlendirdi.\n");
        html.append("            </p>\n");
        html.append("            \n");
        html.append("            <p>\n");
        html.append("                Özellikle <span class=\"emphasis\">C programlama dili</span>, ");
        html.append("<span class=\"emphasis\">Java</span> ve ");
        html.append("<span class=\"emphasis\">nesne yönelimli programlama</span> konularında yoğunlaşıyorum. ");
        html.append("C Programlama Dili sertifikam ve Algoritma & Veri Yapıları İleri Seviye sertifikam bulunmaktadır.\n");
        html.append("            </p>\n");
        html.append("            \n");
        html.append("            <p><strong>Sertifikalarım:</strong></p>\n");
        html.append("            <ul>\n");
        html.append("                <li>🏆 C Programlama Dili Sertifikası - <span class=\"emphasis\">BTK Akademi</span></li>\n");
        html.append("                <li>🏆 Algoritma ve Veri Yapıları İleri Seviye Sertifikası - <span class=\"emphasis\">BTK Akademi</span></li>\n");
        html.append("                <li>🏆 Proje Döngüsü Eğitimi Sertifikası - <span class=\"emphasis\">Kırklareli Üniversitesi Rektörlüğü</span></li>\n");
        html.append("            </ul>\n");
        html.append("            \n");
        html.append("            <p><strong>İlgi Alanlarım:</strong></p>\n");
        html.append("            <ul>\n");
        html.append("                <li>C Programlama Dili</li>\n");
        html.append("                <li>Java ve Nesne Yönelimli Programlama (OOP)</li>\n");
        html.append("                <li>Yapay Zeka ve Makine Öğrenmesi</li>\n");
        html.append("                <li>Oyun Geliştirme (Unity & Unreal Engine)</li>\n");
        html.append("                <li>Web Tasarımı ve Frontend Geliştirme</li>\n");
        html.append("                <li>Algoritma ve Veri Yapıları</li>\n");
        html.append("            </ul>\n");
        html.append("            \n");
        html.append("            <p>\n");
        html.append("                Akademik çalışmalarımın yanı sıra <span class=\"highlight\">");
        html.append("C ve Java dilleriyle projeler</span> geliştiriyor, ");
        html.append("<span class=\"highlight\">nesne yönelimli programlama prensipleriyle</span> ");
        html.append("çalışmalarımı sürdürüyorum. Algoritma ve veri yapıları konusundaki ");
        html.append("güçlü altyapım sayesinde karmaşık problemlere etkili çözümler üretebiliyorum.\n");
        html.append("            </p>\n");
        html.append("            \n");
        html.append("            <p><strong>Hedeflerim:</strong></p>\n");
        html.append("            <ul>\n");
        html.append("                <li>Yapay zeka ve makine öğrenmesi alanında uzmanlaşmak</li>\n");
        html.append("                <li>Oyun geliştirme sektöründe profesyonel projeler üretmek</li>\n");
        html.append("                <li>Backend ve frontend teknolojilerinde kendimi geliştirerek full-stack developer olmak</li>\n");
        html.append("                <li>Açık kaynak projelere katkıda bulunarak yazılım topluluğuna değer katmak</li>\n");
        html.append("                <li>Yenilikçi çözümler üreten, topluma fayda sağlayan yazılımlar geliştirmek</li>\n");
        html.append("            </ul>\n");
        html.append("        </div>\n");
        html.append("        \n");
        html.append("        <div class=\"footer\">\n");
        html.append("            <p>🚀 Java Socket Programlama ile Oluşturuldu | Port: 1989</p>\n");
        html.append("        </div>\n");
        html.append("    </div>\n");
        html.append("</body>\n");
        html.append("</html>");

        return html.toString();
    }
}