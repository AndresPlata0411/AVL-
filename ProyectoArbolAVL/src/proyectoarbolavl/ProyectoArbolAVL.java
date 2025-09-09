/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectoarbolavl;

import java.util.ArrayList;

/**
 *
 * @author cjcalvo
 */
public class ProyectoArbolAVL {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        ArrayList<Integer> pre = new ArrayList<>();
        pre.add(1);
        pre.add(2);
        pre.add(4);
        pre.add(7);
        pre.add(8);
        pre.add(11);
        pre.add(5);
        pre.add(3);
        pre.add(6);
        pre.add(9);
        pre.add(10);
        
        ArrayList<Integer> in = new ArrayList<>();
        in.add(7);
        in.add(4);
        in.add(11);
        in.add(8);
        in.add(2);
        in.add(5);
        in.add(1);
        in.add(3);
        in.add(9);
        in.add(6);
        in.add(10);
        
        Arbol myTree = new Arbol();
        myTree.setRaiz(myTree.parcialRec(in,pre));
        myTree.TreePrinter();
        
    }

}
