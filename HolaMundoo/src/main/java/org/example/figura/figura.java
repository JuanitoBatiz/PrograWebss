package org.example.figura;


import lombok.Data;

@Data
public abstract class figura {

    public abstract double perimetro();
    public abstract double area();

    public void imprimr(){
        System.out.println("Figura");
    }

}
