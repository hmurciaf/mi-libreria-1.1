package com.murcia.utils;

public class ColaEnlazada<T> extends ListaEnlazada<T> {
    public Object clone() {
        ListaEnlazada<T> copia = new ColaEnlazada<>();
        Nodo<T> curr = head;

        while (curr != null) {
            copia.add(curr.getData());
            curr = curr.getNext();
        }

        return copia;
    }
    public void encolar(T e) {
        add(e);
    }
    public T desencolar() {
        return poll();
    }
}
