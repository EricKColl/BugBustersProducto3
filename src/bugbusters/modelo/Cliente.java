package bugbusters.modelo;

public abstract class Cliente {

    private int idCliente;
    private String email;
    private String nombre;
    private String domicilio;
    private String nif;

    public Cliente() {
    }

    public Cliente(int idCliente, String email, String nombre, String domicilio, String nif) {
        this.idCliente = idCliente;
        this.email = email;
        this.nombre = nombre;
        this.domicilio = domicilio;
        this.nif = nif;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDomicilio() {
        return domicilio;
    }

    public void setDomicilio(String domicilio) {
        this.domicilio = domicilio;
    }

    public String getNif() {
        return nif;
    }

    public void setNif(String nif) {
        this.nif = nif;
    }

    public abstract double calcularEnvio(double gastosBase);

    public abstract String getTipoCliente();

    @Override
    public String toString() {
        return "Cliente{" +
                "idCliente=" + idCliente +
                ", email='" + email + '\'' +
                ", nombre='" + nombre + '\'' +
                ", domicilio='" + domicilio + '\'' +
                ", nif='" + nif + '\'' +
                ", tipoCliente='" + getTipoCliente() + '\'' +
                '}';
    }
}