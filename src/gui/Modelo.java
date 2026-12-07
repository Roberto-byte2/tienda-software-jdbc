package gui;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.sql.*;
import java.time.LocalDate;

public class Modelo {
    private String ip;
    private String user;
    private String password;
    private String adminPassword;

    private Connection conexion;

    public String getIp() {
        return ip;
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

    void conectar() {
        try {
            conexion= DriverManager.getConnection(
                    "jdbc:mysql://"+ip+":3006/mibase",user,password);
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

    void insertarLibro(String titulo,String isbn,String editorial,String genero,
                       String autor, float precio, LocalDate fechaLanzamiento) {
        String sentenciaSql="INSERT INTO libros(titulo, isbn,ideditorial,genero,idautor," +
                "percio,fechalanzamiento) VALUES (?,?,?,?,?,?,?)";
        int ideditorial=Integer.valueOf(editorial.split(" ")[0]);
        int idautor=Integer.valueOf(autor.split(" ")[0]);
        PreparedStatement sentencia=null;
        try {
            sentencia=conexion.prepareStatement(sentenciaSql);
            sentencia.setString(1,titulo);
            sentencia.setString(2,isbn);
            sentencia.setInt(3,ideditorial);
            sentencia.setString(4,genero);
            sentencia.setInt(5,idautor);
            sentencia.setFloat(6,precio);
            sentencia.setDate(7, Date.valueOf(fechaLanzamiento));
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (sentencia!=null) {
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    void insertarAutor(String nombre, String apellidos, LocalDate fechaNacimiento,
                       String pais) {
        String sentenciaSql="INSERT INTO autores(nombre, apellidos,fechaNacimiento,pais) " +
                "VALUES (?,?,?,?)";
        PreparedStatement sentencia=null;
        try {
            sentencia=conexion.prepareStatement(sentenciaSql);
            sentencia.setString(1,nombre);
            sentencia.setString(2,apellidos);
            sentencia.setDate(3, Date.valueOf(fechaNacimiento));
            sentencia.setString(4,pais);
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (sentencia!=null) {
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    void insertarEditorial(String editorial,String email,String telefono,String tipoEditorial,
                           String web) {
        String sentenciaSql="INSERT INTO editoriales(editorial, email,telefono,tipoEditorial,web) " +
                "VALUES (?,?,?,?,?)";
        PreparedStatement sentencia=null;
        try {
            sentencia=conexion.prepareStatement(sentenciaSql);
            sentencia.setString(1,editorial);
            sentencia.setString(2,email);
            sentencia.setString(3, telefono);
            sentencia.setString(4,tipoEditorial);
            sentencia.setString(5,web);
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (sentencia!=null) {
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    void modificarEditorial(String editorial,String email,String telefono,String tipoEditorial,
                            String web, int ideditorial) {
        String sentenciaSql="UPDATE editoriales SET editorial=?,email=?,telefono=?,tipoeditorial=?," +
                "web=? WHERE ideditorial=?";
        PreparedStatement sentencia=null;
        try {
            sentencia=conexion.prepareStatement(sentenciaSql);
            sentencia.setString(1,editorial);
            sentencia.setString(2,email);
            sentencia.setString(3, telefono);
            sentencia.setString(4,tipoEditorial);
            sentencia.setString(5,web);
            sentencia.setInt(6,ideditorial);
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (sentencia!=null) {
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    void modificarAutor(String nombre, String apellidos, LocalDate fechanacimiento, String pais, int idautor){

        String sentenciaSql = "UPDATE autores SET nombre = ?, apellidos = ?, fechanacimiento = ?, pais = ?" +
                "WHERE idautor = ?";
        PreparedStatement sentencia = null;

        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setString(1, nombre);
            sentencia.setString(2, apellidos);
            sentencia.setDate(3, Date.valueOf(fechanacimiento));
            sentencia.setString(4, pais);
            sentencia.setInt(5, idautor);
            sentencia.executeUpdate();
        } catch (SQLException sqle) {
            sqle.printStackTrace();
        } finally {
            if (sentencia != null)
                try {
                    sentencia.close();
                } catch (SQLException sqle) {
                    sqle.printStackTrace();
                }
        }
    }

    void modificarLibro(String titulo, String isbn, String editorial, String genero, String autor,
                        float precio, LocalDate fechalanzamiento, int idlibro) {

        String sentenciaSql = "UPDATE libros SET titulo = ?, isbn = ?, ideditorial = ?, genero = ?, " +
                "idautor = ?, precio = ?, fechalanzamiento = ? WHERE idlibro = ?";
        PreparedStatement sentencia = null;

        int ideditorial = Integer.valueOf(editorial.split(" ")[0]);
        int idautor = Integer.valueOf(autor.split(" ")[0]);

        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setString(1, titulo);
            sentencia.setString(2, isbn);
            sentencia.setInt(3, ideditorial);
            sentencia.setString(4, genero);
            sentencia.setInt(5, idautor);
            sentencia.setFloat(6, precio);
            sentencia.setDate(7, Date.valueOf(fechalanzamiento));
            sentencia.setInt(8, idlibro);
            sentencia.executeUpdate();
        } catch (SQLException sqle) {
            sqle.printStackTrace();
        } finally {
            if (sentencia != null)
                try {
                    sentencia.close();
                } catch (SQLException sqle) {
                    sqle.printStackTrace();
                }
        }
    }

    void borrarEditorial(int ideditorial) {
        String sentenciaSql = "DELETE FROM editoriales WHERE ideditorial = ?";
        PreparedStatement sentencia = null;

        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setInt(1, ideditorial);
            sentencia.executeUpdate();
        } catch (SQLException sqle) {
            sqle.printStackTrace();
        } finally {
            if (sentencia != null)
                try {
                    sentencia.close();
                } catch (SQLException sqle) {
                    sqle.printStackTrace();
                }
        }
    }

    void borrarAutor(int idautor) {
        String sentenciaSql = "DELETE FROM autores WHERE idautor = ?";
        PreparedStatement sentencia = null;

        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setInt(1, idautor);
            sentencia.executeUpdate();
        } catch (SQLException sqle) {
            sqle.printStackTrace();
        } finally {
            if (sentencia != null)
                try {
                    sentencia.close();
                } catch (SQLException sqle) {
                    sqle.printStackTrace();
                }
        }
    }

    void borrarLibro(int idlibro) {
        String sentenciaSql = "DELETE FROM libros WHERE idlibro = ?";
        PreparedStatement sentencia = null;

        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setInt(1, idlibro);
            sentencia.executeUpdate();
        } catch (SQLException sqle) {
            sqle.printStackTrace();
        } finally {
            if (sentencia != null)
                try {
                    sentencia.close();
                } catch (SQLException sqle) {
                    sqle.printStackTrace();
                }
        }
    }

    void consultarEditorial() {

    }

    void consultarAutor() {

    }

    void consultarLibros() {

    }

    void getPropValues() {

    }

    void setPropValues() {

    }

    boolean libroIsbnYaExiste(String isbn) {
        String consulta="SELECT existeIsbn(?)";
        PreparedStatement function;
        boolean isbnExists = false;
        try {
            function=conexion.prepareStatement(consulta);
            function.setString(1,isbn);
            ResultSet rs=function.executeQuery();
            rs.next();
            isbnExists=rs.getBoolean(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return isbnExists;
    }

    boolean editorialNombreYaExiste(String nombre) {
        String consulta="SELECT existeNombreEditorial(?)";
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

    boolean autorNombreYaExiste(String nombre, String apellidos) {
        String nombreCompleto=apellidos+", "+nombre;
        String consulta="SELECT existeNombreAutor(?)";
        PreparedStatement function;
        boolean nombreExists = false;
        try {
            function=conexion.prepareStatement(consulta);
            function.setString(1,nombreCompleto);
            ResultSet rs=function.executeQuery();
            rs.next();
            nombreExists=rs.getBoolean(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return nombreExists;
    }
}
