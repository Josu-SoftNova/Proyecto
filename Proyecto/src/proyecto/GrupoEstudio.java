package proyecto;

import java.util.Scanner;

public class GrupoEstudio {
    private String nombreGe;
    private int nroEstudiantes;
    private Estudiante e[]=new Estudiante[10];
    private Facultad f;
    private Docente d;

    public GrupoEstudio(String nombreGe, int nrE,Facultad f) {
        this.nombreGe = nombreGe;
        this.nroEstudiantes=nrE;
        
        for (int i = 0; i < 10; i++) {
            e[i] = new Estudiante("","", "", 0 , "");
        }
        e[0]= new Estudiante("Pepito","Sanchez","Murillo",1234,"quinto");
        e[1]= new Estudiante("Marta","Meldi","Fedit",1234,"cuarto");
        e[2]= new Estudiante("Isac","Mendosa","Felipe",1234,"septimo");
        e[3]= new Estudiante("Marcelo","Sabedra","Murino",1234,"sexto");

        
        d=new Docente("Juan ","Bautista","Sabedra",121,"Ing.Agronomo");
        this.f=f;/*new Facultad("Ciencias Agronomicas","Roberto",new Carrera("Agronomia"));*/

    }
    public GrupoEstudio() {
        Scanner g=new Scanner(System.in);
        System.out.println("nombre de grupo de estudio");
        this.nombreGe = g.next();
        System.out.println("escriva numero de estudiantes del grupo");
        this.nroEstudiantes=g.nextInt();
        for (int i = 0; i < 10; i++) {
            e[i] = new Estudiante("","", "", 0 , "");
        }
        
        for (int i = 0; i < nroEstudiantes; i++) {
            int p=i+1;
            System.out.println("Estudiante"+p);
            this.e[i] = new Estudiante();
        }
        System.out.println(" datos docente");
        this.d = new Docente();
        System.out.println(" datos facultad");
        this.f = new Facultad();
    }
    public GrupoEstudio(Facultad f, Docente d) {
        this.f = f;
        this.d = d;
        Scanner g = new Scanner(System.in);
        System.out.println("Nombre del grupo de estudio:");
        this.nombreGe = g.nextLine(); 
        System.out.println("Escriba número de estudiantes del grupo (máx 10):");
        this.nroEstudiantes = g.nextInt();
        for (int i = 0; i < 10; i++) {
            e[i] = new Estudiante("", "", "", 0 , "");
        }
        for (int i = 0; i < nroEstudiantes; i++) {
            int p = i + 1;
            System.out.println("--- Estudiante " + p );
            this.e[i] = new Estudiante(); 
        }
    }

    public String getNombreGe() {
        return nombreGe;
    }

    public void setNombreGe(String nombreGe) {
        this.nombreGe = nombreGe;
    }

    public int getNroEstudiantes() {
        return nroEstudiantes;
    }

    public void setNroEstudiantes(int nroEstudiantes) {
        this.nroEstudiantes = nroEstudiantes;
    }

    public Estudiante[] getE() {
        return e;
    }

    public void setE(Estudiante[] e) {
        this.e = e;
    }

    public Docente getD() {
        return d;
    }

    public void setD(Docente d) {
        this.d = d;
    }
    public void mostrar()
    {
        System.out.println("---- Datos del grupo ----");
        System.out.println("Grupo: " + nombreGe + " | Cantidad Estudiantes: " + nroEstudiantes);
        
        System.out.println("\n---- Datos de licenciado a cargo ----");
        if (d != null) {
            d.mostrar();
        }
        
        System.out.println("\n---- Facultad y carrera del grupo de estudio ----");
        if (f != null) {
            f.mosrar(); // Llama al método mosrar() de tu clase Facultad
        }
        
        System.out.println("\n---- Estudiantes inscritos ----");
        for (int i = 0; i < nroEstudiantes; i++) {
            if (e[i] != null) {
                e[i].mostrar();
            }
        }
    }
}
