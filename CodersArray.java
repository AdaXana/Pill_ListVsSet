// Array: estructura de datos ESTATICA indexada que almacena multiples valores del mismo tipo, se define el espacio de memoria al declararlo, los datos no se pueden eliminar.

public class CodersArray {
    public static void main(String[] args) {

        // Declaración y creación: 
        // tipo de dato + estructura [] + nombre de la coleccion + asignacion = {valores separados por ,}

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
                "Vacante1",
                "Vacante2"
        };

        // Longitud array con length
        System.out.println(codersArray.length); // 16, perfecto estan todas las plazas.


        // Acceso por índice.
        // System.out.println(codersArray[16]); // ERROR fuera de rango, indice empieza por 0 hasta 15.
        System.out.println(codersArray[0]);
        System.out.println(codersArray[15]);


        // Modificación limitada, solo modificación no reducción ni ampliación.

        codersArray [14] = "Guadalupe";
        codersArray [15] = "Ariadna";

        System.out.println(codersArray[14]);
        System.out.println(codersArray[15]);
  
        // Pongo la plaza de Ariadna en null porque desaparece, queda la vacante pero sin información.
        codersArray [15] =  null;
        System.out.println(codersArray[15]);
    }
}