package proyecto;

import java.util.Scanner;

public class Persona {
    private String nombre,apellidoP,apellidoM;

    public Persona(String nombre, String apellidoP, String apellidoM) {
        this.nombre = nombre;
        this.apellidoP = apellidoP;
        this.apellidoM = apellidoM;
    }
    public Persona() {
        Scanner p=new Scanner(System.in);
        System.out.println("escriba nombre");
        this.nombre = p.next();
        System.out.println("escriba apellido paterno");
        this.apellidoP = p.next();
        System.out.println("escriba apellido materno");
        this.apellidoM = p.next();
    }
    

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidoP() {
        return apellidoP;
    }

    public void setApellidoP(String apellidoP) {
        this.apellidoP = apellidoP;
    }

    public String getApellidoM() {
        return apellidoM;
    }

    public void setApellidoM(String apellidoM) {
        this.apellidoM = apellidoM;
    }
    public void mostrar()
    {
        System.out.println(nombre+" "+apellidoP+" "+apellidoM);
        
    }
}
