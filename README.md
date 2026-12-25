tienda-software-jdbc

Aplicación de escritorio en Java (Swing) con JDBC para la gestión de una tienda de software (práctica UD2 de DAM). Permite administrar 4 tablas relacionadas con persistencia en MySQL/MariaDB, recarga automática de vistas y configuración externa flexible.

Características principales

Arquitectura MVC limpia: código organizado de forma simétrica por tabla y operación (añadir, modificar, eliminar, etc.) en Modelo y Controlador.

Base de datos y CRUD completo: 4 tablas enlazadas con tipos String, float y LocalDate, enum en combos y 182 registros reales (50 / 50 / 50 / 32) con recarga global automática de todas las pestañas tras cada cambio.

Conexión configurable y auto-creación:

Cuadro de diálogo de conexión completo (IP, puerto, nombre de BD y credenciales de usuario y administrador).

Generación automática de config.properties con valores por defecto si no existe.

Creación automática del esquema y las tablas en el primer arranque.

Búsqueda multicriterio: ventana independiente con ButtonGroup de 4 JRadioButton para filtrar por distintos campos de la base de datos y tabla propia de resultados.

Interfaz y ciclo de vida: personalización visual (iconos, cabeceras, pestañas, botones y DatePicker), ventana Acerca de desde el menú y diálogo de confirmación al salir con cierre limpio de la conexión JDBC.

Requisitos

Java (JDK/JRE 17 o superior recomendado).

Servidor MySQL / MariaDB en ejecución (por ejemplo, a través de XAMPP/LAMPP).

Cómo ejecutar el JAR

Asegúrate de tener el servicio de MySQL/MariaDB iniciado.

Descarga o localiza el archivo .jar ejecutable en la carpeta de distribución del proyecto.

Ejecútalo haciendo doble clic sobre él o desde la terminal:

java -jar tienda-software-jdbc.jar


Nota: En el primer inicio, si no existe config.properties ni la base de datos, la aplicación los creará automáticamente. Puedes ajustar la IP, el puerto, la base de datos y las credenciales en cualquier momento desde el cuadro de diálogo de conexión.

Documentación (Javadoc)

La documentación generada con Javadoc está disponible en la carpeta del repositorio:

docs/javadoc/index.html

Para consultarla, abre ese archivo en cualquier navegador web.
