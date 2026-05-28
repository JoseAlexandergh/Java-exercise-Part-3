 
 import java.util.Scanner;
  public class Ejercicio_Part_3 {
   public static void main(String[] args) {

    Scanner leer = new Scanner(System.in);

    // Info Perro

    System.out.println("Ingrese el nombre del perro:");
    String nombrePerro = leer.nextLine();

    System.out.println("Ingrese la raza del perro:");
    String razaPerro = leer.nextLine();

    System.out.println("Ingrese la fecha de nacimiento del perro:");
    String fechaPerro = leer.nextLine();

    System.out.println("Haga el favor de ingresar el peso del perro:");
    float pesoPerro = leer.nextFloat();
    leer.nextLine();

    System.out.println("Ingrese el lugar de entrenamiento donde usted llevo a su perro:");
    String lugar = leer.nextLine();

    // Perro

    Perro perro1 = new Perro(
            nombrePerro,
            razaPerro,
            fechaPerro,
            pesoPerro,
            lugar
    );

    // Info Gato

    System.out.println("Ingrese el nombre del gato:");
    String nombreGato = leer.nextLine();

    System.out.println("Ingrese la raza del gato:");
    String razaGato = leer.nextLine();

    System.out.println("Ingrese la fecha de nacimiento:");
    String fechaGato = leer.nextLine();

    System.out.println("Ingrese el peso del gato:");
    float pesoGato = leer.nextFloat();

    System.out.println("Ingrese la altura de salto que realiza su gato:");
    double salto = leer.nextDouble();


    Gato gato1 = new Gato(
            nombreGato,
            razaGato,
            fechaGato,
            pesoGato,
            salto
    );

    // metodos

    perro1.comer();
    perro1.comunicarse();

    gato1.comer();
    gato1.comunicarse();
   }
  }




