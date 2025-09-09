/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectoarbolavl;

/**
 *
 * @author cjcalvo
 */
public class Nodo {

    private int dato;
    private Nodo der;
    private Nodo izq;
    private int fe;

    public Nodo(int dato) {
        this.dato = dato;
        der = null;
        izq = null;
        fe = 1;
    }

    public int getDato() {
        return dato;
    }

    public Nodo getDer() {
        return der;
    }

    public Nodo getIzq() {
        return izq;
    }

    public int getFe() {
        return fe;
    }

    public void setDato(int dato) {
        this.dato = dato;
    }

    public void setDer(Nodo der) {
        this.der = der;
    }

    public void setIzq(Nodo izq) {
        this.izq = izq;
    }

    public void setFe(int fe) {
        this.fe = fe;
    }

}
