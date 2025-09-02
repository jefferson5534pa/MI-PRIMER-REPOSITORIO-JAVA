import java.util.Scanner;

public class cine {
     public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

String[] pelis = {"Avatar","Titanic","Guerra Mundial Z","Matrix","Avengers End Game", "Spiderman No Way Home","JurassicPark","El Padrino","Shrek","ToyStory"};
 int cantPelis = 10;
     System.out.println("----------------------------------------------");
     System.out.print("Cuantos personas van a votar: ");
      System.out.println("\n----------------------------------------------");
    int n = leer.nextInt();
    if (n < 1) n = 1;
    if (n > 50) n = 50;

    int[] dpi = new int[n];
    int[][] votos = new int[n][cantPelis];
    int[] total = new int[cantPelis];
    boolean hecho = false;
    int opcion = 0;

        while (opcion != 8) {
            System.out.println("----------------------------------------------");
             System.out.println("----------- MENU --------------");
            System.out.println("\n1. Votar");
            System.out.println("2. Promedio");
            System.out.println("3. Totales");
            System.out.println("4. Mas y menos votada");
            System.out.println("5. Ordenar");
            System.out.println("6. Reporte por persona");
            System.out.println("7. Grafica");
            System.out.println("8. Salir");
             System.out.println("----------------------------------------------");
            System.out.print("Opcion: ");
            opcion = leer.nextInt();

            if (opcion == 1) {
            for (int i=0; i<n; i++) {
            System.out.print("DPI votante " + (i+1) + ": ");
            dpi[i] = leer.nextInt();
            for (int j=0; j<cantPelis; j++) {
            int p;
            do {
            System.out.print("Puntos para " + pelis[j] + " (1-5): ");
            p = leer.nextInt();
            } while (p<1 || p>5);
            votos[i][j] = p;
            }
        }
         hecho = true;
            }

         else if (opcion == 2) {
         if (!hecho) { System.out.println("Primero votar"); continue; }
         for (int j=0; j<cantPelis; j++) {
         int suma=0;
         for (int i=0; i<n; i++) suma+=votos[i][j];
        double prom = (double)suma/n;
        System.out.println(pelis[j]+" promedio "+prom);
            }
        }

         else if (opcion == 3) {
         if (!hecho) { System.out.println("Primero votar"); continue; }
         for (int j=0; j<cantPelis; j++) {
         int suma=0;
         for (int i=0; i<n; i++) suma+=votos[i][j];
         total[j]=suma;
         System.out.println(pelis[j]+" total "+suma);
            }
        }

         else if (opcion == 4) {
         if (!hecho) { System.out.println("Primero votar"); continue; }
         for (int j=0; j<cantPelis; j++) {
         int suma=0;
         for (int i=0; i<n; i++) suma+=votos[i][j];
         total[j]=suma;
            }
         int max=0, min=0;
         for (int j=1; j<cantPelis; j++) {
         if (total[j]>total[max]) max=j;
         if (total[j]<total[min]) min=j;
    }
        
        System.out.println("Mas votada: "+pelis[max]+" ("+total[max]+")");
        System.out.println("Menos votada: "+pelis[min]+" ("+total[min]+")");
            
    }

     else if (opcion == 5) {
     if (!hecho) { System.out.println("Primero votar"); continue; }
     for (int j=0; j<cantPelis; j++) {
     int suma=0;
     for (int i=0; i<n; i++) suma+=votos[i][j];
     total[j]=suma;
        }
     int[] idx = new int[cantPelis];
     for (int j=0; j<cantPelis; j++) idx[j]=j;

     for (int x=0; x<cantPelis-1; x++) {
     for (int y=0; y<cantPelis-1; y++) {
     if (total[idx[y]]>total[idx[y+1]]) {
     int aux=idx[y];
     idx[y]=idx[y+1];
     idx[y+1]=aux;
    }
        }
            }
     for (int k=0; k<cantPelis; k++) {
     int j=idx[k];
     System.out.println(pelis[j]+" "+total[j]);
    
    }
    }

     else if (opcion == 6) {
     if (!hecho) { System.out.println("Primero votar"); continue; }
     for (int i=0; i<n; i++) {
     int mejor=0, peor=0;
     for (int j=1; j<cantPelis; j++) {
     if (votos[i][j]>votos[i][mejor]) mejor=j;
     if (votos[i][j]<votos[i][peor]) peor=j;
        }
    System.out.println("DPI "+dpi[i]+" mejor "+pelis[mejor]+" peor "+pelis[peor]);
                }
            }

     else if (opcion == 7) {
     if (!hecho) { System.out.println("Primero votar"); continue; }
     for (int j=0; j<cantPelis; j++) {
     int suma=0;
     for (int i=0; i<n; i++) suma+=votos[i][j];
     total[j]=suma;
     System.out.print(pelis[j]+": ");
     for (int k=0; k<total[j]; k++) System.out.print("*");
     System.out.println(" ("+total[j]+")");
         }
    }
}       
        
        System.out.println("----------------------------------------------");
        
        
    
        System.out.println("Adios FIN DEL PROGRAMA");


         System.out.println("----------------------------------------------");
    }
}



































