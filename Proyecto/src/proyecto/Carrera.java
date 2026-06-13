package proyecto;
import java.util.Scanner;
public class Carrera {
   private String nombreC;

    public Carrera(String nombreC) {
        this.nombreC = nombreC;
    }
    public Carrera()
    {
        Scanner c=new Scanner(System.in);
        nombreC=c.nextLine();
    }
    public String getNombreC() {
        return nombreC;
    }

    public void setNombreC(String nombreC) {
        this.nombreC = nombreC;
    }
    
    public void mostrar()
    {
        System.out.println(nombreC);
    }
}
