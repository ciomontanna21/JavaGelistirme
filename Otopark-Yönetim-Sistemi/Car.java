// Otomobil sinifi: Vehicle sinifindan kalitim alir ve soyut metotlari uygular.
public class Car extends Vehicle {

    public Car(String plate) {
        super(plate); // plaka islemleri ust sinifta yapilir
    }

    @Override
    public String getType() {
        return "Otomobil";
    }

    // Otomobil tarifesi: ilk saat 60 TL
    @Override
    public double getFirstHourFee() {
        return 60;
    }

    // Sonraki her baslayan saat 25 TL
    @Override
    public double getExtraHourFee() {
        return 25;
    }
}
