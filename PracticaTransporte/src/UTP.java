import javax.swing.*;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class UTP {
    public static void main(String[] args) {
        byte menu = 0;
        ParadaAireLibre paradaAireLibre = new ParadaAireLibre();
        do {
            menu = Byte.parseByte(JOptionPane.showInputDialog("1.Agregar Unidad\n 2.Eliminar Unidad\n 3.Ver Fila de Unidades\n 4.Total de asiientos disponibles\n 5.Salir"));
            switch (menu) {
                case 1:
                    Nodo nodo1 = new Nodo(chombi());
                    paradaAireLibre.insertaInicio(nodo1);
                    break;
                case 2:
                    Nodo nodo2 = new Nodo();
                    paradaAireLibre.eliminaFin();
                    break;
                case 3:
                    JOptionPane.showMessageDialog(null, paradaAireLibre.toString());
                    break;
                case 4:
                    JOptionPane.showMessageDialog(null,"Asientos disponibles\n"+paradaAireLibre.totalPasajeros());
                    break;
            }
        }while (menu  !=5);
    }
    public static Transporte chombi(){
        int unidad = Integer.parseInt(JOptionPane.showInputDialog("Numero de la unidad: "));
        int pasajeros = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la capacidad de pasajeros: "));
        float cilindros = Float.parseFloat(JOptionPane.showInputDialog("¿Cuantos cilindros tiene la unidad de transporte?"));
        Transporte t = new Transporte(unidad,pasajeros,cilindros);
        return t;
    }


}