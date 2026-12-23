AKILLI OTOPARK YONETIM SISTEMI
==============================

Dosyalar:
- Main.java          : Konsol menusu ve kullanici girisleri (6: test girisi dahil)
- Vehicle.java       : Abstract (soyut) arac sinifi
- Car.java           : Otomobil sinifi (Vehicle'dan kalitim alir)
- Motorcycle.java    : Motosiklet sinifi (Vehicle'dan kalitim alir)
- ParkingRecord.java : Bir park oturumunun bilgileri
- FeeCalculator.java: Park ucreti hesaplama
- ParkingLot.java    : Otopark islemlerinin yonetimi

Kullanilan OOP konulari:
1. Encapsulation: private alanlar ve getter/setter metotlari.
2. Constructor: Nesneler olusturulurken ilk degerlerin atanmasi.
3. Abstract class: Vehicle soyut sinifi.
4. Inheritance: Car ve Motorcycle, Vehicle sinifindan turetilir.
5. Overriding: Car ve Motorcycle siniflari Vehicle metotlarini @Override ile uygular.
6. Overloading:
   - FeeCalculator.calculateFee(Vehicle, long) ve calculateFee(String, long)
   - ParkingLot.enterVehicle(Vehicle) ve enterVehicle(Vehicle, LocalDateTime)
7. Has-a / nesne iliskisi: ParkingRecord bir Vehicle nesnesi tutar;
   ParkingLot, ParkingRecord listelerini yonetir.
8. Collections: ArrayList.
9. Kosullar ve donguler: if/else, switch, for, while.
10. Girdi dogrulamasi: Plaka, arac turu, kapasite ve sayisal giris kontrolleri.

Derleme:
Terminali bu klasorde acip:
    javac *.java

Calistirma:
    java Main

Not:
FeeCalculator tarifesi:
- Ilk 15 dakika: 0 TL
- 16-60 dakika: ilk saat ucreti
- 60 dakikadan sonraki baslayan her saat ek ucret
- Otomobil: ilk saat 60 TL, ek saat 25 TL
- Motosiklet: ilk saat 30 TL, ek saat 15 TL

IntelliJ IDEA:
1. ZIP dosyasini cikart.
2. AkilliOtoparkYonetimSistemi klasorunu IntelliJ IDEA ile ac.
3. Main.java dosyasini calistir.
