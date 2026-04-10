package com.murcia.utils;

class Proceso extends Thread {

    private int fila;
    private String nombre;

    public Proceso(String nombre, int fila) {
        this.nombre = nombre;
        this.fila = fila;
    }

    public void run() {

        for(int i=1;i<=10;i++) {

            System.out.print("\033[" + fila + ";5H");
            System.out.print("Proceso " + nombre + " paso " + i + "   ");

            try {
                Thread.sleep(500);
            } catch(Exception e) {}
        }
    }
}

public class DemoProceso {

    public static void main(String[] args) {

        System.out.print("\033[2J");

        new Proceso("A",5).start();
        new Proceso("B",7).start();
        new Proceso("C",9).start();

    }
}