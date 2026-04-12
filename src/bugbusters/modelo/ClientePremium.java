package bugbusters.modelo;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("PREMIUM")
public class ClientePremium extends Cliente {

    private static final double CUOTA_ANUAL = 30.0;
    private static final double DESCUENTO = 0.2;

    public ClientePremium() {
    }

    public ClientePremium(int idCliente, String email, String nombre, String domicilio, String nif) {
        super(idCliente, email, nombre, domicilio, nif);
    }

    @Override
    public double calcularEnvio(double gastosBase) {
        return gastosBase * (1 - DESCUENTO);
    }

    @Override
    public String getTipoCliente() {
        return "PREMIUM";
    }

    public static double getCuotaAnual() {
        return CUOTA_ANUAL;
    }

    public static double getDescuento() {
        return DESCUENTO;
    }
}