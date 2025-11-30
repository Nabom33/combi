
public class Nodoss {

    public static void main(String[] args) {

        Nodo nodo1 = new Nodo();
        System.out.println(nodo1.toString());

        Transporte chombi = new Transporte();
        System.out.println(chombi.toString());

        Nodo nodo2 = new Nodo(nodo1);
        System.out.println(nodo2.toString());

        Transporte per2 = new Transporte();
        Nodo nodo3 = new Nodo(per2);
        System.out.println(nodo3.toString());

        Transporte per3 = new Transporte();
        Nodo nodo4 = new Nodo(per3);
        System.out.println(nodo4.toString());
    }
}

