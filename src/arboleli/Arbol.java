/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arboleli;

/**
 *
 * @author monsy
 */
public class Arbol {
  //contador para niveles 
      int cont=0,c ;
    
      //nodo inicial 
    Nodo inicial;
    //constructor 
    public Arbol(){
    this.inicial=null;
    }
    // mertodo de inserción 
    public void insertar(int valor){
        //si no esta nulo
    if(this.inicial==null){
    this.inicial=new Nodo(valor);
    }else{
        //si no aplica el metodo de ir a la derecha o izquierda 
    this.inicial.insertar(valor);
    }
    }
    //orden para raiz, izquerda derecha 
  public void pre_orden(){
      //esto sirve para seguir el metodo desiganndo al nodo en el que se va como inicial.
    //se designa a tar como el nodo inicial raiz 
  this.tar(this.inicial);
  }
  public void tar(Nodo nodo){
      //tar adquiere el valor del nodo que se esta recorriendo  
  if(nodo==null){
      //arbol vacio 
  return;
  }else{
      //primero nodo raiz 
 System.out.print(nodo.obtenervalor()+",");
      //segundo nodo izquierdo 
  tar(nodo.getnodoizquierdo());
  //tercero nodo derecho
  tar(nodo.getnododerecho());
  }
  }
  //recorrido de izquireda, raiz y derecho 
    public void in_orden(){
  this.top(this.inicial);
  }
  public void top(Nodo nodo){
  if(nodo==null){
  return;
  }else{
      //primero izquierdo
  top(nodo.getnodoizquierdo());
  //segundo raiz 
  System.out.print(nodo.obtenervalor()+",");
  //tercero nodo derecho 
  top(nodo.getnododerecho());
  }
 
  }
  //recorrido izquierda, derecha y raíz.
  public void post_orden(){
  this.rec(this.inicial);
  }
  public void rec(Nodo nodo){
  if(nodo==null){
      //si esta nulo solo lo retorna 
  return;
  }else{
      //primero nodo izquierdo 
  rec(nodo.getnodoizquierdo());
  //segundo nodo derecho
  rec(nodo.getnododerecho());
  //por ultimo la raiz 
  System.out.print(nodo.obtenervalor()+",");
  }
      System.out.print("");
  }
  
  public void eliminar(int valor){
  //el valor que se indique se aplica a un nuevo nodo llamado eliminado que aplica los metodos 
  //metodo que indica como inicio el indicado 
  inicial=eliminado(inicial, valor);
  }
  
  public Nodo eliminado(Nodo aux, int valor){
  if (aux==null){
      //si no hay nada entonces el arbol esta nulo 
  return null;
  }
  // si el valor es menor al auxiliar se agarra el dato para liminarlo 
  if(valor<aux.valor){
      //aqui se jala el dato a una variable extra
  aux.lanzarizquierda(eliminado(aux.getnodoizquierdo(),valor));
  //si el valor es mayor que es el que sigue se lanza el derecho por ser mayor 
  // y se asigan la recursividad a la auxiliar de variable 
  }else if(valor>aux.valor){
  aux.lanzaderecho(eliminado(aux.getnododerecho(),valor));
  } else{
 //si no hay nodo izquierdo se recorre el derecho
  if(aux.getnodoizquierdo()==null){
  return aux.getnododerecho();
  //si no hay nodo derecho se recorre el izquierdo 
  }else if(aux.getnododerecho()==null){
  return aux.getnodoizquierdo();
  }
  //caso de que haya más sucesores 
  //se recorre el derecho por que el izquierdo es menor 
  //para que se mantenag el orden 
  aux.valor=sucesor(aux.getnododerecho());
  //borrar el nodo identificado como el sucesor 
  aux.lanzaderecho(eliminado(aux.getnododerecho(),aux.valor));
  }
  
 //retorna valor eliminado 
  return aux;
  }
 
 public int sucesor(Nodo predecesor){
 int derecha=predecesor.valor;
 //recorre hasta que se quede nulo
while(predecesor.getnodoizquierdo()!=null){
    //recorre con recursividda 
derecha=predecesor.getnodoizquierdo().valor;
predecesor=predecesor.getnodoizquierdo();
return derecha;
}
      return derecha;   
 }
 
 public void conteo(){
     System.out.println("EL NÚMERO TOTAL DE NODOS DEL ARBOL: "+rep(inicial));
  }
 public int gur=0;
  public int rep(Nodo nodo){
  if(nodo==null){
      //si esta nulo solo lo retorna 
  return 0;
  }else{
      gur++;
      //primero nodo izquierdo 
  rep(nodo.getnodoizquierdo());
  //segundo nodo derecho
  rep(nodo.getnododerecho());
  //por ultimo la raiz 
  }
  return gur;
  }
}
