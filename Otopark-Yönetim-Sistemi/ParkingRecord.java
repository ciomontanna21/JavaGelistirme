import java.time.Duration;
import java.time.LocalDateTime;

// Bir aracin park kaydi (Has-a / kompozisyon: kayit bir Vehicle nesnesi tutar).
public class ParkingRecord {
    private final Vehicle vehicle;
    private final LocalDateTime entryTime;
    private LocalDateTime exitTime; // cikistan once null
    private double fee;

    public ParkingRecord(Vehicle vehicle, LocalDateTime entryTime) {
        if (vehicle == null || entryTime == null) {
            throw new IllegalArgumentException("Arac ve giris zamani bos olamaz!");
        }
        this.vehicle = vehicle;
        this.entryTime = entryTime;
    }

    // Cikis zamani yoksa kayit hala aktiftir
    public boolean isActive() {
        return exitTime == null;
    }

    // Cikis yapilmadiysa su ana kadar gecen sureyi hesaplar; negatif olamaz
    public long durationMinutes() {
        LocalDateTime end = (exitTime != null) ? exitTime : LocalDateTime.now();
        return Math.max(0, Duration.between(entryTime, end).toMinutes());
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public LocalDateTime getExitTime() {
        return exitTime;
    }

    public double getFee() {
        return fee;
    }

    public void setExitTime(LocalDateTime exitTime) {
        this.exitTime = exitTime;
    }

    public void setFee(double fee) {
        if (fee < 0) {
            throw new IllegalArgumentException("Ucret negatif olamaz!");
        }
        this.fee = fee;
    }
}
