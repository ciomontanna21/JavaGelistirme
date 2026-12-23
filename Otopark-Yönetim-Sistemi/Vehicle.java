// Soyut arac sinifi: Car ve Motorcycle bu siniftan turetilir (Inheritance).
// Soyut oldugu icin dogrudan "new Vehicle(...)" ile nesne uretilemez.
public abstract class Vehicle {
    private String plate; // Encapsulation: alan private, erisim get/set ile

    // Kurucu: plaka dogrulamasi setPlate() icinde yapilir
    public Vehicle(String plate) {
        setPlate(plate);
    }

    public String getPlate() {
        return plate;
    }

    // Bos plakayi reddeder; bosluklari siler ve buyuk harfe cevirir
    public void setPlate(String plate) {
        if (plate == null || plate.trim().isEmpty()) {
            throw new IllegalArgumentException("Plaka bos olamaz!");
        }

        this.plate = plate.trim().replaceAll("\\s+", "").toUpperCase();
    }

    // Alt siniflar bu metotlari kendi arac turlerine gore uygular (Overriding).
    public abstract String getType();
    public abstract double getFirstHourFee();
    public abstract double getExtraHourFee();
}
