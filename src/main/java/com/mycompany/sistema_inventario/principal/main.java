package com.mycompany.sistema_inventario.principal; // Define el paquete ejecutable del proyecto de software

import com.mycompany.sistema_inventario.dao.usuarioDAO; // Importa el DAO para poder consumir las operaciones CRUD creadas
import com.mycompany.sistema_inventario.modelo.usuario; // Importa la clase Usuario para crear las cuentas de prueba
import java.util.List; // Importa la clase List para manejar la lista devuelta por las consultas

public class main { // Declara la clase que contiene el arranque de la aplicación en NetBeans
    public static void main(String[] args) { // Método primordial que lee la máquina virtual de Java para arrancar
        usuarioDAO dao = new usuarioDAO(); // Crea la instancia del DAO que nos da acceso a la base de datos

        System.out.println("--- Ejecutando Inserciones ---"); // Imprime un encabezado decorativo en la consola
        dao.insertar(new usuario("anibal", "6ytie")); // Envía e inserta al usuario Carlos con su contraseña '1234'
        dao.insertar(new usuario("juana", "4593n"));   // Envía e inserta a la usuaria Maria con su contraseña 'abcd'

        System.out.println("\n--- Listando Usuarios en Base de Datos ---"); // Imprime un separador para la lectura
        List<usuario> lista = dao.listar(); // Invoca la consulta general del DAO y guarda los resultados en 'lista'
        
        for (usuario u : lista) { // Inicia un bucle for-each que recorre uno por uno los usuarios recuperados
            System.out.println("Nombre: " + u.getNombre() + " | Clave: " + u.getClave()); // Muestra los atributos de cada fila en pantalla
        } // Finaliza el bucle de impresión de la lista

        System.out.println("\n--- Ejecutando Modificación ---"); // Imprime separador para la fase de actualización
        dao.actualizar("anibal", "lologre"); // Llama al método de actualización para asignarle a Carlos la contraseña '9999'

        System.out.println("\n--- Ejecutando Eliminación ---"); // Imprime separador para la fase final de borrado
        dao.eliminar("juana"); // Invoca la función del DAO para borrar definitivamente el registro de Maria
    } // Cierra el método ejecutor main
} // Cierra la clase Main
