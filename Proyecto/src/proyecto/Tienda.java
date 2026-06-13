package proyecto;
public class Tienda {
    private String nombreTienda,ubicacion;
    private int nroPoductos,nroVentasP,nroRecepcionP,nroRegistroP;
    private Producto po[]=new Producto[10];
    private GrupoEstudio get;
    private RecepcionProducto re[]=new RecepcionProducto[10];
    private VentaProducto vp[]=new VentaProducto[10];
    private RegistroVenta rv[]=new RegistroVenta[10];

    public Tienda() {
        this.nombreTienda = "Chiqui Market";
        this.ubicacion = "UMSA";
        this.nroPoductos = 3;
        this.nroVentasP = 3;
        this.nroRecepcionP = 3;
        this.nroRegistroP = 3;
        
        for (int i = 0; i < 10; i++) {
            po[i] = new Producto("", "", 0.0, 0, new UnidadProductiva(0, "", "", new GrupoEstudio("", 0, new Facultad("", "", new Carrera("")))));
            re[i]=new RecepcionProducto(0,0,"","");
            vp[i]=new VentaProducto(0,0,0.0);
            rv[i]=new RegistroVenta(0,"","");
        }
        this.get = new GrupoEstudio("productores ", 4, new Facultad("Ciencias Agronomicas", "Roberto", new Carrera("Agronomia")));

        UnidadProductiva upLeche = new UnidadProductiva(101, "Planta Lacteos", "Cota Cota", this.get);
        UnidadProductiva upQueso = new UnidadProductiva(102, "Modulo Quesos", "Choquenaira", this.get);
        UnidadProductiva upPan = new UnidadProductiva(103, "Panificadora Agro", "Central", this.get);

        po[0] = new Producto("Leche", "Nutritiva", 10.10, 20, upLeche);
        po[1] = new Producto("Queso", "Nutritiva", 11.1, 43, upQueso);
        po[2] = new Producto("Pan", "Fresco", 12.10, 23, upPan);
        
        
        
        re[0]=new RecepcionProducto(032123,13,"12/05/2026","n");
        re[1]=new RecepcionProducto(032113,40,"14/05/2026","s");
        re[2]=new RecepcionProducto(012412,24,"19/05/2026","n");
        
        vp[0]=new VentaProducto(032123,2,12.3);
        vp[1]=new VentaProducto(032113,4,16.3);
        vp[2]=new VentaProducto(032123,2,12.3);
        
        rv[0]=new RegistroVenta(032123,"12/05/2026","n");
        rv[1]=new RegistroVenta(032123,"12/05/2026","n");
        rv[2]=new RegistroVenta(032123,"12/05/2026","n");
        
        get= new GrupoEstudio("productores ", 4,new Facultad("Ciencias Agronomicas","Roberto",new Carrera("Agronomia")));
    }
    
    

    public String getNombreTienda() {
        return nombreTienda;
    }

    public void setNombreTienda(String nombreTienda) {
        this.nombreTienda = nombreTienda;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public int getNroPoductos() {
        return nroPoductos;
    }

    public void setNroPoductos(int nroPoductos) {
        this.nroPoductos = nroPoductos;
    }

    public int getNroVentasP() {
        return nroVentasP;
    }

    public void setNroVentasP(int nroVentasP) {
        this.nroVentasP = nroVentasP;
    }

    public int getNroRecepcionP() {
        return nroRecepcionP;
    }

    public void setNroRecepcionP(int nroRecepcionP) {
        this.nroRecepcionP = nroRecepcionP;
    }

    public int getNroRegistroP() {
        return nroRegistroP;
    }

    public void setNroRegistroP(int nroRegistroP) {
        this.nroRegistroP = nroRegistroP;
    }

    public RecepcionProducto[] getRe() {
        return re;
    }

    public void setRe(RecepcionProducto[] re) {
        this.re = re;
    }

    public VentaProducto[] getVp() {
        return vp;
    }

    public void setVp(VentaProducto[] vp) {
        this.vp = vp;
    }

    public RegistroVenta[] getRv() {
        return rv;
    }

    public void setRv(RegistroVenta[] rv) {
        this.rv = rv;
    }
    public void mostrar()
    {
        System.out.println("----Tienda-----");
        System.out.println(nombreTienda+" "+ubicacion+" "+nroPoductos+" "+nroVentasP+" "+nroRecepcionP+" "+nroRegistroP);
        System.out.println("------Grupo de Estudio ---");
        if (get != null) {
            get.mostrar(); 
        } else {
            System.out.println("Sin grupo asignado.");
        }
        for (int i = 0; i < nroPoductos; i++) {
            System.out.println("Producto ");
            po[i].mostrar();
         
        }
        for (int i = 0; i < nroVentasP; i++) {
            System.out.println("Venta_Producto");
            re[i].mostrar();
        }   
        for (int i = 0; i < nroRecepcionP; i++) {
            System.out.println("Recepcion_Producto ");
            vp[i].mostrar();
        }
        for (int i = 0; i < nroRegistroP; i++) {
            System.out.println("Registro_Producto ");
            rv[i].mostrar();
        }
    }
}