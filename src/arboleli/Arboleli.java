/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package arboleli;

/**
 *
 * @author monsy
 */
public class Arboleli {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         System.out.println("RECORRIDOS DE ARBOL");
          Arbol arbol=new Arbol();
        arbol.insertar(89);
        arbol.insertar(45);
        arbol.insertar(56);
        arbol.insertar(42);
        arbol.insertar(37);
        arbol.insertar(66);
        arbol.insertar(98);
        arbol.insertar(90);
        arbol.insertar(103);
        arbol.insertar(70);
        arbol.insertar(93);
        System.out.println("");
        System.out.println("RECORRIDO PRE-ORDEN");
        arbol.pre_orden();
        System.out.println("");
        System.out.println("");
         System.out.println("RECORRIDO IN-ORDEN");
        arbol.in_orden();
        System.out.println("");
        System.out.println("");
        System.out.println("RECORRIDO POST-ORDEN");
        arbol.post_orden();
        System.out.println("");
        System.out.println("");
        arbol.conteo();
        
        System.out.println("");
        System.out.println("ELIMINACIÓN DE NODOS");
        
        arbol.eliminar(42);
        arbol.eliminar(103);
        arbol.eliminar(70);
        arbol.eliminar(93);
        
          System.out.println("");
        System.out.println("RECORRIDO PRE-ORDEN");
        arbol.pre_orden();
        System.out.println("");
        System.out.println("");
         System.out.println("RECORRIDO IN-ORDEN");
        arbol.in_orden();
        System.out.println("");
        System.out.println("");
        System.out.println("RECORRIDO POST-ORDEN");
        arbol.post_orden();
        System.out.println("");
    }
    
}
