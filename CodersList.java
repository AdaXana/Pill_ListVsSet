import java.util.ArrayList;
import java.util.Arrays;

// ArrayList -> List: estructura de datos DINAMICA indexada que almacena multiples valores del mismo tipo. Reserva o elimina referencias de memoria segun vamos usandolo.

public class CodersList {
    public static void main(String[] args) {

        String[] codersArray = {
                "Anna",
                "Cristina",
                "Geraldine",
                "Graciela",
                "Jennifer",
                "Jennifer",
                "Leonela",
                "Lorena",
                "Manon",
                "Marie Charlotte",
                "María Eva",
                "María José",
                "Patricia",
                "Sukaina",
                "Guadalupe",
                "Vacante2"
        };

        // Declaración y creación
        // tipo ArrayList + <tipo de datos> + nombre de la coleccion asignacion = new ArrayList<>() para inicializarlo. 

        // ArrayList<String> codersList = new ArrayList<>();
        // codersList.addAll(Arrays.asList(codersArray));
        ArrayList<String> codersList = new ArrayList<>(Arrays.asList(codersArray));

        // Ejemplo de sitaxis mas corta y ejemplo de int(dato primitivo) equivalente con tipo Object Integer y crea la clase.
        // var coders = new ArrayList<String>();
        // var numbers = new ArrayList<Integer>(); // atencion aquí lo que antes era int, ahora es Integer.

        System.out.println("\nLista de Coders:\n " + codersList);
        // Tamaño antes usabamos en array .length ahora usamos .size
        System.out.println(codersList.size());


        // // Eliminación = DELETE
        codersList.remove(15);
        System.out.println(codersList.size());


        // Inserción = CREATE
        codersList.addFirst("Patata");
        System.out.println(codersList.size());
        codersList.addLast("Ingrid");
        System.out.println(codersList.size());
        System.out.println("\nLista de Coders completa (patata incluida): \n" + codersList);



        // Acceso inicio, fin  y  las 3 marias = READ
        System.out.println(codersList.getFirst());
        System.out.println(codersList.get(10));
        System.out.println(codersList.get(11));
        System.out.println(codersList.get(12));
        System.out.println(codersList.getLast());


        // Modificación = UPDATE
        codersList.set(10, "M. Charlotte");
        codersList.set(11, "M. Eva");
        codersList.set(12, "M. José");
        System.out.println("\nCoders modificadas:\n " + codersList.subList(10, 13));


        // Limpieza de la lista, se acaba nuestra promocion P8 = TRUNCATE

        codersList.clear();
        System.out.println("\nLista de Coders preparada para la P9:\n " + codersList);
        System.out.println(codersList.size());
    }
}