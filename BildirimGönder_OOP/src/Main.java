// Soyut sınıf: Ortak iskelet + bazı ortak metotlar içeriyor.
abstract class BildirimGonderici {

    // 1) Ortak "template" metot: Gönderme akışını burada tanımlarız.
    public final void bildirimGonder(String hedef, String mesaj) {
        // a) Önce doğrulama
        if (!mesajGecerliMi(mesaj)) {
            System.out.println("HATA: Mesaj geçersiz, gönderim iptal edildi.");
            return;
        }

        // b) Log kaydı
        logYaz(hedef, mesaj);

        // c) Asıl gönderim (kanala özel) -> ABSTRACT METOT
        kanalUzerindenGonder(hedef, mesaj);

        // d) İsteğe bağlı hook (alt sınıflar isterse override edebilir)
        gonderimSonrasi();
    }

    // 2) Ortak doğrulama kuralı (istersek alt sınıflar override edebilir)
    protected boolean mesajGecerliMi(String mesaj) {
        return mesaj != null && !mesaj.isBlank() && mesaj.length() <= 160;
    }

    // 3) Ortak log davranışı
    protected void logYaz(String hedef, String mesaj) {
        System.out.println("[LOG] Hedef: " + hedef + " | Mesaj: " + mesaj);
    }

    // 4) Alt sınıfların ZORUNLU olarak yazması gereken kısım:
    //    Her bildirim türü bu metotta kendi gönderim mekanizmasını uygular.
    protected abstract void kanalUzerindenGonder(String hedef, String mesaj);

    // 5) İsteğe bağlı hook metot: Alt sınıf override edebilir de etmeyebilir de
    protected void gonderimSonrasi() {
        // Varsayılan olarak hiçbir şey yapma
    }
}

// Somut sınıf 1: Email bildirimi
class EmailGonderici extends BildirimGonderici {

    @Override
    protected void kanalUzerindenGonder(String hedef, String mesaj) {
        System.out.println("E-POSTA gönderiliyor -> " + hedef);
        System.out.println("E-posta içeriği: " + mesaj);
    }

    @Override
    protected void gonderimSonrasi() {
        System.out.println("E-posta gönderim istatistikleri güncellendi.\n");
    }
}

// Somut sınıf 2: SMS bildirimi
class SmsGonderici extends BildirimGonderici {

    @Override
    protected void kanalUzerindenGonder(String hedef, String mesaj) {
        System.out.println("SMS gönderiliyor -> " + hedef);
        System.out.println("SMS içeriği: " + mesaj);
    }

    // Mesaj sınırını SMS için daha sıkı yapmak isteyebiliriz
    @Override
    protected boolean mesajGecerliMi(String mesaj) {
        return mesaj != null && !mesaj.isBlank() && mesaj.length() <= 70;
    }
}

// Somut sınıf 3: Push bildirimi
class PushGonderici extends BildirimGonderici {

    @Override
    protected void kanalUzerindenGonder(String hedef, String mesaj) {
        System.out.println("PUSH bildirimi gönderiliyor -> " + hedef);
        System.out.println("Push mesajı: " + mesaj);
    }
}


public class Main {

    public static void main(String[] args) {
        // BildirimGonderici b = new BildirimGonderici(); // DERLEME HATASI: abstract classlardan Nesne oluşturulmaz!!!

        BildirimGonderici email = new EmailGonderici();
        BildirimGonderici sms   = new SmsGonderici();
        BildirimGonderici push  = new PushGonderici();

        BildirimGonderici[] kanallar = { email, sms, push };

        for (BildirimGonderici kanal : kanallar) {
            kanal.bildirimGonder("kullanici@example.com", "Sisteme hoş geldiniz!");
        }

        // Geçersiz (çok uzun) mesaj örneği:
        System.out.println("\n=== Çok uzun SMS denemesi ===");
        sms.bildirimGonder("5551234567", "A".repeat(100)); // 100 karakter -> SMS için fazla

    }
}