package org.example;


import org.example.modelos.Base;
import org.example.modelos.Personaje;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //Instanciando las clases o modelos creados:
        //Creando objetos de las clases


        Personaje objetoPersonaje= new Personaje();
        Personaje objetoPersonajeDos= new Personaje("Batman","http://foto.com","El señor de la nocheee es mitad hombre mitad animal",100,30,20,"Yo soy batman",false);

        //accediendo a los atributos de nuestro objeto
        objetoPersonaje.setNombre("Guason");
        objetoPersonaje.setSalud(70);

        System.out.println(objetoPersonaje.getNombre());
        System.out.println(objetoPersonaje.getSalud());


    }

}