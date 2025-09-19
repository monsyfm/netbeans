/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arboleli;

/**
 *
 * @author monsy
 */
public class Nodo {
       //variables y nodos de enlace 
   public int valor;
   private Nodo nodoizquierdo;
    private Nodo nododerecho;
    //constructor 
public Nodo(int valor){
this.valor=valor;
this.nodoizquierdo=null;
this.nododerecho=null;
}
 
//obtenci´+opn de dato get 
public int obtenervalor(){
    return valor;
}
//para mostrar datos set 
public void lanzarizquierda(Nodo izquierda){
this.nodoizquierdo=izquierda;
}
public void lanzaderecho(Nodo derecho){
this.nododerecho=derecho;
}
//obtiene el enlace con el nodo izquierdo
public Nodo getnodoizquierdo(){
return nodoizquierdo;
}
//obtiene el enlace con el nodo izquierdo
public Nodo getnododerecho(){
return nododerecho;
}
// inserción de datos con comparativos.
public void insertar(int _valor){
    //si el valor es mayor entonces 
if(_valor<this.valor){
//insertar del lado izquierdo
//si elvalor es menor 
 if(this.nodoizquierdo==null){
     //a nodo izquierdo
    this.nodoizquierdo = new Nodo(_valor);
   }else{
     //inserta el valor con metodo de insertar al inicio 
 this.nodoizquierdo.insertar(_valor);
 }
 
 }else{
       //insertar derecho
         if(this.nododerecho==null){
         this.nododerecho = new Nodo(_valor); 
         }else{
         this.nododerecho.insertar(_valor);
         
}
         
}
}   
}
