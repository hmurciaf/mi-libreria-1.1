package com.murcia.utils;

public class Consola {
    private static int col = 1;
    private static int row = 1;

    public static void clrscr() {
        System.out.print("\033[2J");  // Limpiar pantalla
        col = row = 1;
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
    public static void print(String msg) {
        System.out.print(msg);
    }
    public static void println(String msg) {
        System.out.print(msg);
        row++;
        col = 1;
    }
    public static void print(String msg, int col, int row) {
        gotoxy(col, row);
        System.out.print(msg);
        Consola.col = col + msg.length();
        // row = ?
    }
}