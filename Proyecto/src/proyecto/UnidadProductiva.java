package proyecto;

import java.util.Scanner;

public class UnidadProductiva {
    private int IdUnidadP;
    private String nombreU,ubicacion;
    private GrupoEstudio gep;

    public UnidadProductiva(int IdUnidadP, String nombreU, String ubicacion,GrupoEstudio get) {
        this.IdUnidadP = IdUnidadP;
        this.nombreU = nombreU;
        this.ubicacion = ubicacion;
        this.gep=gep;
        /*GrupoEstudio("los agropecu",4,new Facultad("Ciencias Agronomicas","Roberto",new Carrera("Agronomia")));*/
    }
    public UnidadProductiva(GrupoEstudio gep) {
        this.gep = gep; 
        
        Scanner u = new Scanner(System.in);
        
        System.out.println("ID de Unidad Productiva:");
        this.IdUnidadP = u.nextInt();
        u.nextLine(); 
        
        System.out.println("Nombre Unidad Productiva:");
        this.nombreU = u.nextLine();
        
        System.out.println("Ubicación de Unidad Productiva:");
        this.ubicacion = u.nextLine();
    }
    public int getIdUnidadP() {
        return IdUnidadP;
    }

    public void setIdUnidadP(int IdUnidadP) {
        this.IdUnidadP = IdUnidadP;
    }

    public String getNombreU() {
        return nombreU;
    }

    public void setNombreU(String nombreU) {
        this.nombreU = nombreU;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public GrupoEstudio getGep() {
        return gep;
    }

    public void setGep(GrupoEstudio gep) {
        this.gep = gep;
    }
    public void mostrar() {
        System.out.println("---- DATOS DE LA UNIDAD PRODUCTIVA ----");
        System.out.println(IdUnidadP + " " + nombreU + " " + ubicacion);
        
        System.out.println("\n---- Grupo de Estudio Asignado a la UP ----");
        if (gep != null) {
            gep.mostrar();
        } else {
            System.out.println("Sin grupo asignado actualmente.");
        }
    }
}
