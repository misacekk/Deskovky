import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<Deskovka> seznam = new ArrayList<>();
        seznam.add(new Deskovka("Člověče", 200));
        seznam.add(new Deskovka("Šachy", 400));

        boolean end = false;
        while (!end) {
            System.out.println("Menu");
            System.out.println("1 - Přidat deskovku");
            System.out.println("2 - Výpis všech deskovek");
            System.out.println("3 - Průměrná cena");
            System.out.println("4 - Smazat deskovku");
            System.out.println("5 - Seřadit deskovky dle ceny(nejmenší-největší)");
            System.out.println("6 - Zastavit");


            int volba = sc.nextInt();

            switch (volba) {
                case 1:
                    sc.nextLine();
                    System.out.println("Zadejte jméno deskovky");
                    String nazev = sc.nextLine();
                    System.out.println("Zadej cenu");
                    int cena = sc.nextInt();
                    sc.nextLine();
                    seznam.add(new Deskovka(nazev, cena));
                    break;
                case 2:
                    System.out.println("Seznam");
                    for (Deskovka m : seznam) {
                        System.out.println(m);
                    }
                    break;
                case 3:
                    System.out.println("Průměrná cena");
                    System.out.println(Vypisy.vypocetPrumerneCeny(seznam));
                    break;
                case 4:
                    System.out.println("Jakou hru chcete smazat? (0-x)");
                    int smazani = sc.nextInt();
                    System.out.println("Hra byla smazána.");
                    seznam.remove(smazani);
                    break;
                case 5:
                    System.out.println("Seřazené dle ceny");
                    seznam.sort(Comparator.comparingDouble(m -> m.getCena()));
                    for (Deskovka m : seznam) {
                        System.out.println(m);
                    }
                    break;
                case 6:
                    end = true;
            }
        }

    }
}