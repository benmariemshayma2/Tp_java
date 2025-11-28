
import java.util.ArrayList;
import java.util.Scanner;

public class ex3_1 {
   public ex3_1() {
   }

   public static int lectureN() {
      Scanner var0 = new Scanner(System.in);

      int var1;
      do {
         System.out.print("Donner le taille : ");
         var1 = var0.nextInt();
      } while(var1 <= 0);

      return var1;
   }

   public static void RemplirTAB(ArrayList<Integer> var0, int var1) {
      Scanner var2 = new Scanner(System.in);
      System.out.println("remplir le tableau");

      for(int var3 = 0; var3 < var1; ++var3) {
         int var4;
         do {
            System.out.println("donner T[" + var3 + "]");
            var4 = var2.nextInt();
         } while(var4 <= 0);

         var0.add(var4);
      }

   }

   public static ArrayList<Integer> CreerTpair(ArrayList<Integer> var0) {
      ArrayList var1 = new ArrayList();

      for(int var2 = 0; var2 < var0.size(); ++var2) {
         if ((Integer)var0.get(var2) % 2 == 0) {
            var1.add((Integer)var0.get(var2));
         }
      }

      return var1;
   }

   public static ArrayList<Integer> CreerTimpair(ArrayList<Integer> var0) {
      ArrayList var1 = new ArrayList();

      for(int var2 = 0; var2 < var0.size(); ++var2) {
         if ((Integer)var0.get(var2) % 2 != 0) {
            var1.add((Integer)var0.get(var2));
         }
      }

      return var1;
   }

   public static void Afficherlist(ArrayList<Integer> var0) {
      System.out.println(var0);
   }

   public static void main(String[] var0) {
      int var1 = lectureN();
      ArrayList var2 = new ArrayList();
      RemplirTAB(var2, var1);
      ArrayList var3 = CreerTpair(var2);
      ArrayList var4 = CreerTimpair(var2);
      System.out.println("les list sont");
      Afficherlist(var2);
      Afficherlist(var3);
      Afficherlist(var4);
   }
}
