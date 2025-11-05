import java.util.*;




public class Main {

    /*
    }
    public static void main(String[] args) {

      Scanner name = new Scanner(System.in);
      System.out.println("please enter your name :");
      String nom = name.nextLine();
      System.out.println("hello" + nom);

      Scanner number = new Scanner(System.in);
      System.out.println("Please enter a number :");
      int num = number.nextInt();
      for ( int i = num; i >=0; i--){
          System.out.println(i);

      }
    }
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            Random n = new Random();

            int secret = n.nextInt(10) + 1;
            int guess = 0;
            while (guess != secret) {
                System.out.println("Devinez le nombre :");
                guess = input.nextInt();
                if (guess > secret) {
                    System.out.println("Trop grand ! Essayez encore.");

                } else if (guess < secret) {
                    System.out.println("Trop petit ! Essayez encore.");
                } else {
                    System.out.println("Bravo ! Vous avez trouvé.");


                }
            }
        }

        static float solde = 0;

        public static void depot(Scanner s) {
            System.out.println("Donnez moi un montant:");
            float montant = s.nextFloat();
            solde += montant;
            System.out.println("Dépôt effectué avec succès. ");
        }

        public static void retrait(Scanner s) {
            System.out.println("Donnez moi un montant:");
            float montant = s.nextFloat();
            if (montant > solde) {
                System.out.println("Solde insuffisant");
            } else {
                solde -= montant;
                System.out.println("Retrait effectué. Solde = " + solde);
            }
        }

        public static void main(String[] args) {
            Scanner s = new Scanner(System.in);

            System.out.println("Entrer votre nom:");
            String name = s.nextLine();
            System.out.println("Votre nom est: " + name);

            int choix;
            do {
                System.out.println("\n1. Consulter le solde\n2. Dépôt\n3. Retrait\n4. Quitter");
                System.out.println("Donnez moi un choix:");
                choix = s.nextInt();

                switch (choix) {
                    case 1 :
                        System.out.println("Le solde = " + solde);
                        break;
                    case 2 :
                        depot(s);
                        break;

                    case 3 :
                        retrait(s);
                        break;
                    case 4 :
                        System.out.println("On va quitter");
                        break;
                    default :
                        System.out.println("Choix invalide !");
                }
            } while (choix != 4);
        }
    }

    public static void main(String[] args) {
        int[] tableau = {1, 4, 2, 3, 8, 1, 3, 5, 9};
        Arrays.sort(tableau);
        System.out.println(tableau.LinkedHashet);
        System.out.println("Tableau  : " + liste);

        LinkedHashSet<Integer> setSansDoublons = new LinkedHashSet<>(liste);
        Collection.reverse(tableau);
        int[] Deuxiememax = new int[tableau.length[1]].
                System.out.println("deuxième max :" + Deuxiememax);
    }
*/
        public static void main(String[] args) {
            Integer[] tableau = {1, 4, 2, 3, 8, 1, 3, 5, 9};
            Arrays.sort(tableau);
            System.out.println("Tableau trié : " + Arrays.toString(tableau));

            List<Integer> liste = Arrays.asList(tableau);
            Collections.reverse(liste);
            System.out.println("Tableau inversé : " + liste);
            List<Integer> listeUnique = new ArrayList<>(new LinkedHashSet<>(liste));
            int deuxiemeMax = listeUnique.get(1);
            System.out.println("Deuxième max : " + deuxiemeMax);
        }
    }

