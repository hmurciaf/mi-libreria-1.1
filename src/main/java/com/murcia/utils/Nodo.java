package com.murcia.utils;

public class Nodo<T> {
    private T data;
    private Nodo<T> next;

    public Nodo() {}
    public Nodo(T data) {
        setData(data);
    }
    public T getData() {
        return data;
    }
    public void setData(T data) {
        this.data = data;
    }
    public Nodo getNext() {
        return next;
    }
    public void setNext(Nodo sig) {
        next = sig;
    }    @Override
    public String toString() {
        return data + "";
    }
}