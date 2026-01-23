# Pill_ListVsSet

🚀 Clase Cápsula: List vs Set en Java
Este repositorio contiene los ejemplos prácticos utilizados para la clase cápsula sobre estructuras de datos en Java. El objetivo es mostrar la evolución desde estructuras estáticas hacia colecciones dinámicas e inteligentes.

📂 Contenido del Repositorio
CodersArray.java:

Concepto: Estructura estática.

Aprendizaje: Muestra cómo el tamaño se define al inicio y no puede cambiar. Si una Coder desaparece, dejamos un hueco null, pero la memoria sigue ocupada.

CodersList.java:

Concepto: Estructura dinámica indexada (ArrayList).

Aprendizaje: Implementación de un CRUD completo (Create, Read, Update, Delete) asociado a métodos reales de Java como .add(), .get(), y .remove().

CodersSet.java:

Concepto: Estructura de unicidad (HashSet).

Aprendizaje: Gestión de datos únicos, rapidez en búsquedas y unión de colecciones.

🕵️‍♀️ El Misterio de Cristina (The Bug/Feature)
Si ejecutas el archivo CodersSet.java, notarás algo curioso en la consola:

Coders: 17 (incluyendo las nuevas Jennifers).

Tutores: 5.

Total Comunidad: 21 (¿Espera... no deberían ser 22?).

¿Qué ha pasado? Java ha detectado que "Cristina" existe en ambos sets. Al realizar un addAll(), el HashSet protege la integridad de los datos eliminando automáticamente el duplicado. ¡Magia de colecciones!

🛠️ Tecnologías y Métodos
Java 21 (Uso de addFirst, addLast).

Interoperabilidad: Conversión de Array a List mediante Arrays.asList().

Similitud SQL: Relación de métodos con comandos SELECT, DELETE y TRUNCATE.