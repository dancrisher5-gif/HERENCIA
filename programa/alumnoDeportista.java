package herencia;

//Clase derivada: alumnoDeportista HEREDA de alumno
public class alumnoDeportista extends alumno {

 private String deporte;
 private int horasEntrenamiento;

 public alumnoDeportista() {
     super();
     this.deporte = "Futbol";
     this.horasEntrenamiento = 5;
 }

 public alumnoDeportista(String nombre, String apellido, int edad, char sexo,
                         String deporte, int horasEntrenamiento) {
     super(nombre, apellido, edad, sexo);
     this.deporte = deporte;
     this.horasEntrenamiento = horasEntrenamiento;
 }

 public String getDeporte() {
     return deporte;
 }

 public int getHorasEntrenamiento() {
     return horasEntrenamiento;
 }

 @Override
 public void imprimir() {
     super.imprimir();
     System.out.print(" | deporte: " + this.getDeporte());
     System.out.print(" | horas entrenamiento/semana: " + this.getHorasEntrenamiento());
 }
}