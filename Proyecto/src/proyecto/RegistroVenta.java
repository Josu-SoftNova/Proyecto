package proyecto;

import java.util.Scanner;

public class RegistroVenta {
    private int idRe;
    private String fecharecibida,observacion;

    public RegistroVenta(int idRe, String fecharecibida, String observacion) {
        this.idRe = idRe;
        this.fecharecibida = fecharecibida;
        this.observacion = observacion;
    }
    public RegistroVenta() {
        Scanner rv=new Scanner(System.in);
        System.out.println("Id de la venta del producto");
        this.idRe = rv.nextInt();
        System.out.println(" fecha de la venta de producto");
        this.fecharecibida = rv.next();
        System.out.println("solo responda s/n");
        this.observacion = rv.next();
    }

    public int getIdRe() {
        return idRe;
    }

    public void setIdRe(int idRe) {
        this.idRe = idRe;
    }

    public String getFecharecibida() {
        return fecharecibida;
    }

    public void setFecharecibida(String fecharecibida) {
        this.fecharecibida = fecharecibida;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }
    public void mostrar()
    {
        System.out.println(idRe+" "+fecharecibida+" "+observacion);
    }
    
}
