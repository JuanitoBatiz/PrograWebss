package org.example.figura.impl;

import lombok.Data;
import org.example.figura.figura;

@Data
public class Cuadrado extends figura {



    private double lado;
    @Override
    public double perimetro() {
        return lado * 4;
    }

    @Override
    public double area() {
        return lado * lado;
    }
}
