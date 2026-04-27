/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ec.edu.ups.agendatelefonica;
import ec.edu.ups.agenda.clases.OperadoraTelefonica;
import ec.edu.ups.agenda.clases.Persona;
import ec.edu.ups.agenda.clases.Telefono;
import java.util.Date;
import java.util.ArrayList;
import java.util.Scanner;
 
public class AgendaTelefonica {
    
     static Scanner entrada = new Scanner(System.in);
    static ArrayList<Persona> personas = new ArrayList<>();
    static ArrayList<OperadoraTelefonica> operadoras = new ArrayList<>();

    public static void main(String[] args) {
        int opcion;

        do {
            System.out.println(" AGENDA TELEFONICA ");
            System.out.println("1. Registrar Contactos");
            System.out.println("2. Registrar Operadoras");
            System.out.println("3. Salir");
            System.out.print("Selecciona la  opcion que desees : ");
            opcion = entrada.nextInt();

            switch (opcion) {
                case 1:
                    registrarContacto();
                    break;
                case 2:
                    registrarOperadora();
                    break;
                case 3:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opcion incorrecta");
            }

        } while (opcion != 3);
     }

        public static void registrarContacto() {
        System.out.println(" REGISTRO DE CONTACTOS ");

        System.out.print("Cedula: ");
        String cedula = entrada.next();

        System.out.print("Nombre: ");
        String nombre = entrada.next();

        System.out.print("Añoo de nacimiento: ");
        int añoo = entrada.nextInt();

        System.out.print("Mes de nacimiento, del 1 al 12 : ");
        int mes = entrada.nextInt();

        System.out.print("Dia de nacimiento: ");
        int dia = entrada.nextInt();

        Date fechaNacimiento = new Date(añoo - 1900, mes, dia);
        Persona persona = new Persona(cedula, nombre, fechaNacimiento);
        personas.add(persona);

        System.out.println("Tu contacto ya esta registrado");
    }

        public static void registrarOperadora() {
        System.out.println(" REGISTRO DE LAS operadoras");

        System.out.print("Codigo de la operadora que usas : ");
        int codigo = entrada.nextInt();

        System.out.print("Nombre de la operadora que usas : ");
        String nombre = entrada.next();

        OperadoraTelefonica operadora = new OperadoraTelefonica(codigo, nombre);
        operadoras.add(operadora);

        System.out.println("Tu operadora esta registrada corectamente ");
    
        
       


        /*
        Date fechaDeNacimientoUno= new Date(200, 0, 51);
        Persona personaUno = new Persona("0101010", "PepitoPerez", fechaDeNacimientoUno);
        OperadoraTelefonica operadoraUno = new OperadoraTelefonica(1, "Claro");
        
        
        Telefono telefonoUno = new Telefono(991275411, "Movil", personaUno, operadoraUno);
        
          System.out.println("Datos del telefono Uno:"+ telefonoUno);
          System.out.println("***********************************");
          System.out.println(" Datos que tiene el telefono");
          System.out.println("Numero de telefono : " + telefonoUno.getNumero());
          System.out.println("Tipo: " + telefonoUno.getTipo());
          System.out.println(" ------------------------------------------------");
          System.out.println("Datos que tiene la perosna");
          System.out.println("Cedula de la persona : " + telefonoUno.getUnaPersona().getCedula());
          System.out.println("Nombre de la persona: " + telefonoUno.getUnaPersona().getNombre());
          System.out.println("Fecha Nacimiento de la persona: " + telefonoUno.getUnaPersona().getFechaNacimiento());
          System.out.println(" ------------------------------------------------");
          System.out.println("Datos que tiene la operadora");
          System.out.println("Codigo: " + telefonoUno.getUnaOperadora().getCodigo());
          System.out.println("Nombre de la operadora que se esta usando : " + telefonoUno.getUnaOperadora().getNombre());
          
          //Manejo de listas en java 
          ArrayList<OperadoraTelefonica> operadoras= new ArrayList();
          Scanner entrada = new Scanner(System.in);
          String continuar = "N";
          do {
              System.out.println("ingrese el codigo de la operadora");
              int codigo = entrada.nextInt();
              System.out.println("ingrese el nombre de la operadora");
              String nombre = entrada.next();
              
              OperadoraTelefonica operadora = new OperadoraTelefonica();
              operadora.setCodigo(codigo);
              operadora.setNombre(nombre);
              operadoras.add(operadora);
              
              
              System.out.println("Desea ingresar otra persona ? (S/N)");
              continuar = entrada.next();
          } while(continuar.equalsIgnoreCase("S"));
          
          for(OperadoraTelefonica operadorita : operadoras){
              System.out.println(operadorita);
          }
          
          /*
          Menu
          1. Registrar contractos (implementar)
          2. Registrar Operadoras ( implementar)
          3. Registrar Telefonos  ( no implementar)
          4. Salir
          Subir a Github (enlace publico en teams 
          */
          
    }
}
