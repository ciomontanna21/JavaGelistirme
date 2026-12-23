import java.time.LocalDateTime;
import java.util.ArrayList;

// Otoparkin kendisi: kapasiteyi, aktif ve tamamlanan kayitlari yonetir.
public class ParkingLot {
    private final int capacity;
    private final ArrayList<ParkingRecord> activeRecords = new ArrayList<>();
    private final ArrayList<ParkingRecord> completedRecords = new ArrayList<>();

    public ParkingLot(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Kapasite sifirdan buyuk olmalidir!");
        }
        this.capacity = capacity;
    }

    public int availableSpaces() {
        return capacity - activeRecords.size();
    }

    // Listenin kopyasi doner; dis kod asil listeyi degistiremez (kapsulleme)
    public ArrayList<ParkingRecord> getActiveRecords() {
        return new ArrayList<>(activeRecords);
    }

    public ArrayList<ParkingRecord> getCompletedRecords() {
        return new ArrayList<>(completedRecords);
    }

    // Plakayi temizleyip aktif kayitlar arasinda arar; yoksa null doner
    public ParkingRecord findActiveVehicle(String plate) {
        if (plate == null) return null;

        String normalizedPlate = plate.trim().replaceAll("\\s+", "").toUpperCase();
        for (ParkingRecord record : activeRecords) {
            if (record.getVehicle().getPlate().equals(normalizedPlate)) {
                return record;
            }
        }
        return null;
    }

    // Method Overloading: zaman verilmezse su anki zaman kullanilir.
    public String enterVehicle(Vehicle vehicle) {
        return enterVehicle(vehicle, LocalDateTime.now());
    }

    // Giris zamani parametre oldugu icin test senaryolari kolayca yapilabilir.
    public String enterVehicle(Vehicle vehicle, LocalDateTime entryTime) {
        if (vehicle == null || entryTime == null) {
            return "Uyari: Arac veya giris zamani gecersiz.";
        }
        if (availableSpaces() <= 0) {
            return "Uyari: Otopark dolu, giris yapilamaz.";
        }
        if (findActiveVehicle(vehicle.getPlate()) != null) {
            return "Uyari: Bu plaka zaten otoparkta.";
        }

        // ParkingLot, park kaydini olusturur ve yasam dongusunu listelerle takip eder.
        activeRecords.add(new ParkingRecord(vehicle, entryTime));
        return "Arac kaydedildi. Bos yer: " + availableSpaces();
    }

    // Kayit yoksa null doner; varsa sure ve ucret hesaplanip kayit tamamlananlara tasinir
    public ParkingRecord exitVehicle(String plate, LocalDateTime exitTime) {
        ParkingRecord record = findActiveVehicle(plate);
        if (record == null || exitTime == null) return null;

        record.setExitTime(exitTime);
        record.setFee(FeeCalculator.calculateFee(
                record.getVehicle(), record.durationMinutes()));

        activeRecords.remove(record);
        completedRecords.add(record);
        return record;
    }

    // Gunluk ozet: cikis yapan arac sayisi, tur bazinda sayi ve toplam tahsilat
    public String dailySummary() {
        double total = 0;
        int cars = 0;
        int motorcycles = 0;

        for (ParkingRecord record : completedRecords) {
            total += record.getFee();

            // Polymorphism: tur, nesnenin gercek sinifindan anlasilir
            if (record.getVehicle() instanceof Motorcycle) {
                motorcycles++;
            } else {
                cars++;
            }
        }

        return "Cikis yapan arac: " + completedRecords.size()
                + "\nOtomobil: " + cars + " | Motosiklet: " + motorcycles
                + "\nToplam tahsilat: " + (long) total + " TL";
    }
}
