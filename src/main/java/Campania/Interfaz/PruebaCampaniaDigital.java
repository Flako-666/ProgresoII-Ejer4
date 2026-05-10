package Campania.Interfaz;

import Campania.Negocio.CampaniaDigital;
import java.util.Scanner;

public class PruebaCampaniaDigital {
    public static void main(String[] args) {
        final int MAX = 5;
        int opc, i, indice = 0, campania;

        String nombreCampania;
        int clics;
        int conversiones;

        Scanner sc = new Scanner(System.in);

        CampaniaDigital cd[] = new CampaniaDigital[MAX];

        do {
            System.out.println("================================");
            System.out.println("1. Ingresar campaña digital");
            System.out.println("2. Mostrar reporte por número");
            System.out.println("3. Modificar clics");
            System.out.println("4. Modificar conversiones");
            System.out.println("5. Mostrar todas las campañas");
            System.out.println("6. Salir");
            System.out.println("Ingrese una opcion: ");

            opc = Integer.parseInt(sc.nextLine());

            switch (opc) {
                case 1:
                    if (indice < cd.length) {
                        System.out.println("Ingrese nombre de la campaña numero " + (indice + 1) + ": ");
                        nombreCampania = sc.nextLine();

                        System.out.println("Ingrese numero de clics: ");
                        clics = Integer.parseInt(sc.nextLine());

                        System.out.println("Ingrese numero de conversiones: ");
                        conversiones = Integer.parseInt(sc.nextLine());

                        cd[indice] = new CampaniaDigital(nombreCampania, clics, conversiones);
                        indice++;

                        System.out.println("Campaña registrada correctamente.");
                    } else {
                        System.out.println("Espacio lleno, no se puede crear nuevas campañas...");
                    }
                    break;

                case 2:
                    System.out.println("Ingrese numero de campaña: ");
                    campania = Integer.parseInt(sc.nextLine()) - 1;

                    if (campania >= 0 && campania < indice) {
                        if (cd[campania] != null) {
                            System.out.println("Campaña numero: " + (campania + 1));
                            System.out.println(cd[campania].mostrarReporte());
                        } else {
                            System.out.println("Campaña no registrada");
                        }
                    } else {
                        System.out.println("Campaña ingresada es incorrecta...");
                    }
                    break;

                case 3:
                    System.out.println("Ingrese numero de campaña: ");
                    campania = Integer.parseInt(sc.nextLine()) - 1;

                    if (campania >= 0 && campania < indice) {
                        if (cd[campania] != null) {
                            System.out.println("Ingrese nuevo numero de clics: ");
                            clics = Integer.parseInt(sc.nextLine());

                            cd[campania].setClics(clics);
                            System.out.println("Clics modificados correctamente.");
                        } else {
                            System.out.println("Campaña no encontrada...");
                        }
                    } else {
                        System.out.println("Campaña ingresada es incorrecta...");
                    }
                    break;

                case 4:
                    System.out.println("Ingrese numero de campaña: ");
                    campania = Integer.parseInt(sc.nextLine()) - 1;

                    if (campania >= 0 && campania < indice) {
                        if (cd[campania] != null) {
                            System.out.println("Ingrese nuevo numero de conversiones: ");
                            conversiones = Integer.parseInt(sc.nextLine());

                            cd[campania].setConversiones(conversiones);
                            System.out.println("Conversiones modificadas correctamente.");
                        } else {
                            System.out.println("Campaña no encontrada...");
                        }
                    } else {
                        System.out.println("Campaña ingresada es incorrecta...");
                    }
                    break;

                case 5:
                    for (i = 0; i < cd.length; i++) {
                        if (cd[i] != null) {
                            System.out.println("Campaña numero: " + (i + 1));
                            System.out.println(cd[i].mostrarReporte());
                        } else {
                            System.out.println("Campaña numero " + (i + 1) + ": no registrada");
                        }
                    }
                    break;

                case 6:
                    System.out.println("Gracias por usar nuestro programa...");
                    break;

                default:
                    System.out.println("Valor ingresado incorrecto.");
                    break;
            }

        } while (opc != 6);
    }
}