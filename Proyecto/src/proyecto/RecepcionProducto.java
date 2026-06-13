package proyecto;

import java.util.Scanner;

public class RecepcionProducto {
    private int idRe,cantidadRecibida;
    private String fechaRecepcion,observacion;
    
    public RecepcionProducto(int idRe, int cantidadRecibida, String fechaRecepcion, String observacion) {
        this.idRe = idRe;
        this.cantidadRecibida = cantidadRecibida;
        this.fechaRecepcion = fechaRecepcion;
        this.observacion = observacion;
        
    }
    public RecepcionProducto() {
        Scanner pe=new Scanner(System.in);
        System.out.println("id Recepcion producto");
        this.idRe = pe.nextInt();
        System.out.println("cantidad recivida");
        this.cantidadRecibida = pe.nextInt();
        System.out.println("fecha");
        this.fechaRecepcion = pe.next();
        System.out.println(" observaciones responda un s/n");
        this.observacion = pe.next();
        
    }
    
    
    public int getIdRe() {
        return idRe;
    }

    public void setIdRe(int idRe) {
        this.idRe = idRe;
    }

    public int getCantidadRecibida() {
        return cantidadRecibida;
    }

    public void setCantidadRecibida(int cantidadRecibida) {
        this.cantidadRecibida = cantidadRecibida;
    }

    public String getFechaRecepcion() {
        return fechaRecepcion;
    }

    public void setFechaRecepcion(String fechaRecepcion) {
        this.fechaRecepcion = fechaRecepcion;
    }

    public String getObservacion() {
        return observacion;
    }
    public void mostrar()
    {
        System.out.println(idRe+" "+cantidadRecibida+" "+fechaRecepcion+" "+observacion);
    }
    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }
    public  void validaringreso(int v)
    {
        if (v==cantidadRecibida) 
        {
            System.out.println("si esta completo");
        }
    }
    public void actualizarP(int p)
    {
        p=p+cantidadRecibida;
    }
   
}
