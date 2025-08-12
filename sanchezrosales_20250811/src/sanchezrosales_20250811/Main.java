/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sanchezrosales_20250811;

/**
 *
 * @author UFG
 */
public class Main {

    //VARIABLES GLOBALES
    public static int horasSegunDia = 24;
    public static int segundosEnUnaHora= 3600;
    public static int segundosEnUnMinuto= 60;
    
    public static void main(String[] args) {
        
        //VARIABLE LOCAL
        int segundosTotales = 91111;
        //se asigna el valor de dias a la variable
        int dias = calcularDias(segundosTotales);
        //se asigna el valor de segundos excedentes o restantes despues de haber calculado los dias
        int segundosRestantes = obtenerSegundosRestantesDespuesDeExtraerDias(segundosTotales);
        //se asigna el valor de las horas a partir de los segundos excedentes del calculo de dias
        int horas = calcularHoras(segundosRestantes);
        //se asigna el valor de segundos excedentes a partir del calculo de horas 
        int segundosRestantesDespuesDeExtHoras = obtenerSegundosRestantesDespuesDeExtraerHoras(segundosRestantes);
        //se asigna el valor de los minutos a partir de los segundos restantes del calculo de horas
        int minutos = calcularMinutos(segundosRestantes);
        //los segundos que quedan despues de haber realizado todos los calculos anteriuores
        int SegundosRestantesLuegoDeExtraerMinutos = obtenerSegundosRestantesLuegoDeExtraerMinutos(segundosRestantes);
       
        System.out.println("Usted ha solicitado calcular los dias, horas, minutos y segundos a partir de un numero mayor a 86400");
        System.out.println("Usted ha indicado el valor actual de segundos como:"+segundosTotales );
        System.out.println("Dias: "+dias);
        System.out.println("Horas: "+horas);
        System.out.println("minutos: "+minutos);
        System.out.println("segundos: "+SegundosRestantesLuegoDeExtraerMinutos);
    }
    
    /****************Modulo para calcular la cantidad de dias****************/
    
    public static int calcularDias (int segundosTotales){
        return segundosTotales/ (Main.horasSegunDia*Main.segundosEnUnaHora);   
    }
    
    /****************Modulo para calcular los segundos restantes luego de extraer los dias****************/
    public static int obtenerSegundosRestantesDespuesDeExtraerDias(int segundosTotales){
    return segundosTotales % (Main.horasSegunDia*Main.segundosEnUnaHora);
    }
    
    /****************Modulo para calcular las horas****************/
    public static int calcularHoras(int segundosRestantes){
    return segundosRestantes / Main.segundosEnUnaHora;
    }
    
    /****************Modulo para calcular los segundos restantes despues de extraer las horas****************/
    public static int obtenerSegundosRestantesDespuesDeExtraerHoras(int segundosRestantes){
    return segundosRestantes % Main.segundosEnUnaHora;
    }
    
    /****************Modulo para calcular la cantidad de minutos a partir de los segundos restantes****************/
    public static int calcularMinutos(int segundosRestantes){
    return segundosRestantes / Main.segundosEnUnMinuto;
    }
    
    /****************Modulo para calcular los segundos restantes de toda la operacion****************/
    public static int obtenerSegundosRestantesLuegoDeExtraerMinutos(int segundosRestantes ){
    return segundosRestantes % Main.segundosEnUnMinuto;
        
    }
}
