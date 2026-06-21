package com.mycompany.sistema_inventario.dao; // Define el paquete encargado del acceso a los datos directos

import com.mycompany.sistema_inventario.conexion.conexionBD; // Importa la clase de conexión para comunicarse con MySQL
import com.mycompany.sistema_inventario.modelo.usuario; // Importa el molde Usuario para procesar la información
import java.sql.*; // Importa los componentes esenciales de la API de JDBC para queries
import java.util.ArrayList; // Importa el ArrayList para agrupar las consultas en colecciones
import java.util.List; // Importa la interfaz List para dar formato al retorno de las colecciones

public class usuarioDAO { // Declara la clase que ejecutará las operaciones CRUD de la tabla

    public void insertar(usuario usuario) { // Método para guardar un nuevo registro en la base de datos
        String sql = "INSERT INTO usuarios (nombre, clave) VALUES (?, ?)"; // Sentencia SQL con incógnitas de seguridad
        
        try (Connection con = conexionBD.obtenerConexion(); // Solicita una conexión limpia al gestor de base de datos
             PreparedStatement ps = con.prepareStatement(sql)) { // Prepara la sentencia SQL de forma segura antes de enviarla
            
            ps.setString(1, usuario.getNombre()); // Inyecta el nombre del usuario en el primer signo de interrogación
            ps.setString(2, usuario.getClave());  // Inyecta la contraseña del usuario en el segundo signo de interrogación
            ps.executeUpdate(); // Ejecuta la orden SQL de inserción en la tabla de MySQL
            
            System.out.println("Usuario registrado correctamente."); // Notifica el éxito del registro en la consola de comandos
        } catch (SQLException e) { // Captura fallos como claves duplicadas o problemas de red con el motor
            System.out.println("Error al insertar: " + e.getMessage()); // Imprime la descripción exacta del error ocurrido
        } // Finaliza la estructura del bloque try-catch de inserción
    } // Cierra el método insertar

    public List<usuario> listar() { // Método para consultar y traer todas las filas de la tabla usuarios
        List<usuario> lista = new ArrayList<>(); // Instancia la lista dinámica que guardará los registros encontrados
        String sql = "SELECT * FROM usuarios"; // Sentencia SQL para leer todas las columnas y registros de la tabla
        
        try (Connection con = conexionBD.obtenerConexion(); // Abre la conexión obligatoria con la base de datos
             Statement st = con.createStatement(); // Crea un objeto de consulta simple sin parámetros
             ResultSet rs = st.executeQuery(sql)) { // Envía el query y almacena el resultado en la variable rs
            
            while (rs.next()) { // Recorre los registros del ResultSet fila por fila mientras existan datos
                usuario usuario = new usuario(); // Crea un objeto Usuario en blanco para llenarlo con los datos de la fila
                usuario.setNombre(rs.getString("nombre")); // Saca el texto de la columna 'nombre' y lo guarda en el objeto
                usuario.setClave(rs.getString("clave"));   // Saca el texto de la columna 'clave' y lo guarda en el objeto
                lista.add(usuario); // Mete el objeto usuario ya cargado dentro de la lista dinámica
            } // Cierra el ciclo de lectura de la fila
        } catch (SQLException e) { // Captura problemas en la consulta o campos mal escritos
            System.out.println("Error al listar: " + e.getMessage()); // Informa detalladamente del error en consola
        } // Finaliza el bloque de seguridad de la lectura
        return lista; // Devuelve la lista con los usuarios encontrados para que la use el Main
    } // Cierra el método listar

    public void actualizar(String nombre, String nuevaClave) { // Método para cambiar la contraseña usando el nombre como filtro
        String sql = "UPDATE usuarios SET clave=? WHERE nombre=?"; // Sentencia SQL estructurada para la actualización
        
        try (Connection con = conexionBD.obtenerConexion(); // Establece el enlace directo con la base de datos activa
             PreparedStatement ps = con.prepareStatement(sql)) { // Precompila el comando de actualización de forma segura
            
            ps.setString(1, nuevaClave); // Reemplaza el primer signo de interrogación con el nuevo password
            ps.setString(2, nombre);     // Reemplaza el segundo signo de interrogación con el nombre del filtro WHERE
            ps.executeUpdate(); // Envía e impacta el cambio de datos directo en la tabla de MySQL
            
            System.out.println("Usuario actualizado correctamente."); // Confirma que la edición se completó sin problemas
        } catch (SQLException e) { // Atrapa cualquier excepción que impida modificar el registro
            System.out.println("Error al actualizar: " + e.getMessage()); // Muestra las causas del error por pantalla
        } // Termina el bloque try-catch de actualización
    } // Cierra el método actualizar

    public void eliminar(String nombre) { // Método para borrar físicamente una fila usando el nombre como condición
        String sql = "DELETE FROM usuarios WHERE nombre=?"; // Sentencia SQL estructurada para remover registros
        
        try (Connection con = conexionBD.obtenerConexion(); // Inicia la comunicación con el servidor de bases de datos
             PreparedStatement ps = con.prepareStatement(sql)) { // Prepara el comando eliminador de forma segura contra ataques
            
            ps.setString(1, nombre); // Rellena el signo de interrogación con el nombre exacto de la cuenta a borrar
            ps.executeUpdate(); // Ejecuta la remoción definitiva de la fila dentro de MySQL
            
            System.out.println("Usuario eliminado correctamente."); // Imprime la confirmación de la baja por consola
        } catch (SQLException e) { // Captura fallos lógicos o pérdidas de conexión en medio del borrado
            System.out.println("Error al eliminar: " + e.getMessage()); // Muestra los detalles del incidente en la terminal
        } // Finaliza el bloque try-catch de eliminación
    } // Cierra el método eliminar
} // Cierra la clase UsuarioDAO
