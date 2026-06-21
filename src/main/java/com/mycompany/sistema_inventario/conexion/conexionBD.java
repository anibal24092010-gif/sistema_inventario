package com.mycompany.sistema_inventario.conexion; // Define el paquete de pertenencia de la clase

import java.sql.Connection; // Importa la interfaz para gestionar el enlace a la BD
import java.sql.DriverManager; // Importa el gestor de conexiones para conectar el driver
import java.sql.SQLException; // Importa la clase para manejar errores de base de datos

public class conexionBD { // Declara la clase encargada de abrir el puente a MySQL
    private static final String URL = "jdbc:mysql://localhost:3306/sistema_inventario"; // Ruta del servidor y base de datos
    private static final String USER = "root"; // Define el usuario administrador por defecto de MySQL
    private static final String PASSWORD = "P4ssword"; // Define la clave de acceso de tu servidor local

    public static Connection obtenerConexion() throws SQLException { // Método estático para solicitar la conexión activa
        try { // Inicia bloque de seguridad para intentar cargar el controlador de MySQL
            Class.forName("com.mysql.cj.jdbc.Driver"); // Invoca y carga el Driver de MySQL en memoria
        } catch (ClassNotFoundException e) { // Captura el error en caso de no tener el archivo JAR en las librerías
            System.out.println("Error: Driver no encontrado. " + e.getMessage()); // Muestra el fallo del driver por consola
        } // Termina el bloque de validación del driver
        return DriverManager.getConnection(URL, USER, PASSWORD); // Intenta conectar usando los datos y devuelve el puente
    } // Cierra el método obtenerConexion
} // Cierra la clase ConexionBD
