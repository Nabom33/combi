public class ParadaAireLibre {
    private Nodo inicio, fin;

    public ParadaAireLibre() {
        inicio = fin = null;
    }

    public boolean esVacia() {
        if (inicio == null)
            return true;
        else return false;
    }

    public void insertaInicio(Nodo n) {
        if (esVacia()) {
            inicio = fin = n;
        } else {
            n.setSig(inicio);
            inicio = n;
        }
    }


    public Nodo eliminaInicio() {
        Nodo tem = inicio;
        if (inicio == fin) {
            inicio = fin = null;
        } else {
            inicio = tem.getSig();
            tem.setSig(null);
        }
        return tem;
    }

    public Nodo eliminaFin() {
        Nodo tem = fin;
        if (!esVacia()) {
            if (inicio == fin) {
                inicio = fin = null;
            } else {
                fin = inicio;
                while (fin.getSig() != tem) {
                    fin = fin.getSig();
                }
                fin.setSig(null);
            }
        }
        return tem;
    }
    public String toString() {
        String salida = "Unidades de Transporte Publico\n Parada Aire Libre\n";
        Nodo tem = inicio;
        Transporte t = null;
        while (tem != null) {
            t = (Transporte) tem.getDato();
            salida += t.toString()+"\n";
            tem = tem.getSig();
        }
        return salida;
    }

    public double totalPasajeros (){
        double suma = 0;
        double repeticion = 0;
        Nodo tem = inicio;
        Transporte p = null;
        while (tem != null) {
            p = (Transporte) tem.getDato();
            suma += p.getPasajeros();
            repeticion++;
            tem = tem.getSig();
        }
        return suma ;

    }



}
