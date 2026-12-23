import java.time.LocalDateTime;
import java.util.Scanner;

// Menu, klavyeden giris okuma, giris dogrulama ve cikti bicimlendirme.
public class Main {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        // Kapasite 10-100 araliginda olana kadar tekrar sorulur
        int capacity = readInt("Otopark kapasitesi (10-100): ");
        while (capacity < 10 || capacity > 100) {
            System.out.println("Uyari: Kapasite 10 ile 100 arasinda olmalidir.");
            capacity = readInt("Otopark kapasitesi (10-100): ");
        }

        ParkingLot lot = new ParkingLot(capacity);
        boolean running = true;

        // Kullanici 0 (cikis) secene kadar menu tekrar eder
        while (running) {
            System.out.println("\n=== AKILLI OTOPARK YONETIMI ===");
            System.out.println("1- Arac Girisi");
            System.out.println("2- Arac Cikisi");
            System.out.println("3- Aktif Araclar");
            System.out.println("4- Doluluk Durumu");
            System.out.println("5- Gunluk Rapor");
            System.out.println("6- Test Girisi (X dakika once girmis gibi)");
            System.out.println("0- Cikis");

            int choice = readInt("Secim: ");

            switch (choice) {
                case 1:
                    Vehicle vehicle = readVehicle();
                    System.out.println(lot.enterVehicle(vehicle));
                    break;

                case 2:
                    String plate = readPlate();
                    ParkingRecord record = lot.exitVehicle(plate, LocalDateTime.now());

                    if (record == null) {
                        System.out.println("Uyari: Bu plaka otoparkta kayitli degil.");
                    } else {
                        // Ucret her zaman tam sayi oldugu icin long'a cevrilip yazdirilir
                        System.out.println("Kalis suresi: " + record.durationMinutes()
                                + " dakika | Ucret: " + (long) record.getFee() + " TL");
                        System.out.println("Arac cikisi tamamlandi.");
                    }
                    break;

                case 3:
                    if (lot.getActiveRecords().isEmpty()) {
                        System.out.println("Otoparkta aktif arac yok.");
                    } else {
                        for (ParkingRecord r : lot.getActiveRecords()) {
                            System.out.println(r.getVehicle().getPlate()
                                    + " - " + r.getVehicle().getType()
                                    + " - " + r.durationMinutes() + " dk");
                        }
                    }
                    break;

                case 4:
                    System.out.println("Bos yer: " + lot.availableSpaces()
                            + " / " + capacity);
                    break;

                case 5:
                    System.out.println(lot.dailySummary());
                    break;

                case 6:
                    // Ucret testi icin: arac X dakika once girmis gibi kaydedilir
                    Vehicle testVehicle = readVehicle();
                    int minutesAgo = readInt("Kac dakika once girdi?: ");
                    LocalDateTime entry = LocalDateTime.now().minusMinutes(Math.max(0, minutesAgo));
                    System.out.println(lot.enterVehicle(testVehicle, entry));
                    break;

                case 0:
                    running = false;
                    System.out.println("Programdan cikiliyor.");
                    break;

                default:
                    System.out.println("Uyari: Gecersiz menu secimi.");
            }
        }
        sc.close();
    }

    // Sayisal olmayan girisde tekrar sorar; program cokmez
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Uyari: Gecerli bir sayi giriniz.");
            }
        }
    }

    // Bos plaka kabul edilmez; bosluklar temizlenir, buyuk harfe cevrilir
    private static String readPlate() {
        while (true) {
            System.out.print("Plaka: ");
            String plate = sc.nextLine().trim().replaceAll("\\s+", "").toUpperCase();
            if (!plate.isEmpty()) return plate;
            System.out.println("Uyari: Plaka bos olamaz.");
        }
    }

    // Plakayi ve turu alip uygun alt sinifi (Car / Motorcycle) olusturur
    private static Vehicle readVehicle() {
        String plate = readPlate();

        while (true) {
            int type = readInt("Tur (1: Otomobil, 2: Motosiklet): ");
            if (type == 1) return new Car(plate);
            if (type == 2) return new Motorcycle(plate);
            System.out.println("Uyari: Gecersiz tur secimi.");
        }
    }
}
