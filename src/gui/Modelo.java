package gui;

import java.io.*;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Properties;

/**
 * Capa de acceso a datos y persistencia del patrón MVC en
 * {@code PracticaUD2RobertoTorroba}.
 *
 * <p>Gestiona la carga de parámetros desde propiedades, la conexión JDBC
 * contra MySQL/MariaDB, la inicialización automática del esquema desde
 * {@code sql/basedatos_java.sql} si la base aún no existe y las operaciones
 * de catálogo consumidas por {@link Controlador}.</p>
 */
public class Modelo {
    /** Dirección IP o nombre de host del servidor de base de datos. */
    private String ip;
    /** Puerto TCP del servicio JDBC. */
    private String port;
    /** Nombre de la base de datos de la tienda de software. */
    private String base;
    /** Nombre de usuario para la conexión. */
    private String user;
    /** Contraseña del usuario de base de datos. */
    private String password;
    /** Contraseña de administración para acciones protegidas en la interfaz. */
    private String adminPassword;

    /** Conexión JDBC activa con el servidor. */
    private Connection conexion;

    /**
     * Devuelve la dirección IP o host configurado.
     *
     * @return host de base de datos
     */
    public String getIp() {
        return ip;
    }

    /**
     * Devuelve el puerto configurado para la conexión.
     *
     * @return puerto de base de datos
     */
    public String getPort() {
        return port;
    }

    /**
     * Devuelve el nombre de la base de datos configurado.
     *
     * @return nombre del esquema
     */
    public String getBase() {
        return base;
    }

    /**
     * Devuelve el usuario de conexión configurado.
     *
     * @return nombre de usuario
     */
    public String getUser() {
        return user;
    }

    /**
     * Devuelve la contraseña del usuario de base de datos.
     *
     * @return contraseña de conexión
     */
    public String getPassword() {
        return password;
    }

    /**
     * Devuelve la contraseña administrativa configurada.
     *
     * @return contraseña de administración
     */
    public String getAdminPassword() {
        return adminPassword;
    }
    /**
     * Construye el modelo y carga los parámetros iniciales desde el fichero de
     * propiedades mediante {@code getPropValues()}.
     */
    public Modelo() {
        getPropValues();
    }

    /**
     * Establece la conexión JDBC con la base de datos configurada.
     *
     * <p>Si la conexión directa falla, intenta conectar al servidor sin
     * especificar base de datos y ejecuta por bloques (separados por {@code --})
     * el script {@code sql/basedatos_java.sql} para crear el esquema.</p>
     */
    void conectar() {
        try {
            conexion = DriverManager.getConnection(
                    "jdbc:mysql://" + ip + ":" + port + "/" + base, user, password);
        } catch (SQLException e) {
            System.err.println("Fallo conexion inicial: " + e.getMessage());
            try {
                conexion = DriverManager.getConnection(
                        "jdbc:mysql://" + ip + ":" + port + "/", user, password);
                PreparedStatement statement = null;
                String code = leerFichero();
                String[] query = code.split("--");
                for (String aQuery : query) {
                    statement = conexion.prepareStatement(aQuery);
                    statement.executeUpdate();
                }
                assert statement != null;
                statement.close();
            } catch (SQLException | IOException ex) {
                ex.printStackTrace();
            }
        }
    }

    /**
     * Cierra la conexión JDBC activa si existe y libera la referencia.
     */
    void desconectar() {
        try {
            if (conexion != null) {
                conexion.close();
                conexion = null;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Lee el script SQL de inicialización desde {@code sql/basedatos_java.sql}
     * concatenando sus líneas en una única cadena.
     *
     * @return contenido completo del script SQL
     * @throws IOException si ocurre un error al abrir o leer el fichero
     */
    private String leerFichero() throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("sql/basedatos_java.sql"));
        String linea;
        StringBuilder stringBuilder = new StringBuilder();
        while ((linea = reader.readLine()) != null) {
            stringBuilder.append(linea);
            stringBuilder.append(" ");
        }
        return stringBuilder.toString();
    }



    // ***** CREADORES *****

    /**
     * Inserta un nuevo creador en la tabla {@code creadores}.
     *
     * @param nombre      nombre del creador o desarrollador
     * @param descripcion descripción breve del creador
     * @param pais        país de origen o sede
     * @param fecha       fecha de fundación; si es {@code null}, se almacena
     *                    {@code NULL} en SQL
     */
    void insertarCreador(String nombre, String descripcion, String pais, LocalDate fecha) {
        String sentenciaSql = "INSERT INTO creadores(nombre, descripcion, pais, fechafundacion) VALUES (?,?,?,?)";
        PreparedStatement sentencia = null;
        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setString(1, nombre);
            sentencia.setString(2, descripcion);
            sentencia.setString(3, pais);
            sentencia.setDate(4, fecha != null ? Date.valueOf(fecha) : null);
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (sentencia != null) {
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
    /**
     * Actualiza los datos de un creador existente identificado por su clave
     * primaria.
     *
     * @param nombre          nuevo nombre del creador
     * @param descripcion     nueva descripción del creador
     * @param pais            nuevo país asociado
     * @param fechaFundacion  nueva fecha de fundación; si es {@code null}, se
     *                        guarda {@code NULL}
     * @param idCreador       identificador del registro a modificar
     */
    void modificarCreador(String nombre, String descripcion, String pais, LocalDate fechaFundacion, int idCreador) {
        String sentenciaSql = "UPDATE creadores SET nombre=?, descripcion=?, pais=?, fechafundacion=? WHERE idcreador=?";
        PreparedStatement sentencia = null;
        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setString(1, nombre);
            sentencia.setString(2, descripcion);
            sentencia.setString(3, pais);
            sentencia.setDate(4, fechaFundacion != null ? Date.valueOf(fechaFundacion) : null);
            sentencia.setInt(5, idCreador);
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (sentencia != null) {
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
    /**
     * Elimina de {@code creadores} el registro correspondiente al identificador
     * indicado.
     *
     * @param idCreador identificador del creador a borrar
     */
    void borrarCreador(int idCreador) {
        String sentenciaSql = "DELETE FROM creadores WHERE idcreador=?";
        PreparedStatement sentencia = null;
        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setInt(1, idCreador);
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (sentencia != null) {
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
    /**
     * Consulta todos los creadores con alias de columna listos para su
     * representación en tabla.
     *
     * @return {@link ResultSet} con los registros de {@code creadores}, o
     *         {@code null} si falla la consulta
     */
    ResultSet consultarCreadores() {
        String sentenciaSql = "SELECT idcreador AS 'ID', " +
                "nombre AS 'Nombre', " +
                "descripcion AS 'Descripción', " +
                "pais AS 'País', " +
                "fechafundacion AS 'Fecha fundación' " +
                "FROM creadores";
        PreparedStatement sentencia = null;
        ResultSet resultado = null;
        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            resultado = sentencia.executeQuery();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return resultado;
    }

    /**
     * Consulta todos los creadores con alias de columna listos para su
     * representación en tabla.
     *
     * @return {@link ResultSet} con los registros de {@code creadores}, o
     *         {@code null} si falla la consulta
     */
    ResultSet buscarCreadores(String palabra) {
        String filtro = (palabra == null) ? "" : palabra.trim();
        String sentenciaSql = "SELECT idcreador AS 'ID', " +
                "nombre AS 'Nombre', " +
                "descripcion AS 'Descripción', " +
                "pais AS 'País', " +
                "fechafundacion AS 'Fecha fundación' " +
                "FROM creadores " +
                "WHERE LOWER(nombre) LIKE LOWER(?) " +
                "   OR LOWER(descripcion) LIKE LOWER(?) " +
                "   OR LOWER(pais) LIKE LOWER(?)";

        PreparedStatement sentencia = null;
        ResultSet resultado = null;
        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            String patron = "%" + filtro + "%";
            sentencia.setString(1, patron);
            sentencia.setString(2, patron);
            sentencia.setString(3, patron);
            resultado = sentencia.executeQuery();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return resultado;
    }

    /**
     * Comprueba en la base de datos si ya existe un creador con el nombre
     * indicado mediante la función almacenada {@code existeNombreCreador}.
     *
     * @param nombre nombre del creador a verificar
     * @return {@code true} si existe al menos una coincidencia; {@code false}
     *         en caso contrario o ante error SQL
     */
    boolean creadorYaExiste(String nombre) {
        String consulta = "SELECT existeNombreCreador(?)";
        boolean nombreExists = false;
        try (PreparedStatement function = conexion.prepareStatement(consulta)) {
            function.setString(1, nombre);
            try (ResultSet rs = function.executeQuery()) {
                if (rs.next()) {
                    nombreExists = rs.getBoolean(1);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return nombreExists;
    }

    // ***** LICENCIAS *****

    /**
     * Inserta una nueva licencia en la tabla {@code licencias}.
     *
     * @param nombre        nombre identificativo de la licencia
     * @param descripcion   descripción o condiciones resumidas de uso
     * @param tipoLicencia  clasificación asociada (por ejemplo, valor de
     *                      {@code TipoLicencia})
     * @param fechaCreacion fecha de creación de la licencia; si es {@code null},
     *                      se almacena {@code NULL} en SQL
     */
    void insertarLicencia(String nombre, String descripcion, String tipoLicencia, LocalDate fechaCreacion) {
        String sentenciaSql = "INSERT INTO licencias(nombre, descripcion, tipolicencia, fechacreacion) VALUES (?,?,?,?)";
        PreparedStatement sentencia = null;
        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setString(1, nombre);
            sentencia.setString(2, descripcion);
            sentencia.setString(3, tipoLicencia);
            sentencia.setDate(4, fechaCreacion != null ? Date.valueOf(fechaCreacion) : null);
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (sentencia != null) {
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /**
     * Actualiza los datos de una licencia existente identificada por su clave
     * primaria.
     *
     * @param nombre        nuevo nombre de la licencia
     * @param descripcion   nueva descripción de la licencia
     * @param tipoLicencia  nuevo tipo de licencia
     * @param fechaCreacion nueva fecha de creación; si es {@code null}, se
     *                      guarda {@code NULL}
     * @param idLicencia    identificador del registro a modificar
     */
    void modificarLicencia(String nombre, String descripcion, String tipoLicencia, LocalDate fechaCreacion, int idLicencia) {
        String sentenciaSql = "UPDATE licencias SET nombre=?, descripcion=?, tipolicencia=?, fechacreacion=? WHERE idlicencia=?";
        PreparedStatement sentencia = null;
        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setString(1, nombre);
            sentencia.setString(2, descripcion);
            sentencia.setString(3, tipoLicencia);
            sentencia.setDate(4, fechaCreacion != null ? Date.valueOf(fechaCreacion) : null);
            sentencia.setInt(5, idLicencia);
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (sentencia != null) {
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /**
     * Elimina de {@code licencias} el registro correspondiente al identificador
     * indicado.
     *
     * @param idLicencia identificador de la licencia a borrar
     */
    void borrarLicencia(int idLicencia) {
        String sentenciaSql = "DELETE FROM licencias WHERE idlicencia=?";
        PreparedStatement sentencia = null;
        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setInt(1, idLicencia);
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (sentencia != null) {
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /**
     * Consulta todas las licencias con alias de columna preparados para su
     * visualización en tabla.
     *
     * @return {@link ResultSet} con los registros de {@code licencias}, o
     *         {@code null} si falla la consulta
     */
    ResultSet consultarLicencias() {
        String sentenciaSql = "SELECT idlicencia AS 'ID', " +
                "nombre AS 'Nombre', " +
                "descripcion AS 'Descripción', " +
                "tipolicencia AS 'Tipo de licencia', " +
                "fechacreacion AS 'Fecha de creación' " +
                "FROM licencias";
        PreparedStatement sentencia = null;
        ResultSet resultado = null;
        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            resultado = sentencia.executeQuery();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return resultado;
    }

    /**
     * Busca licencias cuyo nombre o descripción contengan el texto indicado
     * (insensible a mayúsculas).
     *
     * @param palabra texto de filtrado; si es {@code null}, se trata como
     *                cadena vacía
     * @return {@link ResultSet} con las coincidencias, o {@code null} si ocurre
     *         un error SQL
     */
    ResultSet buscarLicencias(String palabra) {
        String filtro = (palabra == null) ? "" : palabra.trim();
        String sentenciaSql = "SELECT idlicencia AS 'ID', " +
                "nombre AS 'Nombre', " +
                "descripcion AS 'Descripción', " +
                "tipolicencia AS 'Tipo de licencia', " +
                "fechacreacion AS 'Fecha de creación' " +
                "FROM licencias " +
                "WHERE LOWER(nombre) LIKE LOWER(?) " +
                "   OR LOWER(descripcion) LIKE LOWER(?)";

        PreparedStatement sentencia = null;
        ResultSet resultado = null;
        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            String patron = "%" + filtro + "%";
            sentencia.setString(1, patron);
            sentencia.setString(2, patron);
            resultado = sentencia.executeQuery();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return resultado;
    }

    /**
     * Comprueba en la base de datos si ya existe una licencia con el nombre
     * indicado mediante la función almacenada {@code existeNombreLicencia}.
     *
     * @param nombre nombre de la licencia a verificar
     * @return {@code true} si existe al menos una coincidencia; {@code false}
     *         en caso contrario o ante error SQL
     */
    boolean existeNombreLicencia(String nombre) {
        String consulta = "SELECT existeNombreLicencia(?)";
        boolean nombreExists = false;
        try (PreparedStatement function = conexion.prepareStatement(consulta)) {
            function.setString(1, nombre);
            try (ResultSet rs = function.executeQuery()) {
                if (rs.next()) {
                    nombreExists = rs.getBoolean(1);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return nombreExists;
    }

    // ***** SOFTWARE LIBRE *****

    /**
     * Inserta un registro de software libre en la tabla {@code softwarelibre}.
     *
     * @param nombre           nombre del programa
     * @param descripcion      descripción funcional del software
     * @param idCreador        identificador del creador en {@code creadores}
     * @param idLicencia       identificador de la licencia en {@code licencias}
     * @param sistemaOperativo sistema operativo compatible
     * @param tipoProducto     categoría funcional del producto
     * @param fecha            fecha de publicación; si es {@code null}, se
     *                         almacena {@code NULL}
     */
    void insertarSoftwareLibre(String nombre, String descripcion, int idCreador, int idLicencia, String sistemaOperativo,
                               String tipoProducto, LocalDate fecha) {
        String sentenciaSql = "INSERT INTO softwarelibre(nombre, descripcion, idcreador,idlicencia,sistemaoperativo," +
                "tipoproducto,fechapublicacion) VALUES (?,?,?,?,?,?,?)";
        PreparedStatement sentencia = null;
        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setString(1, nombre);
            sentencia.setString(2, descripcion);
            sentencia.setInt(3, idCreador);
            sentencia.setInt(4, idLicencia);
            sentencia.setString(5, sistemaOperativo);
            sentencia.setString(6, tipoProducto);
            sentencia.setDate(7, fecha != null ? Date.valueOf(fecha) : null);
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (sentencia != null) {
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /**
     * Actualiza un registro de software libre existente identificado por su
     * clave primaria.
     *
     * @param nombre           nuevo nombre del programa
     * @param descripcion      nueva descripción del programa
     * @param idCreador        nuevo identificador de creador
     * @param idLicencia       nuevo identificador de licencia
     * @param sistemaOperativo nuevo sistema operativo compatible
     * @param tipoProducto     nueva categoría del producto
     * @param fecha            nueva fecha de publicación; si es {@code null}, se
     *                         guarda {@code NULL}
     * @param idsoftware       identificador del registro a modificar
     */
    void modificarSoftwareLibre(String nombre, String descripcion, int idCreador, int idLicencia, String sistemaOperativo,
                                String tipoProducto, LocalDate fecha, int idsoftware) {
        String sentenciaSql = "UPDATE softwarelibre SET nombre = ?, descripcion = ?, idcreador= ?, idlicencia = ?," +
                "sistemaoperativo = ?, tipoproducto = ?, fechapublicacion = ? WHERE idsoftwarelibre = ?";
        PreparedStatement sentencia = null;
        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setString(1, nombre);
            sentencia.setString(2, descripcion);
            sentencia.setInt(3, idCreador);
            sentencia.setInt(4, idLicencia);
            sentencia.setString(5, sistemaOperativo);
            sentencia.setString(6, tipoProducto);
            sentencia.setDate(7, fecha != null ? Date.valueOf(fecha) : null);
            sentencia.setInt(8, idsoftware);
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (sentencia != null) {
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /**
     * Elimina de {@code softwarelibre} el registro indicado por su identificador.
     *
     * @param idLibre identificador del software libre a borrar
     */
    void borrarSoftwareLibre(int idLibre) {
        String sentenciaSql = "DELETE FROM softwarelibre WHERE idsoftwarelibre = ?";
        PreparedStatement sentencia = null;
        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setInt(1, idLibre);
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (sentencia != null) {
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /**
     * Consulta el catálogo completo de software libre uniendo creadores y
     * licencias para mostrar etiquetas legibles en tabla.
     *
     * @return {@link ResultSet} con los registros de {@code softwarelibre}, o
     *         {@code null} si falla la consulta
     */
    ResultSet consultarSoftwareLibre() {
        String sentenciaSql = "SELECT sl.idsoftwarelibre AS 'ID', " +
                "sl.nombre AS 'Nombre', " +
                "sl.descripcion AS 'Descripción', " +
                "CONCAT(c.idcreador, ' - ', c.nombre) AS 'Creador', " +
                "CONCAT(l.idlicencia, ' - ', l.nombre) AS 'Licencia', " +
                "sl.sistemaoperativo AS 'Sistema operativo', " +
                "sl.tipoproducto AS 'Tipo de producto', " +
                "sl.fechapublicacion AS 'Fecha de publicación' " +
                "FROM softwarelibre AS sl " +
                "INNER JOIN creadores AS c ON c.idcreador = sl.idcreador " +
                "INNER JOIN licencias AS l ON l.idlicencia = sl.idlicencia";
        PreparedStatement sentencia = null;
        ResultSet resultado = null;
        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            resultado = sentencia.executeQuery();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return resultado;
    }

    /**
     * Busca software libre filtrando por coincidencia parcial (insensible a
     * mayúsculas) en nombre del programa, nombre del creador o nombre de la
     * licencia.
     *
     * @param palabra texto de búsqueda; si es {@code null}, se trata como
     *                cadena vacía
     * @return {@link ResultSet} con las coincidencias, o {@code null} si ocurre
     *         un error SQL
     */
    ResultSet buscarSoftwareLibre(String palabra, int idCreador, int idLicencia, ArrayList<String> sistemasOperativos) {
        String filtro = (palabra == null) ? "" : palabra.trim();

        String sentenciaSql = "SELECT sl.idsoftwarelibre AS 'ID', " +
                "sl.nombre AS 'Nombre', " +
                "sl.descripcion AS 'Descripción', " +
                "CONCAT(c.idcreador, ' - ', c.nombre) AS 'Creador', " +
                "CONCAT(l.idlicencia, ' - ', l.nombre) AS 'Licencia', " +
                "sl.sistemaoperativo AS 'Sistema operativo', " +
                "sl.tipoproducto AS 'Tipo de producto', " +
                "sl.fechapublicacion AS 'Fecha de publicación' " +
                "FROM softwarelibre AS sl " +
                "INNER JOIN creadores AS c ON c.idcreador = sl.idcreador " +
                "INNER JOIN licencias AS l ON l.idlicencia = sl.idlicencia " +
                "WHERE (LOWER(sl.nombre) LIKE LOWER(?) " +
                "OR LOWER(c.nombre) LIKE LOWER(?) " +
                "OR LOWER(l.nombre) LIKE LOWER(?))";

        if (idCreador > 0) {
            sentenciaSql += " AND sl.idcreador = ?";
        }
        if (idLicencia > 0) {
            sentenciaSql += " AND sl.idlicencia = ?";
        }
        if (sistemasOperativos != null && !sistemasOperativos.isEmpty()) {
            sentenciaSql += " AND sl.sistemaoperativo IN (" + String.join(",", Collections.nCopies(sistemasOperativos.size(), "?")) + ")";
        }

        try {
            PreparedStatement sentencia = conexion.prepareStatement(sentenciaSql);
            int idx = 1;
            String patron = "%" + filtro + "%";
            sentencia.setString(idx++, patron);
            sentencia.setString(idx++, patron);
            sentencia.setString(idx++, patron);

            if (idCreador > 0) {
                sentencia.setInt(idx++, idCreador);
            }
            if (idLicencia > 0) {
                sentencia.setInt(idx++, idLicencia);
            }
            if (sistemasOperativos != null && !sistemasOperativos.isEmpty()) {
                for (String so : sistemasOperativos) {
                    sentencia.setString(idx++, so);
                }
            }
            return sentencia.executeQuery();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Comprueba si ya existe un registro de software libre con el nombre
     * indicado mediante la función almacenada {@code existeSoftwareLibre}.
     *
     * @param nombre nombre del software libre a verificar
     * @return {@code true} si existe; {@code false} en caso contrario o ante
     *         error SQL
     */
    boolean existeSoftwareLibre(String nombre) {
        String consulta = "SELECT existeSoftwareLibre(?)";
        boolean nombreExists = false;
        try (PreparedStatement function = conexion.prepareStatement(consulta)) {
            function.setString(1, nombre);
            try (ResultSet rs = function.executeQuery()) {
                if (rs.next()) {
                    nombreExists = rs.getBoolean(1);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return nombreExists;
    }

    // ***** SOFTWARE PRIVADO *****

    /**
     * Inserta un registro de software privativo en la tabla
     * {@code softwareprivado}.
     *
     * @param nombre           nombre del programa
     * @param descripcion      descripción funcional del software
     * @param idCreador        identificador del creador en {@code creadores}
     * @param idLicencia       identificador de la licencia en {@code licencias}
     * @param precio           precio comercial del producto
     * @param ram              requisito de memoria RAM
     * @param procesador       arquitectura o requisito de procesador
     * @param tipoProducto     categoría funcional del producto
     * @param sistemaOperativo sistema operativo compatible
     * @param fecha            fecha de publicación; si es {@code null}, se
     *                         almacena {@code NULL}
     */
    void insertarSoftwarePrivado(String nombre, String descripcion, int idCreador, int idLicencia, double precio,
                                 String ram, String procesador, String tipoProducto, String sistemaOperativo,
                                 LocalDate fecha) {
        String sentenciaSql = "INSERT INTO softwareprivado(nombre, descripcion, idcreador,idlicencia,precio,ram," +
                "procesador,tipoproducto,sistemaoperativo,fechapublicacion) VALUES (?,?,?,?,?,?,?,?,?,?)";
        PreparedStatement sentencia = null;
        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setString(1, nombre);
            sentencia.setString(2, descripcion);
            sentencia.setInt(3, idCreador);
            sentencia.setInt(4, idLicencia);
            sentencia.setDouble(5, precio);
            sentencia.setString(6, ram);
            sentencia.setString(7, procesador);
            sentencia.setString(8, tipoProducto);
            sentencia.setString(9, sistemaOperativo);
            sentencia.setDate(10, fecha != null ? Date.valueOf(fecha) : null);
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (sentencia != null) {
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /**
     * Actualiza un registro de software privativo existente identificado por su
     * clave primaria.
     *
     * @param nombre           nuevo nombre del programa
     * @param descripcion      nueva descripción del programa
     * @param idCreador        nuevo identificador de creador
     * @param idLicencia       nuevo identificador de licencia
     * @param precio           nuevo precio comercial
     * @param ram              nuevo requisito de memoria RAM
     * @param procesador       nuevo requisito de procesador
     * @param tipoProducto     nueva categoría del producto
     * @param sistemaOperativo nuevo sistema operativo compatible
     * @param fecha            nueva fecha de publicación; si es {@code null}, se
     *                         guarda {@code NULL}
     * @param idsoftware       identificador del registro a modificar
     */
    void modificarSoftwarePrivado(String nombre, String descripcion, int idCreador, int idLicencia, double precio,
                                  String ram, String procesador, String tipoProducto, String sistemaOperativo,
                                  LocalDate fecha, int idsoftware) {
        String sentenciaSql = "UPDATE softwareprivado SET nombre = ?, descripcion = ?, idcreador= ?, idlicencia = ?," +
                " precio = ?, ram = ?, procesador = ?, tipoproducto = ?, sistemaoperativo = ?, fechapublicacion = ? " +
                "WHERE idsoftwareprivado = ?";
        PreparedStatement sentencia = null;
        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setString(1, nombre);
            sentencia.setString(2, descripcion);
            sentencia.setInt(3, idCreador);
            sentencia.setInt(4, idLicencia);
            sentencia.setDouble(5, precio);
            sentencia.setString(6, ram);
            sentencia.setString(7, procesador);
            sentencia.setString(8, tipoProducto);
            sentencia.setString(9, sistemaOperativo);
            sentencia.setDate(10, fecha != null ? Date.valueOf(fecha) : null);
            sentencia.setInt(11, idsoftware);
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (sentencia != null) {
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /**
     * Elimina de {@code softwareprivado} el registro correspondiente al
     * identificador indicado.
     *
     * @param idPrivado identificador del software privativo a borrar
     */
    void borrarSoftwarePrivado(int idPrivado) {
        String sentenciaSql = "DELETE FROM softwareprivado WHERE idsoftwareprivado = ?";
        PreparedStatement sentencia = null;
        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setInt(1, idPrivado);
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (sentencia != null) {
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /**
     * Consulta el catálogo completo de software privativo uniendo creadores y
     * licencias para su representación en tabla.
     *
     * @return {@link ResultSet} con los registros de {@code softwareprivado}, o
     *         {@code null} si falla la consulta
     */
    ResultSet consultarSoftwarePrivado() {
        String sentenciaSql = "SELECT sp.idsoftwareprivado AS 'ID', " +
                "sp.nombre AS 'Nombre', " +
                "sp.descripcion AS 'Descripción', " +
                "CONCAT(c.idcreador, ' - ', c.nombre) AS 'Creador', " +
                "CONCAT(l.idlicencia, ' - ', l.nombre) AS 'Licencia', " +
                "sp.precio AS 'Precio', " +
                "sp.ram AS 'RAM', " +
                "sp.procesador AS 'Procesador', " +
                "sp.tipoproducto AS 'Tipo de producto', " +
                "sp.sistemaoperativo AS 'Sistema operativo', " +
                "sp.fechapublicacion AS 'Fecha de publicación' " +
                "FROM softwareprivado AS sp " +
                "INNER JOIN creadores AS c ON c.idcreador = sp.idcreador " +
                "INNER JOIN licencias AS l ON l.idlicencia = sp.idlicencia";
        PreparedStatement sentencia = null;
        ResultSet resultado = null;
        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            resultado = sentencia.executeQuery();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return resultado;
    }

    /**
     * Comprueba si ya existe un registro de software privativo con el nombre
     * indicado mediante la función almacenada {@code existeSoftwarePrivado}.
     *
     * @param nombre nombre del software privativo a verificar
     * @return {@code true} si existe; {@code false} en caso contrario o ante
     *         error SQL
     */
    boolean existeSoftwarePrivado(String nombre) {
        String consulta = "SELECT existeSoftwarePrivado(?)";
        boolean nombreExists = false;
        try (PreparedStatement function = conexion.prepareStatement(consulta)) {
            function.setString(1, nombre);
            try (ResultSet rs = function.executeQuery()) {
                if (rs.next()) {
                    nombreExists = rs.getBoolean(1);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return nombreExists;
    }

    /**
     * Busca software privativo filtrando por coincidencia parcial (insensible a
     * mayúsculas) en nombre del producto, nombre del creador o nombre de la
     * licencia.
     *
     * @param palabra texto de búsqueda; si es {@code null}, se trata como
     *                cadena vacía
     * @return {@link ResultSet} con las coincidencias, o {@code null} si ocurre
     *         un error SQL
     */
    ResultSet buscarSoftwarePrivado(String palabra, int idCreador, int idLicencia,
            ArrayList<String> sistemasOperativos) {

        String filtro = (palabra == null) ? "" : palabra.trim();

        String sentenciaSql =
                "SELECT sp.idsoftwareprivado AS 'ID', " +
                        "sp.nombre AS 'Nombre', " +
                        "sp.descripcion AS 'Descripción', " +
                        "CONCAT(c.idcreador, ' - ', c.nombre) AS 'Creador', " +
                        "CONCAT(l.idlicencia, ' - ', l.nombre) AS 'Licencia', " +
                        "sp.precio AS 'Precio', " +
                        "sp.ram AS 'RAM', " +
                        "sp.procesador AS 'Procesador', " +
                        "sp.tipoproducto AS 'Tipo de producto', " +
                        "sp.sistemaoperativo AS 'Sistema operativo', " +
                        "sp.fechapublicacion AS 'Fecha de publicación' " +
                        "FROM softwareprivado AS sp " +
                        "INNER JOIN creadores AS c ON c.idcreador = sp.idcreador " +
                        "INNER JOIN licencias AS l ON l.idlicencia = sp.idlicencia " +
                        "WHERE (LOWER(sp.nombre) LIKE LOWER(?) " +
                        "   OR LOWER(c.nombre) LIKE LOWER(?) " +
                        "   OR LOWER(l.nombre) LIKE LOWER(?))";

        if (idCreador > 0) {
            sentenciaSql += " AND sp.idcreador = ?";
        }
        if (idLicencia > 0) {
            sentenciaSql += " AND sp.idlicencia = ?";
        }
        if (sistemasOperativos != null && !sistemasOperativos.isEmpty()) {
            sentenciaSql += " AND sp.sistemaoperativo IN ("
                    + String.join(",", Collections.nCopies(sistemasOperativos.size(), "?"))
                    + ")";
        }

        try {
            PreparedStatement sentencia = conexion.prepareStatement(sentenciaSql);
            int idx = 1;
            String patron = "%" + filtro + "%";
            sentencia.setString(idx++, patron);
            sentencia.setString(idx++, patron);
            sentencia.setString(idx++, patron);

            if (idCreador > 0) {
                sentencia.setInt(idx++, idCreador);
            }
            if (idLicencia > 0) {
                sentencia.setInt(idx++, idLicencia);
            }
            if (sistemasOperativos != null && !sistemasOperativos.isEmpty()) {
                for (String so : sistemasOperativos) {
                    sentencia.setString(idx++, so);
                }
            }
            return sentencia.executeQuery();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Carga los parámetros de conexión y administración desde
     * {@code config.properties}.
     *
     * <p>Si el fichero no existe, inicializa valores por defecto (incluyendo
     * {@code adminPassword = "1234"}) y crea el archivo mediante
     * {@link #setPropValues(String, String, String, String, String, String)}.</p>
     */
    void getPropValues() {
        Properties prop = new Properties();
        try (InputStream inputStream = new FileInputStream("config.properties")) {
            prop.load(inputStream);
            ip = prop.getProperty("ip");
            port = prop.getProperty("port", "3306");
            base = prop.getProperty("base");
            user = prop.getProperty("user");
            password = prop.getProperty("pass");
            adminPassword = prop.getProperty("admin");
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    /**
     * Persiste los parámetros de conexión y administración en
     * {@code config.properties} y actualiza los campos en memoria del modelo.
     *
     * @param ip        dirección IP o host del servidor de base de datos
     * @param port      puerto TCP; si es nulo o está en blanco, se guarda
     *                  {@code "3306"} en el fichero
     * @param base      nombre de la base de datos
     * @param user      usuario de conexión JDBC
     * @param pass      contraseña del usuario de base de datos
     * @param adminPass contraseña de administración para opciones
     */
    void setPropValues(String ip, String port, String base, String user, String pass, String adminPass) {
        Properties prop = new Properties();
        prop.setProperty("ip", ip);
        prop.setProperty("port", port == null || port.isBlank()? "3306" : port.trim());
        prop.setProperty("base", base);
        prop.setProperty("user", user);
        prop.setProperty("pass", pass);
        prop.setProperty("admin", adminPass);
        try (OutputStream out = new FileOutputStream("config.properties")) {
            prop.store(out, null);
        } catch (IOException e) {
            e.printStackTrace();
        }
        this.ip = ip;
        this.port = port;
        this.base = base;
        this.user = user;
        this.password = pass;
        this.adminPassword = adminPass;
    }

    /**
     * Obtiene la lista de creadores formateada como {@code "id - nombre"} para
     * rellenar los desplegables de software libre y privativo.
     *
     * @return lista ordenada de etiquetas de creadores; vacía si ocurre un
     *         error SQL
     */
    ArrayList<String> obtenerCreadoresCombo() {
        ArrayList<String> items = new ArrayList<>();
        String sql = "SELECT idcreador, nombre FROM creadores ORDER BY idcreador";
        try (PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                items.add(rs.getInt("idcreador") + " - " + rs.getString("nombre"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return items;
    }

    /**
     * Obtiene la lista de licencias formateada como {@code "id - nombre"} para
     * rellenar los desplegables de software libre y privativo.
     *
     * @return lista ordenada de etiquetas de licencias; vacía si ocurre un
     *         error SQL
     */
    ArrayList<String> obtenerLicenciasCombo() {
        ArrayList<String> items = new ArrayList<>();
        String sql = "SELECT idlicencia, nombre FROM licencias ORDER BY idlicencia";
        try (PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                items.add(rs.getInt("idlicencia") + " - " + rs.getString("nombre"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return items;
    }

    /**
     * Devuelve un booleano si esta conectado a la base de datos
     * @return boolean
     */
    public boolean estaConectado() {
        try {
            return conexion != null && !conexion.isClosed() && conexion.isValid(2);
        } catch (SQLException e) {
            return false;
        }
    }
}