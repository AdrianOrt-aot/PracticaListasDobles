package ListasDobles;

public class ListaDoble {
    private int tamano;
    private NodoDoble cabeza;
    private NodoDoble cola;

    public ListaDoble() {
        tamano = 0;
        cabeza = null;
        cola = null;
    }

    public boolean estaVacia() {
        if(cabeza==null && cola==null)
            return true;
        else
            return false;
    }

    public int getTamano() {
        return tamano;
    }

    public boolean buscar(int valor) {
        NodoDoble actual = cabeza;
        while (actual != null) {
            if (actual.getDato() == valor) 
                return true;
            
            actual = actual.getSiguiente();
        }
        return false;
    }

    public void actualizar(int pos, int dato){
        NodoDoble referencia = cabeza;
        referencia.setDato(dato);
    }

    public void insertarAlInicio(int valor){
        NodoDoble nuevoNodo = new NodoDoble(valor);
        if (estaVacia()) {
            cola = nuevoNodo;
        } else {
            nuevoNodo.setSiguiente(cabeza);
            cabeza.setAnterior(nuevoNodo);
            
        }

        cabeza=nuevoNodo;
        tamano++;
    }

    public void insertarAlFinal(int valor){
        NodoDoble nuevoNodo = new NodoDoble(valor);

        if(estaVacia())
            insertarAlInicio(valor);
        else{
            cola.setSiguiente(nuevoNodo);
            nuevoNodo.setAnterior(cola);
        }

        cola=nuevoNodo;
        tamano++;
    }

    public boolean eliminarAlInicio(){
        if(estaVacia())
            throw new IllegalStateException("La lista esta vacia");
        
        //Agregue esta estructura con base en lo nuevo que hice
        if(tamano==1){
            cabeza=null;
            cola=null;
            tamano--;
            return true;
        }

        cabeza=cabeza.getSiguiente();
        cabeza.getAnterior().setSiguiente(null);
        cabeza.setAnterior(null);

        tamano--;

        return true;
    }


    //Metodos nuevos


    //Metodo para eliminar al final
    public boolean eliminarAlFinal(){
        //Se verifica que la lista no este vacia
        if(estaVacia())
            throw new IllegalStateException("La lista esta vacia");

        //Se realiza esta eliminacion en caso de que solo exista un dato
        if(tamano==1){
            cabeza=null;
            cola=null;
            tamano--;
            return true;
        }

        //Se mueve la anterior cola
        cola=cola.getAnterior();
        //Se eliminan las conexiones de la anterior cola
        cola.getSiguiente().setAnterior(null);
        cola.setSiguiente(null);

        tamano--;

        return true;
    }

    //Metodo para insertar en la posicion deseada
    public void insertarEnPosicion(int pos, int dato){
        //Se valida que la posicion no sea menor a 0 ni mayor a tamano+1 (la ultima es para que no se exceda de insertar al final)
        if(pos<=0 || pos>tamano+1)
            throw new IllegalStateException("No existe esa posicion en la lista");

        //Se valida para ver si se puede insertar al inicio
        if(pos==1){
            insertarAlInicio(dato);
            return;
        }

        //Se valida para ver si se puede insertar al final
        if(pos==tamano+1){
            insertarAlFinal(dato);
            return;
        }

        NodoDoble aux=cabeza;
        NodoDoble nuevo=new NodoDoble(dato);

        //Se realiza la busqueda de la posicion
        for(int i=1; i<pos; i++){
            aux=aux.getSiguiente();
        }

        //Se enlaza primero el nuevo nodo con sus nodos vecinos
        nuevo.setSiguiente(aux);
        nuevo.setAnterior(aux.getAnterior());
        //Se enlazan los nodos vecinos al nuevo nodo
        aux.setAnterior(nuevo);
        nuevo.getAnterior().setSiguiente(nuevo);

        tamano++;
    }

    //Metodo para eliminar en posicion
    public void eliminarEnPosicion(int pos){
        //Se valida que la posicion no sea menor a 0 ni mayor a tamano
        if(pos<=0 || pos>tamano)
            throw new IllegalStateException("No existe esa posicion en la lista");

        //Se valida para ver si se puede eliminar al inicio
        if(pos==1){
            eliminarAlInicio();
            return;
        }

        //Se valida para ver si se puede eliminar al final
        if(pos==tamano){
            eliminarAlFinal();
            return;
        }

        NodoDoble aux=cabeza;

        //Se realiza la busqueda de la posicion
        for(int i=1; i<pos; i++){
            aux=aux.getSiguiente();
        }

        //Se eliminan las conexion de los nodos vecinos hacia aux
        aux.getAnterior().setSiguiente(aux.getSiguiente());
        aux.getSiguiente().setAnterior(aux.getAnterior());
        //Se eliminan las conexiones de aux a sus nodos vecinos
        aux.setSiguiente(null);
        aux.setAnterior(null);

        tamano--;
    }

    //Metodo para eliminar por valor
    public boolean eliminarPorValor(int dato){
        if(estaVacia())
            return false;

        if(cabeza.getDato()==dato){
            eliminarAlInicio();
            return true;
        }

        if(cola.getDato()==dato){
            eliminarAlFinal();
            return true;
        }

        NodoDoble aux=cabeza;

        //Se hace que que los vecinos se conencten entre si y se elimine el nodo que contiene el dato
        while(aux.getSiguiente()!=null){
            if(aux.getSiguiente().getDato()==dato){
                aux.getSiguiente().getSiguiente().setAnterior(aux);
                aux.setSiguiente(aux.getSiguiente().getSiguiente());
                tamano--;
                return true;
            }
            aux=aux.getSiguiente();
        }

        return false;
    }

    //Metodo para insertar de manera ordenada
    public void insertarOrdenado(int dato) {
        NodoDoble nuevo = new NodoDoble(dato);

        //Si la lista esta vacia el nodo insertado se convierta en la cabeza
        if(estaVacia()){
            cabeza=nuevo;
            cola=nuevo;
            
            cabeza.setSiguiente(null);
            cola.setAnterior(null);
            tamano++;
            return;
        }

        //Si el dato es menor que el de la cabeza, se inserta al inicio
        if(dato<cabeza.getDato()) {
            insertarAlInicio(dato);
        }
        //Si el dato es mayor que el de la cabeza, se busca la posicion correcta para insertarlo
        else{
            NodoDoble aux=cabeza;
            //Se declara el ciclo de esta manera para determinar donde se inserta el nuevo nodo
            //Si el dato es menor al siguiente nodo, el nuevo se inserta antes de ese
            //Si el ciclo termina por la primer instruccion, el nuevo nodo se inserta al final de la lista
            while(aux.getSiguiente()!=null && dato>aux.getSiguiente().getDato()){
               aux=aux.getSiguiente();
            }

            if(aux.getSiguiente()==null){
                insertarAlFinal(dato);
                return;
            }

            //Se inserta el nuevo nodo 
            nuevo.setSiguiente(aux.getSiguiente());
            nuevo.setAnterior(aux);
            nuevo.getSiguiente().setAnterior(nuevo);
            aux.setSiguiente(nuevo);            

            tamano++;
        }
    }

    //Metodo para imprimir la lista hacia adelante
    public void imprimirAdelante() {
        if(estaVacia())
            throw new IllegalStateException("La lista esta vacia");

        NodoDoble aux=cabeza;

        while(aux!=null){
            System.out.print(aux.getDato()+" ");
            aux=aux.getSiguiente();
        }
        System.out.println();
    }

    //Metodo para imprimir la lista hacia atras
    public void imprimirAtras() {
        if(estaVacia())
            throw new IllegalStateException("La lista esta vacia");

        NodoDoble aux=cola;

        while(aux!=null){
            System.out.print(aux.getDato()+" ");
            aux=aux.getAnterior();
        }
        System.out.println();
    }
}
