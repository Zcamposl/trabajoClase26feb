package banco;

import java.util.Scanner;

public class Cuenta {

    private String nombre;

    public Cuenta (String nombre){
        this.nombre = nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getNombre() {
        return nombre;
    }

    public static void main (String[] args){

        Scanner sc = new Scanner(System.in);
        int opcion;
        double saldo = 0;

        do {
            System.out.println("   BANCO   ");
            System.out.println("1. Registrarse ");
            System.out.println("2. Depositar");
            System.out.println("3. Retirar");
            System.out.println("4. Consultar saldo actual");
            System.out.println("5. Salir");

            opcion = sc.nextInt();

            switch(opcion){

                case 1:

                    System.out.println( "Ingrese su nombre");
                    String nombre = sc.next();

                    System.out.println("Ingrese su edad");
                    int edad = sc.nextInt();
                    if (edad < 18){
                        System.out.println("Tienes que ser mayor de edad");
                        break;

                    }


                    System.out.println(" ");

                    System.out.println("¿Desea crear la cuenta con monto inicial?");
                    System.out.println("1. Si");
                    System.out.println("2. No");

                    int desicion = sc.nextInt();

                    if ( desicion == 1 ){
                        System.out.println("Ingrese el monto");
                        double monto = sc.nextInt();
                        saldo=monto;
                        if (monto < 50000){
                            System.out.println("La cantidad no es suficiente");
                        }
                        System.out.println("Cuenta creada con exito");


                    }
                    break;

                case 2:

                        System.out.println("¿Cuanto dinero desea depositar?");
                        double deposito = sc.nextInt();
                         saldo = deposito;
                        System.out.println("Deposito exitoso");
                        break;


                case 3:

                    System.out.println("¿Cuanto dinero desea retirar?");
                    double retiro = sc.nextInt();
                    saldo = saldo - retiro;

                    if (retiro <= saldo){
                    System.out.println("Saldo insuficiente");
                    }else{
                        System.out.println("Retito exitoso");

                    }

                    break;


                case 4:

                    System.out.println("Saldo actual de la cuenta es: " + (saldo));

                    break;


                default:
                    System.out.println("opcion no valida");

            }

        }while (opcion!=5);

        sc.close();


    }


}
