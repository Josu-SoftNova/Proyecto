package proyecto;
import java.util.Scanner;

public class Facultad {
   private String nombreF, decano;
   private Carrera c;

    public Facultad(String nombreF, String decano, Carrera c) {
        this.nombreF = nombreF;
        this.decano = decano;
        this.c = c;
    }
    public Facultad() {
        Scanner z=new Scanner(System.in);
        System.out.println("Escribe el nombre de la facultad");
        this.nombreF = z.nextLine();
        System.out.println("Escriva el nombre del decano");
        this.decano =z.nextLine();
        System.out.println("Carrera");
        this.c = new Carrera();
    }

    public String getNombreF() {
        return nombreF;
    }

    public void setNombreF(String nombreF) {
        this.nombreF = nombreF;
    }

    public String getDecano() {
        return decano;
    }

    public void setDecano(String decano) {
        this.decano = decano;
    }

    public Carrera getC() {
        return c;
    }

    public void setC(Carrera c) {
        this.c = c;
    }
    public void mosrar()
    {
        System.out.println(nombreF+" "+decano);
        if (c != null) {
            c.mostrar();
        }
    }
}
