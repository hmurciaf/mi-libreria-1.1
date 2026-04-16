package com.murcia.utils;
import java.util.Objects;

public abstract class ListaEnlazada<T> {
    protected Nodo<T> head;
    private int size;

    public ListaEnlazada() {}

    public boolean add(T data) {
        Nodo<T> nuevo = new Nodo<>(data);

        if (head == null) {
            head = nuevo;
        } else {
            Nodo<T> curr = head;
            while (curr.getNext() != null)
                curr = curr.getNext();
            curr.setNext(nuevo);
        }

        size++;
        return true;
    }

    public boolean add(int index, T e) {
        if (index < 0 || index > size)
            throw new IndexOutOfBoundsException();

        if (index == 0) {
            addFirst(e);
            return true;
        }

        Nodo<T> prev = head;
        for (int i = 0; i < index - 1; i++)
            prev = prev.getNext();

        Nodo<T> nuevo = new Nodo<>(e);
        nuevo.setNext(prev.getNext());
        prev.setNext(nuevo);

        size++;
        return true;
    }

    public boolean addAll(T[] c) {
        boolean modified = false;
        for (T e : c) {
            add(e);
            modified = true;
        }
        return modified;
    }

    public boolean addAll(int index, T[] e) {
        if (index < 0 || index > size)
            throw new IndexOutOfBoundsException();

        for (int i = 0; i < e.length; i++) {
            add(index + i, e[i]);
        }
        return e.length > 0;
    }

    public void addFirst(T e) {
        Nodo<T> nuevo = new Nodo<>(e);
        nuevo.setNext(head);
        head = nuevo;
        size++;
    }

    public void addLast(T e) {
        add(e);
    }

    public void clear() {
        head = null;
        size = 0;
    }

    public boolean contains(Object o) {
        Nodo<T> curr = head;

        while (curr != null) {
            if (Objects.equals(curr.getData(), o))
                return true;
            curr = curr.getNext();
        }

        return false;
    }

    public T element() {
        if (head == null)
            throw new RuntimeException("Lista vacía");
        return head.getData();
    }

    public T get(int index) {
        if (index < 0 || index >= size)
            throw new IndexOutOfBoundsException();

        Nodo<T> curr = head;

        for (int i = 0; i < index; i++)
            curr = curr.getNext();

        return curr.getData();
    }

    public T getFirst() {
        if (head == null)
            throw new RuntimeException("Lista vacía");
        return head.getData();
    }

    public T getLast() {
        if (head == null)
            throw new RuntimeException("Lista vacía");

        Nodo<T> curr = head;
        while (curr.getNext() != null)
            curr = curr.getNext();

        return curr.getData();
    }

    public int indexOf(Object o) {
        Nodo<T> curr = head;
        int index = 0;

        while (curr != null) {
            if (Objects.equals(curr.getData(), o))
                return index;
            curr = curr.getNext();
            index++;
        }

        return -1;
    }

    public void insert(int pos, T data) {
        if (pos < 0 || pos > size - 1) return;
        Nodo newNode = new Nodo(data);
        if (pos == 0) {
            newNode.setNext(head);
            head = newNode;
        } else {
            Nodo auxPrevious = head, auxNext = head.getNext();
            for (int i = 1; i < pos; i++) {
                auxPrevious = auxPrevious.getNext();
                auxNext = auxNext.getNext();
            }
            newNode.setNext(auxNext);
            auxPrevious.setNext(newNode);
        }
    }

    public int lastIndexOf(Object o) {
        Nodo<T> curr = head;
        int index = 0;
        int last = -1;

        while (curr != null) {
            if (Objects.equals(curr.getData(), o))
                last = index;
            curr = curr.getNext();
            index++;
        }

        return last;
    }

    public T poll() {
        if (head == null)
            return null;

        T val = head.getData();
        head = head.getNext();
        size--;
        return val;
    }

    public void push(T e) {
        addFirst(e);
    }

    public T remove() {
        return poll();
    }

    public T remove(int index) {
        if (index < 0 || index >= size)
            throw new IndexOutOfBoundsException();

        if (index == 0)
            return poll();

        Nodo<T> prev = head;

        for (int i = 0; i < index - 1; i++)
            prev = prev.getNext();

        Nodo<T> target = prev.getNext();
        prev.setNext(target.getNext());

        size--;
        return target.getData();
    }

    public boolean remove(Object o) {
        if (head == null)
            return false;

        if (Objects.equals(head.getData(), o)) {
            head = head.getNext();
            size--;
            return true;
        }

        Nodo<T> curr = head;

        while (curr.getNext() != null) {
            if (Objects.equals(curr.getNext().getData(), o)) {
                curr.setNext(curr.getNext().getNext());
                size--;
                return true;
            }
            curr = curr.getNext();
        }

        return false;
    }

    public T removeLast() {
        if (head == null)
            throw new RuntimeException("Lista vacía");

        if (head.getNext() == null) {
            T val = head.getData();
            head = null;
            size--;
            return val;
        }

        Nodo<T> curr = head;

        while (curr.getNext().getNext() != null)
            curr = curr.getNext();

        T val = (T) curr.getNext().getData();
        curr.setNext(null);
        size--;

        return val;
    }

    public boolean removeLastOccurrence(Object o) {
        int index = lastIndexOf(o);
        if (index == -1)
            return false;

        remove(index);
        return true;
    }

    public T set(int index, T element) {
        if (index < 0 || index >= size)
            throw new IndexOutOfBoundsException();

        Nodo<T> curr = head;

        for (int i = 0; i < index; i++)
            curr = curr.getNext();

        T old = curr.getData();
        curr.setData(element);

        return old;
    }

    public Nodo<T> head() {
        return head;
    }

    public int size() {
        return size;
    }

    public String toString() {
        String s = "[";
        Nodo<T> naux = head;

        while (naux != null) {
            s += naux.getData() + (naux.getNext() == null ? "" : ", ");
            naux = naux.getNext();
        }

        return s + "]";
    }
}