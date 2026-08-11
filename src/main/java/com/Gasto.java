package com;

import java.time.LocalDate;
import java.util.Date;

public class Gasto {
    LocalDate fecha;
    String description;
    double valor;
    Tipo tipo;
    //todo: agregar id


    public Gasto(LocalDate fecha, String description, double valor,Tipo tipo){
        this.fecha = fecha;
        this.description = description;
        this.valor = valor;
        this.tipo = tipo;

    }

    public double getValor() {
        return valor;
    }

    @Override
    public String toString() {
        return "Gasto{" +
                "fecha=" + fecha +
                ", description='" + description + '\'' +
                ", valor=" + valor +
                ", tipo=" + tipo +
                '}';
    }
}
