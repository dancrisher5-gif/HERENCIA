package herencia;

//Clase derivada: alumnoBecado HEREDA de alumno
public class alumnoBecado extends alumno {

 // Atributos adicionales (propios de la clase derivada)
 private String tipoBeca;
 private double porcentajeBeca;

 // Constructor sin parámetros
 public alumnoBecado() {
     // super() llama al constructor sin parámetros de alumno
     super();
     this.tipoBeca = "Academica";
     this.porcentajeBeca = 50.0;
 }

 // Constructor con parámetros (reutiliza atributos del padre con super)
 public alumnoBecado(String nombre, String apellido, int edad, char sexo,
                     String tipoBeca, double porcentajeBeca) {
     super(nombre, apellido, edad, sexo);
     this.tipoBeca = tipoBeca;
     this.porcentajeBeca = porcentajeBeca;
 }

 public String getTipoBeca() {
     return tipoBeca;
 }

 public double getPorcentajeBeca() {
     return porcentajeBeca;
 }

 // Reutilizamos imprimir() del padre y agregamos información extra
 @Override
 public void imprimir() {
     super.imprimir(); // imprime lo general del alumno
     System.out.print(" | tipo de beca: " + this.getTipoBeca());
     System.out.print(" | porcentaje: " + this.getPorcentajeBeca() + "%");
 }
}
