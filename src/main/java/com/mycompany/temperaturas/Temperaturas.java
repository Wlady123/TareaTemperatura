package com.mycompany.temperaturas;

public class Temperaturas {

    public static void main(String[] args) {
    String [] ciudades = {"Quito", "Guayaquil","Cuenca"}; 
    String [] dias = {"Lunes", "Martes","Miercoles","Jueves","Viernes","Sabado","Domingo"}; 
    String [] semanas = {"Semana 1", "Semana 2"};    
    
    int [][][] temperaturas = {
        
     //QUITO (2 SEMANAS X 7 DIAS)
        {
            {22,23,20,21,24,22,19},// SEMANA 1 
            {23,22,21,20,23,24,18}// SEMANA 2 
        }, 
     //GUAYAQUIL  (2 SEMANAS X 7 DIAS)   
        {
            {30,31,28,29,32,30,27},// SEMANA 1
            {29,28,31,30,27,31,29} // SEMANA 2        
        
        }, 
        
     //CUENCA  (2 SEMANAS X 7 DIAS)   
        {
            {20,21,18,19,22,20,16},// SEMANA 1
            {21,20,19,17,21,22,15} // SEMANA 2        
        
        }     
           
    }; 
    
    //CALCULAR Y MOSTRAR PROMEDIOS POR CIUDAD Y SEMANA 
        System.out.println("== PROMEDIOS DE TEMPERATURAS POR CIUDAD Y SEMANA ===\n");
        for (int ciudad = 0; ciudad < ciudades.length; ciudad++){
            System.out.println("---" + ciudades[ciudad]+ "---");
            for (int semana=0; semana < semanas.length; semana++){
                int suma = 0; 
                
                //SUMAR LAS TEMPERATIRAS DE LA SEMANA 
                for (int dia=0; dia < dias.length; dia++) {
                    suma += temperaturas[ciudad][semana][dia];
                }
                
                //CALCULAR EL PROMEDIO 
                double promedio = (double) suma / dias.length; 
                
                //MOSTRAR EL RESULTADO
                System.out.printf("%s: %.2f°c\n", semanas[semana], promedio);
              
            }
            System.out.println(); //LINEA EN BLANCO ENTRE CIUDADES
        }
    
    }
}
