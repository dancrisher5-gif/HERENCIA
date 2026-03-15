package herencia;

//Clase principal para probar la herencia y reutilización
public class principal {

 public static void main(String[] args) {

     System.out.println("=== ALUMNO BASE ===");
     alumno a1 = new alumno("Ana", "Lopez", 19, 'f');
     a1.imprimir();
     System.out.println("\n");

     System.out.println("=== ALUMNO BECADO ===");
     alumno a2 = new alumnoBecado("Luis", "Martinez", 21, 'm', "Deportiva", 75.0);
     a2.imprimir(); // polimorfismo (llama al imprimir() sobrescrito)
     System.out.println("\n");

     System.out.println("=== ALUMNO DEPORTISTA ===");
     alumno a3 = new alumnoDeportista("Sofia", "Garcia", 20, 'f', "Natacion", 8);
     a3.imprimir();
     System.out.println("\n");

     System.out.println("=== ALUMNO INTERCAMBIO ===");
     alumno a4 = new alumnoIntercambio("Carlos", "Hernandez", 22, 'm', "Japon", "Universidad de Tokio");
     a4.imprimir();
     System.out.println("\n");
 }
}