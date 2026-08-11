package com;

public class Presupuesto {
    private double valor;
    public Presupuesto(double valor){
        this.valor = valor;
    }
    //todo: posible singleton para que solo haya un presupuesto disponible



    public double calcularValor(Gasto gasto){
        return  valor - gasto.getValor();
    }
}
