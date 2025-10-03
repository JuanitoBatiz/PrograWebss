package org.example;

import org.example.figura.figura;
import org.example.figura.impl.Cuadrado;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        figura figura = new Cuadrado();
        Cuadrado cuadrado = new Cuadrado();
        System.out.println(figura.area());
        System.out.println(figura.perimetro());
        System.out.println(cuadrado.area());
        System.out.println(cuadrado.perimetro());
    }
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.

}