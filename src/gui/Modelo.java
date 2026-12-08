package gui;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.sql.*;
import java.time.LocalDate;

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
    public String getPort(){return port;}
    public String getBase(){return base;}
    public String getUser() {
        return user;
    }

    public String getPassword() {
        return password;
    }

    public String getAdminPassword() {
        return adminPassword;
    }

    void conectar() {
        try {
            conexion= DriverManager.getConnection(
                    "jdbc:mysql://"+ip+":"+port+"/"+base,user,password);
        } catch (SQLException e) {
            try {
                conexion= DriverManager.getConnection(
                        "jdbc:mysql://"+ip+":3006/mibase",user,password);
                PreparedStatement statement=null;
                String code=leerFichero();
                String[] query = code.split("--");
                for (String aQuery:query) {
                    statement=conexion.prepareStatement(aQuery);
                    statement.executeUpdate();
                }
                assert statement!=null;
                statement.close();
            } catch (SQLException | FileNotFoundException ex) {
                ex.printStackTrace();
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }

    private String leerFichero() throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("basedatos_java.sql"));
        String linea;
        StringBuilder stringBuilder = new StringBuilder();
        while ((linea = reader.readLine()) != null) {
            stringBuilder.append(linea);
            stringBuilder.append(" ");
        }
        return stringBuilder.toString();
    }

    void desconectar() {
        try {
            conexion.close();
            conexion=null;
        } catch (SQLException e) {
            e.printStackTrace();
        }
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
        String sentenciaSql = "SELECT * FROM creadores";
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

    boolean creadorYaExiste(String nombre) {
        String consulta="SELECT existeNombreCreador(?)";
        PreparedStatement function;
        boolean nombreExists = false;
        try {
            function=conexion.prepareStatement(consulta);
            function.setString(1,nombre);
            ResultSet rs=function.executeQuery();
            rs.next();
            nombreExists=rs.getBoolean(1);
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
        String sentenciaSql = "SELECT * FROM licencias";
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
    boolean existeNombreLicencia(String nombre) {
        String consulta="SELECT existeNombreLicencia(?)";
        PreparedStatement function;
        boolean nombreExists = false;
        try {
            function=conexion.prepareStatement(consulta);
            function.setString(1,nombre);
            ResultSet rs=function.executeQuery();
            rs.next();
            nombreExists=rs.getBoolean(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return nombreExists;
    }

    // ***** SOFTWARE LIBRE *****

    void insertarSoftwareLibre(String nombre, String descripcion,int idCreador,int idLicencia,String sistemaOperativo,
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
        void modificarSoftwareLibre(String nombre, String descripcion,int idCreador,int idLicencia,String sistemaOperativo,
                String tipoProducto, LocalDate fecha,int idsoftware){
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
                sentencia.setInt(8,idsoftware);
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
        String sentenciaSql = "SELECT * FROM softwarelibre";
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
    boolean existeSoftwareLibre(String nombre) {
        String consulta="SELECT existeSoftwareLibre(?)";
        PreparedStatement function;
        boolean nombreExists = false;
        try {
            function=conexion.prepareStatement(consulta);
            function.setString(1,nombre);
            ResultSet rs=function.executeQuery();
            rs.next();
            nombreExists=rs.getBoolean(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return nombreExists;
    }

    // ***** SOFTWARE PRIVADO *****


    void insertarSoftwarePrivado(String nombre, String descripcion,int idCreador,int idLicencia,double precio,
                                 String ram,String procesador, String tipoProducto,String sistemaOperativo,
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
            sentencia.setDouble(5,precio);
            sentencia.setString(6,ram);
            sentencia.setString(7,procesador);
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
    void modificarSoftwarePrivado(String nombre, String descripcion,int idCreador,int idLicencia,double precio,
                                  String ram,String procesador, String tipoProducto,String sistemaOperativo,
                                  LocalDate fecha,int idsoftware){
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
            sentencia.setDouble(5,precio);
            sentencia.setString(6,ram);
            sentencia.setString(7,procesador);
            sentencia.setString(8, tipoProducto);
            sentencia.setString(9, sistemaOperativo);
            sentencia.setDate(10, fecha != null ? Date.valueOf(fecha) : null);
            sentencia.setInt(11,idsoftware);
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
        String sentenciaSql = "SELECT * FROM softwareprivado";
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
        String consulta="SELECT existeSoftwarePrivado(?)";
        PreparedStatement function;
        boolean nombreExists = false;
        try {
            function=conexion.prepareStatement(consulta);
            function.setString(1,nombre);
            ResultSet rs=function.executeQuery();
            rs.next();
            nombreExists=rs.getBoolean(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return nombreExists;
    }


    void getPropValues() {

    }

    void setPropValues() {

    }



}
