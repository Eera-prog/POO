package Erronka;
import java.io.*;
import java.util.*;
public class Erronka {
	public static void main (String[] args) {
        final String FITXATEGIA = "C:\\Users\\1AWD-4\\eclipse-workspace\\Erronka\\src\\Erronka\\BerdintasunDatuak.csv";
        String[] goiburua = null;
        ArrayList<List<String>> datuak = new ArrayList<>(); // ArrayList

        // 1. KARGATU DATUAK
        try (BufferedReader irakurri = new BufferedReader(new FileReader(FITXATEGIA))) {
            String linea;
            boolean lehenengoa = true;
            while ((linea = irakurri.readLine()) != null) {
                if (lehenengoa) {
                    goiburua = linea.split(";");
                    lehenengoa = false;
                } else {
                    String[] zatia = linea.split(";");
                    datuak.add(Arrays.asList(zatia));
                }
            }
        } catch (IOException e) {
            System.out.println("Errorea fitxategia irakurtzean: " + e.getMessage());
            return;
        }

        if (datuak.isEmpty()) {
            System.out.println("Ez da daturik aurkitu.");
            return;
        }

        // 2. MENU NAGUSIA
        Scanner sc = new Scanner(System.in);
        int aukera;
        do {
            System.out.println("MENU NAGUSIA");
            System.out.println("1. Datuen bistaratzea herrialdeka");
            System.out.println("2. DIRUA parametroaren batazbestekoa");
            System.out.println("3. DENBORA parametroan batazbestekotik gora dauden herrialdeak");
            System.out.println("4. Herrialdearen balioak aldatu");
            System.out.println("5. Datuak gorde");
            System.out.println("6. Berdintasun gutxien duten herrialdeak");
            System.out.println("7. Irten");
            System.out.print("Aukeratu bat: ");

            while (!sc.hasNextInt()) {
                System.out.print("Zenbaki bat sartu: ");
                sc.next();
            }
            aukera = sc.nextInt(); sc.nextLine();
            System.out.println();

            switch (aukera) {
                case 1:
                    System.out.print("Sartu herrialdea: ");
                    String bilatu = sc.nextLine().trim(); //.trim Espazioak kentzeko
                    boolean aurkitua = false;
                    for (List<String> dat : datuak) {
                        if (dat.get(0).equalsIgnoreCase(bilatu)) {
                            for (String h : goiburua)			// for array ra sartzeko if aurkitzeko boolean false 
                                System.out.printf("%-12s", h); // sysf formatua imprimatzeko
                            System.out.println();
                            for (String z : dat)
                                System.out.printf("%-12s", z); // sysf formatua imprimatzeko
                            System.out.println("\n");
                            aurkitua = true;
                            break;
                        }
                    }
                    if (!aurkitua) System.out.println("Herrialdea ez da aurkitu.\n");
                    break;

                case 2:
                    double totala = 0;
                    int posDirua = 3;
                    for (List<String> dat : datuak)
                        totala += Double.parseDouble(dat.get(posDirua));
                    double batazbestekoa = totala / datuak.size();
                    System.out.printf("DIRUA parametroaren batazbestekoa: %.2f%n%n", batazbestekoa); // sysf formatua imprimatzeko
                    break;

                case 3:
                    int posDenbora = 5;
                    double t = 0;
                    for (List<String> dat : datuak)
                        t += Double.parseDouble(dat.get(posDenbora));
                    double bataz = t / datuak.size();
                    System.out.printf("DENBORA batazbestekoa: %.2f%n", bataz); // sysf formatua imprimatzeko
                    System.out.println("Batazbestetik gora dauden herrialdeak:");
                    for (List<String> dat : datuak) {
                        double val = Double.parseDouble(dat.get(posDenbora));
                        if (val > bataz)
                            System.out.printf("%s (%.2f)%n", dat.get(0), val); // sysf formatua imprimatzeko
                    }
                    System.out.println();
                    break;

                case 4:
                    System.out.print("Sartu herrialdea: ");
                    String herrialdea = sc.nextLine().trim();
                    boolean topatua = false;
                    for (List<String> dat : datuak) {
                        if (dat.get(0).equalsIgnoreCase(herrialdea)) { // Parametroak funtzioa eta emaitza (badauka)
                            topatua = true;
                            try {
                                for (int i = 2; i <= 7; i++) {
                                    System.out.print(goiburua[i] + " (0-100): ");
                                    double bal = sc.nextDouble();
                                    if (bal < 0 || bal > 100) throw new Exception();
                                    dat.set(i, String.format("%.2f", bal));
                                }
                                sc.nextLine();
                                System.out.println("Balioak egoki aldatu dira.\n");
                            } catch (Exception e) {
                                System.out.println("Errorea: balio okerrak.\n");
                                sc.nextLine();
                            }
                            break;
                        }
                    }
                    if (!topatua) System.out.println("Herrialdea ez da aurkitu.\n");
                    break;

                case 5:
                    try (PrintWriter pw = new PrintWriter(new FileWriter(FITXATEGIA))) {
                        pw.println(String.join(";", goiburua));
                        for (List<String> dat : datuak)
                            pw.println(String.join(";", dat));
                        System.out.println("Datuak ondo gorde dira.\n");
                    } catch (IOException e) {
                        System.out.println("Errorea gordetzean.\n");
                    }
                    break;

                case 6:
                    int posBoterea = 6;
                    datuak.sort(Comparator.comparingDouble(dat -> Double.parseDouble(dat.get(posBoterea))));
                    System.out.println("Berdintasun gutxien duten 3 herrialdeak:");
                    for (int i = 0; i < Math.min(3, datuak.size()); i++)
                        System.out.println((i + 1) + ". " + datuak.get(i).get(0));
                    System.out.println();
                    break;

                case 7:
                    System.out.println("Exekuzioaren bukaera.");
                    break;

                default:
                    System.out.println("Aukera baliogabea.\n");
            }

        } while (aukera != 7);

        sc.close();
    }
	
}

		
	


        


		
	


