package bugbusters.modelo;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("ESTANDAR")
public class ClienteEstandar extends Cliente {

    public ClienteEstandar() {
    }

    public ClienteEstandar(int idCliente, String email, String nombre, String domicilio, String nif) {
        super(idCliente, email, nombre, domicilio, nif);
    }

    @Override
    public double calcularEnvio(double gastosBase) {
        return gastosBase;
    }

    @Override
    public String getTipoCliente() {
        return "ESTANDAR";
    }
}