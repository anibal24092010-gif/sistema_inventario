package com.mycompany.sistema_inventario.modelo; // Define el paquete donde se guardan las entidades del sistema

public class usuario { // Declara la clase que sirve como molde para los datos de un usuario
    private String nombre; // Variable privada que guarda el nombre del usuario en memoria
    private String clave;  // Variable privada que almacena la contraseña del usuario

    public usuario() { // Constructor vacío obligatorio para instanciar objetos sin datos iniciales
    } // Cierra el constructor vacío

    public usuario(String nombre, String clave) { // Constructor con parámetros para pasar datos de inmediato
        this.nombre = nombre; // Pasa el valor del parámetro 'nombre' a la variable privada de la clase
        this.clave = clave;   // Pasa el valor del parámetro 'clave' a la variable privada de la clase
    } // Cierra el constructor con parámetros

    public String getNombre() { return nombre; } // Método que expone y devuelve el valor de la variable nombre
    public void setNombre(String nombre) { this.nombre = nombre; } // Método que recibe un texto y altera la variable nombre

    public String getClave() { return clave; } // Método que expone y retorna la contraseña actual del objeto
    public void setClave(String clave) { this.clave = clave; } // Método que recibe un texto y actualiza la variable clave
} // Cierra la clase Usuario