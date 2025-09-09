/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectoarbolavl;

import java.util.ArrayList;
import java.util.Stack;

/**
 *
 * @author cjcalvo
 */
public class Arbol {

    private Nodo raiz;

    public Nodo getRaiz() {
        return raiz;
    }

    public void setRaiz(Nodo raiz) {
        this.raiz = raiz;
    }

    public int alturaNodo(Nodo nodo) {
        if (nodo == null) {
            return 0;
        } else {
            return nodo.getFe();
        }
    }
    
    public int Altura(Nodo nodo) {
        if (nodo == null) {
            return 0;
        }
        return Math.max(Altura(nodo.getIzq()), Altura(nodo.getDer())) + 1;
    }

    public int factorEquilibrio(Nodo nodo) {
        if (nodo == null) {
            return 0;
        } else {
            return alturaNodo(nodo.getIzq()) - alturaNodo(nodo.getDer());            
        }
    }

    //%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%
    
    public Nodo rotacionDerecha(Nodo y) {
        Nodo x = y.getIzq();
        Nodo temp = x.getDer();

        x.setDer(y);
        y.setIzq(temp);

        y.setFe(Math.max(alturaNodo(y.getIzq()), alturaNodo(y.getDer())) + 1);
        x.setFe(Math.max(alturaNodo(x.getIzq()), alturaNodo(x.getDer())) + 1);

        return x;
    }

    public Nodo rotacionIzquierda(Nodo x) {
        Nodo y = x.getDer();
        Nodo temp = y.getIzq();

        y.setIzq(x); 
        x.setDer(temp);

        x.setFe(Math.max(alturaNodo(x.getIzq()), alturaNodo(x.getDer())) + 1);
        y.setFe(Math.max(alturaNodo(y.getIzq()), alturaNodo(y.getDer())) + 1);

        return y;
    }

    public void insertar(int valor) {
        this.raiz = insertar(valor, this.raiz);
    }

    public Nodo insertar(int valor, Nodo nodo) {
        if (nodo == null) {
            Nodo nuevo = new Nodo(valor);
            return nuevo;
        }
        
        if (valor < nodo.getDato()) {
            nodo.setIzq(insertar(valor, nodo.getIzq()));
        } else if (valor > nodo.getDato()) {
            nodo.setDer(insertar(valor, nodo.getDer()));
        } else {
            return nodo;
        }
        
        nodo.setFe(Math.max(Altura(nodo.getIzq()), Altura(nodo.getDer())) +1 );
        
        int facEquNodo = factorEquilibrio(nodo);
                
        int a = nodo.getDer() != null ? nodo.getDer().getDato() : 0 ;
        int b = nodo.getIzq() != null ? nodo.getIzq().getDato() : 0 ;
        
        if(facEquNodo > 1 && valor < b){
            System.out.println("Rotacion Derecha");
            return rotacionDerecha(nodo);
        }
        
        if(facEquNodo < -1 && valor > a){
            System.out.println("Rotacion Izquierda");
            return rotacionIzquierda(nodo);
        }
        
        if(facEquNodo > 1 && valor > b){
            System.out.println("Rotacion Doble Izquierda Derecha");
            nodo.setIzq(rotacionIzquierda(nodo.getIzq()));
            return rotacionDerecha(nodo);
        }
        
        if(facEquNodo < -1 && valor < a){
            System.out.println("Rotacion Doble Derecha Izquierda");
            nodo.setDer(rotacionDerecha(nodo.getDer()));
            return rotacionIzquierda(nodo);
        }
        
        return nodo;
    }

    //%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%
    public void Agregar_Nodo(int dato) {
        Nodo nodo = new Nodo(dato);
        if (raiz == null) {
            raiz = nodo;
        } else {
            Agregar_Nodo_Recursivo(raiz, nodo);
        }
    }

    public void Agregar_Nodo_Recursivo(Nodo nodo1, Nodo nodo2) {
        if (nodo2.getDato() < nodo1.getDato()) {
            if (nodo1.getIzq() == null) {
                nodo1.setIzq(nodo2);
            } else {
                Agregar_Nodo_Recursivo(nodo1.getIzq(), nodo2);
            }
        } else {
            if (nodo1.getDer() == null) {
                nodo1.setDer(nodo2);
            } else {
                Agregar_Nodo_Recursivo(nodo1.getDer(), nodo2);
            }
        }

    }

    //%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%
    public void Imprimir(Nodo nodo, int nivel) {
        if (nodo != null) {
            Imprimir(nodo.getDer(), nivel + 1);
            for (int i = 0; i < nivel; i++) {
                System.out.print("     ");
            }
            System.out.println(nodo.getDato());
            Imprimir(nodo.getIzq(), nivel + 1);
        }
    }
    
    //%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%Imprimir bonito

    public static int getcol(int h) {
        if (h == 1) {
            return 1;
        }
        return getcol(h - 1) + getcol(h - 1) + 1;
    }

    public static void printTree(int[][] M, Nodo root, int col, int row, int height) {
        if (root == null) {
            return;
        }
        M[row][col] = root.getDato();
        printTree(M, root.getIzq(), col - (int) Math.pow(2, height - 2), row + 1, height - 1);
        printTree(M, root.getDer(), col + (int) Math.pow(2, height - 2), row + 1, height - 1);
    }

    public void TreePrinter() {
        int h = Altura(this.raiz);
        int col = getcol(h);
        int[][] M = new int[h][col];
        printTree(M, this.raiz, col / 2, 0, h);
        for (int i = 0; i < h; i++) {
            for (int j = 0; j < col; j++) {
                if (M[i][j] == 0) {
                    System.out.print("   ");
                } else {
                    System.out.print(M[i][j] + " ");
                }
            }
            System.out.println();
        }
    }

    //%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%
    public void Preorden(Nodo nodo) {
        if (nodo == null) {
            return;
        }
        System.out.print(nodo.getDato() + " ");
        Preorden(nodo.getIzq());
        Preorden(nodo.getDer());
    }

    public void Inorden(Nodo nodo) {
        if (nodo == null) {
            return;
        }
        Inorden(nodo.getIzq());
        System.out.print(nodo.getDato() + " ");
        Inorden(nodo.getDer());
    }

    public void Posorden(Nodo nodo) {
        if (nodo == null) {
            return;
        }
        Posorden(nodo.getIzq());
        Posorden(nodo.getDer());
        System.out.print(nodo.getDato() + " ");
    }

    //%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%
    public int Sumar_recursivo(Nodo nodo) {
        if (nodo == null) {
            return 0;
        }
        return nodo.getDato() + Sumar_recursivo(nodo.getIzq()) + Sumar_recursivo(nodo.getDer());
    }

    public int Mayor(Nodo nodo) {
        if (nodo == null) {
            return 0;
        }
        return Math.max(nodo.getDato(), Math.max(Mayor(nodo.getIzq()), Mayor(nodo.getDer())));
    }

    public int Menor(Nodo nodo) {
        if (nodo.getIzq() == null) {
            return nodo.getDato();
        }
        return Menor(nodo.getIzq());
    }

    /*
    public String VerificarCompleto(Nodo nodo){
        if(nodo == null){
            return "No";
        }
        if(nodo.getIzq() != null && nodo.getDer()!= null){
            VerificarCompleto(nodo.getIzq());
        }
    }
     */

    //%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%
    public Nodo eliminarHojaHijoUnico(Nodo raiz, int dato) {
        if (raiz == null) {
            return null;
        }

        if (dato < raiz.getDato()) {
            raiz.setIzq(eliminarHojaHijoUnico(raiz.getIzq(), dato));
        } else if (dato > raiz.getDato()) {
            raiz.setDer(eliminarHojaHijoUnico(raiz.getDer(), dato));
        } else {
            // CASO 1: Nodo hoja
            if (raiz.getIzq() == null && raiz.getDer() == null) {
                return null;
            } // CASO 2: Nodo con un solo hijo
            else if (raiz.getIzq() == null) {
                return raiz.getDer();   // reemplazar por el hijo derecho
            } else if (raiz.getDer() == null) {
                return raiz.getIzq();   // reemplazar por el hijo izquierdo
            }
        }
        return raiz;
    }

    public Nodo eliminarPorSucesor(Nodo raiz, int dato) {
        if (raiz == null) {
            return null;
        }

        if (dato < raiz.getDato()) {
            raiz.setIzq(eliminarPorSucesor(raiz.getIzq(), dato));
        } else if (dato > raiz.getDato()) {
            raiz.setDer(eliminarPorSucesor(raiz.getDer(), dato));
        } else {
            // Caso nodo encontrado
            if (raiz.getIzq() == null) {
                return raiz.getDer();
            }
            if (raiz.getDer() == null) {
                return raiz.getIzq();
            }

            // Reemplazo con sucesor (mínimo del subárbol derecho)
            Nodo sucesor = minimo(raiz.getDer());
            raiz.setDato(sucesor.getDato());
            raiz.setDer(eliminarPorSucesor(raiz.getDer(), sucesor.getDato()));
        }
        return raiz;
    }

    private Nodo minimo(Nodo nodo) {
        while (nodo.getIzq() != null) {
            nodo = nodo.getIzq();
        }
        return nodo;
    }

    public Nodo eliminarPorPredecesor(Nodo raiz, int dato) {
        if (raiz == null) {
            return null;
        }

        if (dato < raiz.getDato()) {
            raiz.setIzq(eliminarPorPredecesor(raiz.getIzq(), dato));
        } else if (dato > raiz.getDato()) {
            raiz.setDer(eliminarPorPredecesor(raiz.getDer(), dato));
        } else {
            if (raiz.getIzq() == null) {
                return raiz.getDer();
            }
            if (raiz.getDer() == null) {
                return raiz.getIzq();
            }

            // Reemplazo con predecesor (máximo del subárbol izquierdo)
            Nodo predecesor = maximo(raiz.getIzq());
            raiz.setDato(predecesor.getDato());
            raiz.setIzq(eliminarPorPredecesor(raiz.getIzq(), predecesor.getDato()));
        }
        return raiz;
    }

    private Nodo maximo(Nodo nodo) {
        while (nodo.getDer() != null) {
            nodo = nodo.getDer();
        }
        return nodo;
    }

    //%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%
    public void inordenCiclo(Nodo nodo) {
        while (nodo != null) {
            if (nodo.getIzq() == null) {
                System.out.print(nodo.getDato() + " ");
                nodo = nodo.getDer();
            } else {
                Nodo predecesor = nodo.getIzq();
                while (predecesor.getDer() != null && predecesor.getDer() != nodo) {
                    predecesor = predecesor.getDer();
                }
                if (predecesor.getDer() == null) {
                    predecesor.setDer(nodo);
                    nodo = nodo.getIzq();
                } else {
                    predecesor.setDer(null);
                    System.out.print(nodo.getDato() + " ");
                    nodo = nodo.getDer();
                }
            }
        }
        System.out.println();
    }

    public void preordenCiclo(Nodo nodo) {
        while (nodo != null) {
            if (nodo.getIzq() == null) {
                System.out.print(nodo.getDato() + " ");
                nodo = nodo.getDer();
            } else {
                Nodo predecesor = nodo.getIzq();
                while (predecesor.getDer() != null && predecesor.getDer() != nodo) {
                    predecesor = predecesor.getDer();
                }
                if (predecesor.getDer() == null) {
                    System.out.print(nodo.getDato() + " ");
                    predecesor.setDer(nodo);
                    nodo = nodo.getIzq();
                } else {
                    predecesor.setDer(null);
                    nodo = nodo.getDer();
                }
            }
        }
        System.out.println();
    }

    public void posordenCiclo(Nodo nodo) {
        Nodo nodoDummy = new Nodo(0);
        nodoDummy.setIzq(nodo);
        Nodo actual = nodoDummy;
        Nodo predecesor;

        while (actual != null) {
            if (actual.getIzq() == null) {
                actual = actual.getDer();
            } else {
                predecesor = actual.getIzq();
                while (predecesor.getDer() != null && predecesor.getDer() != actual) {
                    predecesor = predecesor.getDer();
                }
                if (predecesor.getDer() == null) {
                    predecesor.setDer(actual);
                    actual = actual.getIzq();
                } else {
                    imprimirCaminoInvertido(actual.getIzq(), predecesor);
                    predecesor.setDer(null);
                    actual = actual.getDer();
                }
            }
        }
        System.out.println();
    }

    private void imprimirCaminoInvertido(Nodo desde, Nodo hasta) {
        invertirCamino(desde, hasta);
        Nodo nodo = hasta;
        while (true) {
            System.out.print(nodo.getDato() + " ");
            if (nodo == desde) {
                break;
            }
            nodo = nodo.getDer();
        }
        invertirCamino(hasta, desde);
    }

    private void invertirCamino(Nodo desde, Nodo hasta) {
        if (desde == hasta) {
            return;
        }
        Nodo x = desde, y = desde.getDer(), z;
        while (true) {
            z = y.getDer();
            y.setDer(x);
            x = y;
            y = z;
            if (x == hasta) {
                break;
            }
        }
    }

    //%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%
    public void inpila(Stack<Nodo> pila, Nodo elemento) {
        pila.push(elemento);
    }

    public void canpila(Stack<Nodo> pila) {
        pila.pop();
    }

    public Nodo verTope(Stack<Nodo> pila) {
        return pila.peek();
    }

    public void posordenIterativo(Nodo nodo) {
        Nodo p = nodo;
        Nodo ult = null;
        Nodo q = null;
        Stack<Nodo> pila = new Stack<>();

        do {
            if (p != null) {
                inpila(pila, new Nodo(p.getDato()));
                inpila(pila, p);
                p = p.getIzq();
            } else {
                q = verTope(pila);
                canpila(pila);
                if (q.getDer() != null && ult != q.getDer()) {
                    inpila(pila, p);
                    p = p.getDer();
                } else {
                    System.out.println(q);
                    ult = q;
                }
            }
        } while (!pila.isEmpty() && p != null);

    }
    
    //%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%
    
    public Nodo delete(Nodo root, int valor) {
        if (root == null) {
            return root;
        }

        if (valor < root.getDato()) {
            root.setIzq(delete(root.getIzq(), valor));
        } else if (valor > root.getDato()) {
            root.setDer(delete(root.getDer(), valor));
        } else {
            // Nodo con un solo hijo o sin hijos
            if (root.getIzq() == null) {
                return root.getDer();
            } else if (root.getDer() == null) {
                return root.getIzq();
            }

            // Nodo con dos hijos: obtener el sucesor en orden
            root.setDato(minValue(root.getDer()));

            // Eliminar el sucesor en orden
            root.setDer(delete(root.getDer(), root.getDato()));
        }

        // Actualizar altura y balance
        root.setFe(Math.max(alturaNodo(root.getIzq()), alturaNodo(root.getDer())) + 1);
        int equilibrio = factorEquilibrio(root);

        // Rebalancear el árbol
        // (código para realizar las rotaciones necesarias según el balance)
        
        return root;
    }
    

    public int minValue(Nodo node) {
        int minValue = node.getDato();
        while (node.getIzq() != null) {
            minValue = node.getIzq().getDato();
            node = node.getDer();
        }
        return minValue;
    }
    
    public Nodo eliminar(Nodo raiz, int valor) {
    // Caso base: nodo no encontrado
    if (raiz == null) {
        return raiz;
    }

    // Buscar el nodo a eliminar
    if (valor < raiz.getDato()) {
        raiz.setIzq(eliminar(raiz.getIzq(), valor));
    } else if (valor > raiz.getDato()) {
        raiz.setDer(eliminar(raiz.getDer(), valor));
    } else {
        // Nodo encontrado
        if (raiz.getIzq() == null || raiz.getDer() == null) {
            
            //La condición a evaluar (condición booleana) 
            //El valor si la condición es verdadera (valor verdadero)
            //El valor si la condición es falsa (valor falso)
            
            Nodo temp = (raiz.getIzq() != null) ? raiz.getIzq() : raiz.getDer(); //#1
            if (temp == null) { 
                raiz = null;
            } else {
                raiz = temp; 
            }
        } else {
            // Nodo con dos hijos: obtener sucesor
            Nodo temp = nodoMinimo(raiz.getDer()); //#2
            raiz.setDato(temp.getDato());
            raiz.setDer(eliminar(raiz.getDer(), temp.getDato()));
        }
    }

    // Si el árbol tenía solo un nodo
    if (raiz == null) {
        return raiz;
    }

    // Actualizar altura
    raiz.setFe(Math.max(alturaNodo(raiz.getIzq()), alturaNodo(raiz.getDer())) + 1);

    // Obtener factor de equilibrio
    int balance = factorEquilibrio(raiz);

    // Rotaciones según balance
    // Caso Izquierda - Izquierda
    if (balance > 1 && factorEquilibrio(raiz.getIzq()) >= 0) {
        System.out.println("Rotacion Derecha");
        return rotacionDerecha(raiz);
    }

    // Caso Izquierda - Derecha
    if (balance > 1 && factorEquilibrio(raiz.getIzq()) < 0) {
        System.out.println("Rotacion Doble Izquierda Derecha");
        raiz.setIzq(rotacionIzquierda(raiz.getIzq()));
        return rotacionDerecha(raiz);
    }

    // Caso Derecha - Derecha
    if (balance < -1 && factorEquilibrio(raiz.getDer()) <= 0) {
        System.out.println("Rotacion Izquierda");
        return rotacionIzquierda(raiz);
    }

    // Caso Derecha - Izquierda
    if (balance < -1 && factorEquilibrio(raiz.getDer()) > 0) {
        System.out.println("Rotacion Doble Derecha Izquierda");
        raiz.setDer(rotacionDerecha(raiz.getDer()));
        return rotacionIzquierda(raiz);
    }

    return raiz;
    }

    // Método auxiliar para obtener el nodo con menor valor
    private Nodo nodoMinimo(Nodo nodo) {
        Nodo actual = nodo;
        while (actual.getIzq() != null) {
            actual = actual.getIzq();
        }
        return actual;
    }

    // Método público para eliminar
    public void eliminar(int valor) {
        this.raiz = eliminar(this.raiz, valor);
    }
    
    public Nodo parcialRec(ArrayList<Integer> arbol, ArrayList<Integer> preorden){
        if (arbol.size() == 1) {
            return new Nodo((int) arbol.get(0));
        }
        int root = -1;
        int pos = -1;
        ArrayList<Integer> left = new ArrayList<>();
        ArrayList<Integer> right = new ArrayList<>();
        for (int i = 0; i < preorden.size(); i++) {
            for (int j = 0; j < arbol.size(); j++) {
                if (preorden.get(i) == arbol.get(j)) {
                    root = (int) arbol.get(j);
                    System.out.println("this is the root" + root);
                    pos = j;
                    i = preorden.size();
                    j = arbol.size();
                }
            }
        }
        Nodo node = new Nodo(root);
        
        for (int i = 0; i < pos; i++) {
            left.add(arbol.get(i));
        }
        if (arbol.size() - pos > 1){
            for (int i = pos+1; i < arbol.size(); i++) {
                right.add(arbol.get(i));
            }
        }
        
        if (left.size()>0) {
            node.setIzq(parcialRec(left,preorden));
        }
        if (right.size()>0) {
            node.setDer(parcialRec(right,preorden));
        }
        
        return node;
        
    }
    
    
}
