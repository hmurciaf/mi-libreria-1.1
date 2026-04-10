package com.murcia.utils;
import java.util.Scanner;

public class Input {
    private static Scanner sc = new Scanner(System.in);

    public static char nextChar(String msg) {
        System.out.print(msg);
        return sc.next().charAt(0);
    }
    public static String next(String msg) {
        System.out.print(msg);
        return sc.next();
    }
    public static String nextLine(String msg) {
        System.out.print(msg);
        return sc.nextLine();
    }
    public static int nextInt(String msg, int low, int high) {
        int value = 0;
        int min = Math.min(low, high);
        int max = Math.max(low, high);
        do
            value = nextInt(msg, true);
        while (value < min || value > max);
        return value;
    }
    public static int nextInt(String msg, boolean mustBeInt) {
        int value = 0;
        do
            value = nextInt(msg);
        while (value == Integer.MAX_VALUE && mustBeInt);
        return value;
    }
    public static int nextInt(String msg) {
        String str = next(msg).replace(',', '.').replaceAll("\\..*", "");
        return str.matches("^-?\\d+$") ? Integer.parseInt(str) : Integer.MAX_VALUE;
    }
    public static int genInt(int low, int high) {
        return (int) (Math.floor(Math.random() * (Math.abs(high - low) + 1)) + Math.min(low, high));
    }
    public static int[] genIntArray(int t) {
        return genIntArray(t, Byte.MIN_VALUE, Byte.MAX_VALUE);
    }
    public static int[] genIntArray(int t, int low, int high) {
        int [] arr = new int[t];
        int min = Math.min(low, high);
        int max = Math.max(low, high);
        for (int p = 0; p < t; p++)
            arr[p] = genInt(min, max);
        return arr;
    }
    public static float nextFloat(String msg) {
        String str = next(msg).replace(',', '.');
        return str.matches("^[-+]?[0-9]*\\.?[0-9]+([eE][-+]?[0-9]+)?$")
            ? Float.parseFloat(str) : Float.MAX_VALUE;
    }
}