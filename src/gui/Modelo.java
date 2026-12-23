package gui;

import javax.swing.table.DefaultTableModel;
import java.io.*;
import java.sql.*;
import java.time.LocalDate;
import java.util.Properties;
import java.util.Vector;

public class Modelo {
    private String ip;
    private String port;
    private String base;
    private String user;
    private String password;
    private String adminPassword;

    private Connection conexion;

    public String getIp() {
        return ip;
    }

    public String getPort() {
        return port;
    }

    public String getBase() {
        return base;
    }

    public String getUser() {
        return user;
    }

    public String getPassword() {
        return password;
    }

    public String getAdminPassword() {
        return adminPassword;
    }

    public Modelo() {
        getPropValues();
    }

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

    /**
     * Construye un DefaultTableModel leyendo las cabeceras (alias o nombre de columna)
     * desde ResultSetMetaData y cargando todas las filas del ResultSet.
     */
    public DefaultTableModel construirModeloTabla(ResultSet rs) throws SQLException {
        DefaultTableModel modeloTabla = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        if (rs == null) {
            return modeloTabla;
        }

        ResultSetMetaData metaData = rs.getMetaData();
        int columnCount = metaData.getColumnCount();

        Vector<String> columnNames = new Vector<>(columnCount);
        for (int i = 1; i <= columnCount; i++) {
            columnNames.add(metaData.getColumnLabel(i));
        }

        Vector<Vector<Object>> data = new Vector<>();
        while (rs.next()) {
            Vector<Object> row = new Vector<>(columnCount);
            for (int i = 1; i <= columnCount; i++) {
                row.add(rs.getObject(i));
            }
            data.add(row);
        }

        modeloTabla.setDataVector(data, columnNames);
        return modeloTabla;
    }

    // ***** CREADORES *****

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

    ResultSet buscarSoftwareLibre(String palabra) {
        String filtro = (palabra == null) ? "" : palabra.trim();
        String sentenciaSql ="SELECT sl.idsoftwarelibre AS 'ID', " +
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
                "WHERE LOWER(sl.nombre) LIKE LOWER(?) " +
                "OR LOWER(c.nombre) LIKE LOWER(?) " +
                "OR LOWER(l.nombre) LIKE LOWER(?)";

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

    ResultSet buscarSoftwarePrivado(String palabra) {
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
                        "WHERE LOWER(sp.nombre) LIKE LOWER(?) " +
                        "   OR LOWER(c.nombre) LIKE LOWER(?) " +
                        "   OR LOWER(l.nombre) LIKE LOWER(?)";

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
    java.util.List<String> obtenerCreadoresCombo() {
        java.util.List<String> items = new java.util.ArrayList<>();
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

    java.util.List<String> obtenerLicenciasCombo() {
        java.util.List<String> items = new java.util.ArrayList<>();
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
}