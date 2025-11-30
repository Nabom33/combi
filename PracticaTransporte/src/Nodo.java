public class Nodo {
    private Object dato;
    private Nodo sig;
    public Nodo(){} //Constructor vacio
    public Nodo (Object d){ //Constructor 1er Parametro
        this.dato=d;
        this.sig=null;
    }
    public Nodo (Object d, Nodo s){
        this.dato=d;
        this.sig=s;
    }

    public void setDato(Object dato) {
        this.dato = dato;
    }

    public void setSig(Nodo sig) {
        this.sig = sig;
    }

    public Object getDato() {
        return dato;
    }

    public Nodo getSig() {
        return sig;
    }
    public String toString(){
        String cad=null;
        cad="CampoDato= "+this.getDato()+" | CampoSig= "+this.getSig();
        return  cad;
    }
}
