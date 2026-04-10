package com.murcia.utils;

public class Consola {
    public static void clrscr() {
        System.out.print("\033[2J");  // Limpiar pantalla
    }
    public static void clreol() {
        System.out.print("\033[2J");  // Limpiar hasta final de la linea actual
    }
    public static void clreos() {
        System.out.print("\033[2J");  // Limpiar hasta final de la pantalla
    }
    public static void gotoxy(int col, int row) {
        System.out.print("\033[" + row + ";" + col + "H");// Texto en fila row columna col
    }
    public static void print(String msg, int col, int row) {
        gotoxy(col, row);
        System.out.print(msg);
    }
}