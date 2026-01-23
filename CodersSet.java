import java.util.*;

public class CodersSet {
    public static void main(String[] args) {
        
        String[] codersArray = {
                "Patata",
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
                "Ingrid"
        };

        // Declaración y creación
        // tipo HashSet + <tipo de datos> + nombre de la coleccion asignacion = new HashSet<>() para inicializarlo.
        HashSet<String> codersSet = new HashSet<>(Arrays.asList(codersArray));

        // Elimina los duplicados automaticamente, no los registra.
        System.out.println("Tamaño del Set: " + codersSet.size());


        // Los Set no son indexados por los que no respetan el orden
        System.out.println("\nSet de Coders (orden distinto): \n" + codersSet);


        // Busquedas mas rapidas (buscamos por .contains) con el match de los hash. Boolean
        // = READ 
        System.out.println("\n¿Está Ariadna? " + codersSet.contains("Ariadna")); 
        System.out.println("\n¿Está Leonela? " + codersSet.contains("Leonela"));


        // Eliminación = DELETE no usamos índice, usamos el OBJETO
        codersSet.remove("Patata"); 
        System.out.println("Patata eliminada . ¿Sigue aquí? " + codersSet.contains("Patata"));


        // Modificación = UPDATE en los Sets no existe el método .set() porque no hay índices.
        // La forma de "actualizar" es: Borrar el viejo con .remove() + Añadir el nuevo con .add()
        // Se acabo la campana para Jennifer y vuelven a estar las dos en clase.
        codersSet.remove("Jennifer");
        codersSet.add("JenniferCC");
        codersSet.add("JenniferCB");


        // Creamos otro Set para trabajar con dos colecciones conjuntamente = CREATE
        HashSet<String> tutores = new HashSet<>(Arrays.asList( "Carla", "Cristina", "Ana", "Alexandra", "Daniel"));
        System.out.println("\nSet de tutores: \n" + tutores);


        // Generamos FemCodersP8 volcando primero data coders y despues data tutores y tenemos todo unificado.
        HashSet<String> femCodersP8 = new HashSet<>(codersSet);
        femCodersP8.addAll(tutores);
        System.out.println("\nSet completo FemCoders P8: \n" +femCodersP8);
        System.out.println("\nTotal coders: " + codersSet.size() + "\nTotal tutores:" +tutores.size());
        System.out.println("\nTotal FemCoders P8: " + femCodersP8.size() + "  Os cuadra??"); 

        // Limpieza del Set, se acaba nuestra promocion P8 = TRUNCATE
        femCodersP8.clear();
        System.out.println("\nSet de Fem Coders preparado para la P9: " + femCodersP8.size());
    }
}
