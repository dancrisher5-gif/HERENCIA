package herencia;

//Clase derivada: alumnoIntercambio HEREDA de alumno
public class alumnoIntercambio extends alumno {

 private String paisDestino;
 private String universidadDestino;

 public alumnoIntercambio() {
     super();
     this.paisDestino = "Canada";
     this.universidadDestino = "Universidad Ejemplo";
 }

 public alumnoIntercambio(String nombre, String apellido, int edad, char sexo,
                          String paisDestino, String universidadDestino) {
     super(nombre, apellido, edad, sexo);
     this.paisDestino = paisDestino;
     this.universidadDestino = universidadDestino;
 }

 public String getPaisDestino() {
     return paisDestino;
 }

 public String getUniversidadDestino() {
     return universidadDestino;
 }

 @Override
 public void imprimir() {
     super.imprimir();
     System.out.print(" | pais destino: " + this.getPaisDestino());
     System.out.print(" | universidad: " + this.getUniversidadDestino());
 }
}
