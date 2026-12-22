/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package carnetsport;

import java.util.*;
import java.nio.file.*;

/**
 *
 * @author juliettecostamagna
 */
public class CarnetSport {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws java.io.IOException {
        // TODO code application logic here

        Scanner sc = new Scanner(System.in);
        List<String> seances = new ArrayList<>();
        Path f = Path.of("seances.txt");
        if (Files.exists(f)) {
            seances.addAll(Files.readAllLines(f));
        }
        while (true) {
            System.out.println("1.Ajouter 2.Afficher 3.Total 0.Quitter");
            String choix = sc.nextLine();
            if (choix.equals("0")) {
                break;
            }
            Files.write(f, seances);
            if (choix.equals("1")) {
                System.out.println("Sport ?");
                String sport = sc.nextLine();
                System.out.println("Minutes ?");
                int duree = Integer.parseInt(sc.nextLine());
                seances.add(sport + ";" + duree);
            }
            if (choix.equals("2")) {
                for (String s : seances) {
                    System.out.println(s.replace(";", " : ") + " min");
                }
            }
            if (choix.equals("3")) {
                int total = 0;
                for (String s : seances) {
                    total += Integer.parseInt(s.split(";")[1]);
                }
                System.out.println("Total : " + total + " min");
            }// ICI
        }
    }
}
