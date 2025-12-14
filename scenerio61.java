/**
 * Write a description of class Book here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class scenerio61 {
    public static void main(String[] args) {

        String categories[] = {"Fiction", "Nepali"};

        String titles[][] = new String[2][1];
        double prices[][] = new double[2][1];

        titles[0][0] = "Chhakka Panja";
        prices[0][0] = 990.0;

        titles[1][0] = "Kabaddi";
        prices[1][0] = 560.0;

        for(int i = 0; i < 2; i++) {
            System.out.println(categories[i]);
            System.out.println(titles[i][0]);
            System.out.printf("%.2f\n", prices[i][0]);
        }
    }
}