package proyecto;

import java.util.Scanner;

public class VentaProducto {
    private int IdV,cantidad;
    private double precioUnitario;

    public VentaProducto(int IdV, int cantidad, double precioUnitario) {
        this.IdV = IdV;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }
    public VentaProducto() {
        Scanner vp=new Scanner(System.in);
        System.out.println("id del producto");
        this.IdV = vp.nextInt();
        System.out.println("cantidad");
        this.cantidad = vp.nextInt();
        System.out.println("precio");
        this.precioUnitario = vp.nextDouble();
    }

    public int getIdV() {
        return IdV;
    }

    public void setIdV(int IdV) {
        this.IdV = IdV;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }
    public void mostrar()
    {
        System.out.println(IdV+" "+cantidad+" "+ precioUnitario);
    }
    
    public void totalVenta()
    {
        double t=0;
        t=cantidad*precioUnitario;
        System.out.println("Precio Total "+t);
    }
}
