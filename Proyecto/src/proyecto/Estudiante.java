package proyecto;

import java.util.Scanner;

public class Estudiante extends Persona{
   private int regUniv;
   private String semestre;

    public Estudiante(String nombre, String apellidoP, String apellidoM, int re , String se) {
        super(nombre, apellidoP, apellidoM);
        this.regUniv=re;
        this.semestre=se;
    }
    public Estudiante() {
        super();
        Scanner e=new Scanner(System.in);
        System.out.println(" registro universitario");
        this.regUniv=e.nextInt();
        System.out.println("semestre");
        this.semestre=e.next();
    }

    public int getRegUniv() {
        return regUniv;
    }

    public void setRegUniv(int regUniv) {
        this.regUniv = regUniv;
    }

    public String getSemestre() {
        return semestre;
    }

    public void setSemestre(String semestre) {
        this.semestre = semestre;
    }
   public void mostrar()
   {
       super.mostrar();
       System.out.println(regUniv+" "+semestre);
   }
   
}
