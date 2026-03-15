
//Define a qué paquete pertenece esta clase (organización del proyecto en Java).
package herencia;
//Clase "alumno": representa un objeto Alumno con sus datos básicos (modelo/entidad).
public class alumno {

 // =========================
 // ATRIBUTOS (propiedades)
 // =========================
 // Cambiamos a protected para permitir reutilización en clases derivadas.
 protected String nombre;
 protected String apellido;
 protected int edad;
 protected char sexo;

 // =========================
 // CONSTRUCTORES
 // =========================

 // Constructor SIN parámetros
 // Su propósito es crear un alumno con valores predefinidos.
 public alumno() {
     this.nombre = "Erick";
     this.apellido = "Cristobal";
     this.edad = 20;
     this.sexo = 'm';
 }

 // Constructor CON parámetros
 // Su propósito es permitir crear un alumno asignando datos desde fuera (más flexible).
 public alumno(String nombre, String apellido, int edad, char sexo) {
     this.nombre = nombre;
     this.apellido = apellido;
     this.edad = edad;
     this.sexo = sexo;
 }

 // =========================
 // MÉTODOS ACCESORES (GETTERS)
 // =========================
 public String getnombre() {
     return nombre;
 }

 public String getapellido() {
     return apellido;
 }

 public int getedad() {
     return edad;
 }

 public char getsexo() {
     return sexo;
 }

 // =========================
 // MÉTODO DE IMPRESIÓN / SALIDA
 // =========================
 public void imprimir() {
     System.out.print("********IMPRESION*****");
     System.out.print(" su nombre es: " + this.getnombre());
     System.out.print(" su apellido es: " + this.getapellido());
     System.out.print(" su edad es: " + this.getedad());
     System.out.print(" su sexo es: " + this.getsexo());

     if (this.getsexo() == 'm') {
         System.out.print(" su sexo es masculino");
     } else if (this.getsexo() == 'f') {
         System.out.print(" su sexo es femenino");
     } else {
         System.out.print(" No valido");
     }

     System.out.print(" **************");
 }
}