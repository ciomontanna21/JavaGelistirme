// Park ucretini hesaplayan sinif. Tarife degisirse yalnizca burasi guncellenir.
public class FeeCalculator {

    // Method Overloading: Vehicle nesnesi alan surum (tarife arac nesnesinden alinir).
    public static double calculateFee(Vehicle vehicle, long durationMinutes) {
        if (vehicle == null) {
            throw new IllegalArgumentException("Arac bos olamaz!");
        }
        return calculateFee(vehicle.getFirstHourFee(),
                            vehicle.getExtraHourFee(),
                            durationMinutes);
    }

    // Method Overloading: arac turunu yazi olarak alan ikinci surum.
    public static double calculateFee(String type, long durationMinutes) {
        if (type == null) {
            throw new IllegalArgumentException("Arac turu bos olamaz!");
        }

        if (type.equalsIgnoreCase("Motosiklet")) {
            return calculateFee(30, 15, durationMinutes);
        } else if (type.equalsIgnoreCase("Otomobil")) {
            return calculateFee(60, 25, durationMinutes);
        }

        throw new IllegalArgumentException("Gecersiz arac turu!");
    }

    // Ortak hesaplama (ucuncu overload, sinif disindan erisilemez)
    private static double calculateFee(double firstHour,
                                       double extraHour,
                                       long durationMinutes) {
        if (durationMinutes < 0) {
            throw new IllegalArgumentException("Sure negatif olamaz!");
        }
        if (durationMinutes <= 15) return 0;          // ilk 15 dk ucretsiz
        if (durationMinutes <= 60) return firstHour;  // ilk saat ucreti

        // 60 dakikayi asan sure: baslayan her saat icin ek ucret
        long extraHours = (long) Math.ceil((durationMinutes - 60) / 60.0);
        return firstHour + extraHours * extraHour;
    }
}
