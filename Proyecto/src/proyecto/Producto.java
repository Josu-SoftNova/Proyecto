package proyecto;

import java.util.Scanner;

public class Producto {
   private String nombreP,tipo; 
   private double precio;
   private int unidad;
   private UnidadProductiva up;

    public Producto(String nombreP, String tipo, double precio, int unidad,UnidadProductiva up) {
        this.nombreP = nombreP;
        this.tipo = tipo;
        this.precio = precio;
        this.unidad = unidad;
        this.up = up;
        /*new UnidadProductiva(1213,"Calacoto_Investiga","calacoto");*/
        
        
    }
    public Producto(UnidadProductiva up) {
        this.up = up; // Se asocia la unidad productiva externa
        
        Scanner p = new Scanner(System.in);
        
        System.out.println("Escribe el nombre del producto:");
        this.nombreP = p.nextLine();
        
        System.out.println("Escribe el tipo de producto:");
        this.tipo = p.nextLine();
        
        System.out.println("Escribe el precio del producto:");
        this.precio = p.nextDouble();
        
        System.out.println("Escribe la unidad/cantidad del producto:");
        this.unidad = p.nextInt();
    }

    public String getNombreP() {
        return nombreP;
    }

    public void setNombreP(String nombreP) {
        this.nombreP = nombreP;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getUnidad() {
        return unidad;
    }

    public void setUnidad(int unidad) {
        this.unidad = unidad;
    }

    public UnidadProductiva getUp() {
        return up;
    }

    public void setUp(UnidadProductiva up) {
        this.up = up;
    }
    public void mostrar() {
        Scanner t = new Scanner(System.in);
        System.out.println("---- datos de producto ----");
        System.out.println(nombreP + " " + tipo + " " + precio + " " + unidad);
        
        System.out.println("---- Unidad Productiva Asociada ----");
        if (up != null) {
            System.out.println( + up.getIdUnidadP() + " | Nombre UP: " + up.getNombreU() + " | Ubicación: " + up.getUbicacion());
            System.out.println("¿Desea ver los estudiantes asignados a esta unidad? (s/n):");
            String respuesta = t.nextLine().trim().toLowerCase();
            
            if (respuesta.equals("s")) {
                up.mostrar();
            } else {
                System.out.println("Visualización de estudiantes cancelada.");
            }
        } else {
            System.out.println("Este producto no tiene una Unidad Productiva");
        }
    }
}
   
