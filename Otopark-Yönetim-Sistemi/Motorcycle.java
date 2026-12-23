// Motosiklet sinifi: Vehicle sinifindan kalitim alir ve soyut metotlari uygular.
public class Motorcycle extends Vehicle {

    public Motorcycle(String plate) {
        super(plate); // plaka islemleri ust sinifta yapilir
    }

    @Override
    public String getType() {
        return "Motosiklet";
    }

    // Motosiklet tarifesi: ilk saat 30 TL
    @Override
    public double getFirstHourFee() {
        return 30;
    }

    // Sonraki her baslayan saat 15 TL
    @Override
    public double getExtraHourFee() {
        return 15;
    }
}
