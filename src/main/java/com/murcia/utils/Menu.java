package com.murcia.utils;

public class Menu {
    private String title;
    private String option[];
    private char type;  // vertical or horizontal
    private String separator;
    private char select;

    public Menu() {}
    public Menu(String [] option, char type, String separator, String title) {
        this.option = new String[option.length];
        System.arraycopy(option, 0, this.option, 0, option.length);
        this.type = type;
        this.separator = separator;
        this.title = title;
    }
    public boolean contains(String content[], char element) {
        for (String opt : option)
            if (opt.charAt(0) == element) return true;
        return false;
    }
    public char select(String question) {
        char sel = ' ';
        do
            sel = Input.nextChar(this + question);
        while (!contains(option, sel));
        return sel;
    }
    public String toString() {
        String txt = "";
        if (!title.equals("")) txt += title + "\n";
        for (String o : option)
            txt += o + ((type + "").toUpperCase().equals("V") ? "\n" : separator);
        return txt;
    }
}