
import entity.Kiosk24Hour;
import entity.Hour;
import storage.KioskSetStorage;
import storage.StationaryListStorage;


import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        StationaryListStorage kioskList = new StationaryListStorage("Кіоск #1", "вул. Дерибасівська, 25");
        fillKiosk(kioskList);

        System.out.println("Результати ListStorage: ");
        printResults(kioskList);

        // сортування за кількістю покупців
        Comparator<Hour> byBuyers = Comparator.comparingInt(Hour::getNumberOfBuyers);
        KioskSetStorage kioskSet = new KioskSetStorage("Кіоск #2", "вул. Шевченка, 10", byBuyers);
        fillKiosk(kioskSet);

        System.out.println("\nРезультати SetStorage:");
        printResults(kioskSet);
    }

    private static void fillKiosk(Kiosk24Hour kiosk) {
        kiosk.addHour(new Hour(0, 4, "Ніч, тихо"));
        kiosk.addHour(new Hour(6, 18, "Ранок, багато людей"));
        kiosk.addHour(new Hour(12, 35, "Обідній пік"));
        kiosk.addHour(new Hour(18, 22, "Вечір, нормально"));
        kiosk.addHour(new Hour(23, 2, "Останні покупці"));
    }

    private static void printResults(Kiosk24Hour kiosk) {
        System.out.println("Кіоск: " + kiosk.getName() + ", " + kiosk.getAddress());
        System.out.println("Загальна кількість покупців: " + kiosk.getTotalBuyers());
        System.out.println("Година з найменшою кількістю: " + kiosk.getHourWithMinBuyers());

        List<Hour> comments = kiosk.getCommentsContaining("пік");
        System.out.println("Коментарі з словом 'пік':");
        if (comments.isEmpty()) {
            System.out.println("  — немає");
        } else {
            comments.forEach(h -> System.out.println("  " + h));
        }
    }
}