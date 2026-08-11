package com;

import java.time.LocalDate;
import java.util.Date;
import java.util.Scanner;

public class Menu {
    public void mostrarMenu(){
        String variableSelected;
        Scanner sc = new Scanner(System.in);
        System.out.println("///////Bienvenido al gestor de gastos/////////");
        System.out.println("Oprima 1. Para ingresar un gasto");
        System.out.println("Oprima 2. Para modificar un gasto");
        System.out.println("Oprima 3. Para agregar dinero a su presupuesto");
        System.out.println("Oprima 4. para ingresar una fecha para generar un reporte");
        System.out.println("Oprima 5. para salir");
        variableSelected = sc.nextLine();
        elegirOpcion(variableSelected);
        sc.close();
    }
    public void elegirOpcion(String variable){
        Scanner sc = new Scanner(System.in);
        String tipoOg;
        Tipo tipo = Tipo.ENTRETENIMIENTO;
        switch (variable){
            case "1":
                LocalDate fecha = LocalDate.now();
                System.out.println("Ingrese en el siguiente orden el gasto: descripcion");
                String description = sc.nextLine();
                System.out.println("Ingrese el valor");
                double valor = Double.parseDouble(sc.nextLine());
                System.out.println("Ingrese un numero de las siguientes opciones 1.ENTRETENIMIENTO, 2.TRANSPORTE, 3.COMIDA, 4.DEUDA, 5.SERVICIOS, 6.URGENCIAS" );
                tipoOg = sc.nextLine();
                switch (tipoOg) {
                    case "1" -> tipo = Tipo.ENTRETENIMIENTO;
                    case "2" -> tipo = Tipo.TRANSPORTE;
                    case "3" -> tipo = Tipo.COMIDA;
                    case "4" -> tipo = Tipo.DEUDA;
                    case "5" -> tipo = Tipo.SERVICIOS;
                    case "6" -> tipo = Tipo.URGENCIAS;
                    default -> System.out.println("Opción errónea, vuelva a empezar");
                }
                Gasto gasto = new Gasto(fecha,description, valor, tipo);
                System.out.println(gasto.toString());
                break;
            case "2":
                //todo:agregar respto de opciones
        }
    }
}
