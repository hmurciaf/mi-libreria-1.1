package com.murcia.utils;

public class Consola {
    private static int col = 1;
    private static int row = 1;

    public static int col() { return col;  }
    public static int row() { return row;  }
    public static void clrscr() {
        System.out.print("\033[2J");  // Limpiar pantalla
        col = row = 1;
    }
    public static void clreol() {
        System.out.print("\033[K");  // Limpiar hasta final de la linea actual
    }
    public static void clreos() {
        System.out.print("\033[J");  // Limpiar hasta final de la pantalla
    }
    public static void gotoxy(int col, int row) {
        Consola.col = col;  Consola.row = row;
        System.out.print("\033[" + row + ";" + col + "H");// Texto en fila row columna col
    }
    public static void print(String msg) {
        System.out.print(msg);
        int lastAt = msg.lastIndexOf('\n');
        col += lastAt == -1 ? msg.length() : msg.substring(lastAt + 1).length();
        row += msg.chars().filter(ch -> ch == '\n').count();
    }
    public static void println(String msg) {
        print(msg);
        row++;
        col = 1;
    }
    public static void print(String msg, int col, int row) {
        gotoxy(col, row);
        print(msg);
    }
}