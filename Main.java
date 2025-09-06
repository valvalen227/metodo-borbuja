
    import java.util.ArrayList;
import java.util.List;

    public class Main {
        public static void main(String[] args) {
            // 1. Crear una lista de números de tamaño 6
            List<Integer> numeros = new ArrayList<>();
            numeros.add(10);
            numeros.add(20);
            numeros.add(30);
            numeros.add(40);
            numeros.add(50);
            numeros.add(60);

            // 2. Sumar los valores usando foreach
            int suma = 0;
            for (int num : numeros) {
                suma += num;
            }
            System.out.println("La suma de los números es: " + suma);

            // 3. Crear una lista de nombres
            List<String> nombres = new ArrayList<>();
            nombres.add("Ana");
            nombres.add("Luis");
            nombres.add("Carlos");
            nombres.add("Marta");

            System.out.println("\nImprimir con for:");
            for (int i = 0; i < nombres.size(); i++) {
                System.out.println(nombres.get(i));
            }

            System.out.println("\nImprimir con foreach:");
            for (String nombre : nombres) {
                System.out.println(nombre);
            }

            System.out.println("\nImprimir con while:");
            int i = 0;
            while (i < nombres.size()) {
                System.out.println(nombres.get(i));
                i++;
            }
        }
    }

