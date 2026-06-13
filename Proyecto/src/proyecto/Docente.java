package proyecto;

import java.util.Scanner;

public class Docente extends Persona {
   private int item;
   private String titulo;

    public Docente(String nombre, String apellidoP, String apellidoM, int it,String ti) {
        super(nombre, apellidoP, apellidoM);
        this.item=it;
        this.titulo=ti;
    }
    public Docente() {
        super();
        Scanner d=new Scanner(System.in);
        System.out.println("item");
        this.item=d.nextInt();
        System.out.println("titulo");
        this.titulo=d.nextLine();
    }

    public int getItem() {
        return item;
    }

    public void setItem(int item) {
        this.item = item;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public void mostrar()
    {
        super.mostrar();
        System.out.println(item+" "+titulo);
    }
   
   
}
