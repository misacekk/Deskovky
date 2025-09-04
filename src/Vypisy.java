import java.util.List;

public class Vypisy {
    public static double vypocetPrumerneCeny(List<Deskovka> seznam) {
        double soucet = 0;
        for (Deskovka m : seznam) {
            soucet += m.getCena();
        }
        return soucet / seznam.size();
    }

}