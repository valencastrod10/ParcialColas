import java.util.Scanner;

public class GestionBanco {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        Banco[] cola = new Banco[20];
        int frente = 0;   
        int ultimo = 0;   
        int opcion = 0;
        int contadorTurnos = 1; 

        do {
            System.out.println("\n SISTEMA DE TURNOS ");
            System.out.println("1. Llegada de cliente ");
            System.out.println("2. Atender cliente ");
            System.out.println("3. Ver siguiente cliente ");
            System.out.println("4. Ver cola actual");
            System.out.println("5. Mostrar Turnos (Atendidos/Pendientes)");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = entrada.nextInt();
            entrada.nextLine(); 


            switch (opcion) {
                case 1: 
                    if (ultimo < cola.length) {
                        System.out.print("Nombre: "); String nom = entrada.nextLine();
                        System.out.print("Servicio: "); String serv = entrada.nextLine();
                        System.out.print("Hora: "); String hora = entrada.nextLine();
                        
                        
                        cola[ultimo] = new Banco(contadorTurnos++, nom, serv, hora, false);
                        ultimo++; 
                        System.out.println("Cliente registrado en la fila.");
                    } else {
                        System.out.println("Error: La fila esta llena.");
                    }
                    break;

                case 2: 
                    if (frente < ultimo) {
                        System.out.println("Atendiendo a: " + cola[frente].getNombre());
                        cola[frente].setAtendido(true); 
                        frente++; 
                    } else {
                        System.out.println("No hay clientes esperando.");
                    }
                    break;

                case 3: 
                    if (frente < ultimo) {
                        System.out.println("Siguiente en turno: " + cola[frente].getNombre());
                    } else {
                        System.out.println("Nadie en fila.");
                    }
                    break;

                case 4: 
                    System.out.println("\n FILA DE ESPERA ");
                    if (frente == ultimo) System.out.println("Vacia.");
                    for (int i = frente; i < ultimo; i++) {
                        System.out.println("Turno #" + cola[i].getId() + " - " + cola[i].getNombre());
                    }
                    break;

                case 5: 
                    System.out.println("\n HISTORIAL DE TURNOS DEL DIA ");
                    for (int i = 0; i < ultimo; i++) {
                        String estado = cola[i].isAtendido() ? "[ATENDIDO]" : "[EN ESPERA]";
                        System.out.println(estado + " " + cola[i].getNombre() + " (Servicio: " + cola[i].getTipoServicio() + ")");
                    }
                    break;
            }
        } while (opcion != 6);
        
        entrada.close();
    }
}