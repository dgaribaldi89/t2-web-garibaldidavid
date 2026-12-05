
package pe.edu.cibertec.t2web.definitions;

import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.annotations.Steps;
import pe.edu.cibertec.t2web.steps.CheckoutSteps;

public class CheckoutDefinitions {

    @Steps
    CheckoutSteps checkoutSteps;

    @Dado("que el comprador abre la tienda SauceDemo")
    public void abrirTienda() {
        checkoutSteps.abrirTienda();
    }

    @Y("inicia sesión con el usuario {string} y contraseña {string}")
    public void autenticar(String usuario, String clave) {
        checkoutSteps.iniciarSesion(usuario, clave);
    }

    @Cuando("agrega una mochila y una luz de bicicleta al carrito")
    public void agregarProductos() {
        checkoutSteps.agregarProductos();
    }

    @Entonces("el indicador del carrito debe mostrar {int} productos")
    public void validarBadge(int cantidad) {
        checkoutSteps.validarCantidadCarrito(cantidad);
    }

    @Cuando("revisa los productos agregados al carrito")
    public void revisarCarrito() {
        checkoutSteps.revisarCarrito();
    }

    @Entonces("el carrito debe contener {string} y {string}")
    public void validarProductosCarrito(
            String primerProducto,
            String segundoProducto) {

        checkoutSteps.validarProductosCarrito(
                primerProducto,
                segundoProducto
        );
    }

    @Cuando("inicia el proceso de checkout")
    public void iniciarCheckout() {
        checkoutSteps.iniciarCheckout();
    }

    @Y("registra el nombre {string}, apellido {string} y código postal {string}")
    public void completarFormulario(
            String nombre,
            String apellido,
            String codigoPostal) {

        checkoutSteps.completarDatos(
                nombre,
                apellido,
                codigoPostal
        );
    }

    @Y("continúa hacia el resumen de la compra")
    public void continuarResumen() {
        checkoutSteps.continuarResumen();
    }

    @Entonces("el resumen debe mostrar {string} y {string} con sus precios correctos")
    public void validarProductosResumen(
            String mochila,
            String luz) {

        checkoutSteps.validarProductosResumen(mochila, luz);
    }

    @Y("el subtotal de productos debe ser {word} dólares")
    public void validarSubtotal(String monto) {
        checkoutSteps.validarSubtotal(monto);
    }

    @Y("el total de la compra debe ser la suma del subtotal y los impuestos")
    public void validarTotal() {
        checkoutSteps.validarTotal();
    }

    @Cuando("finaliza la compra")
    public void finalizarCompra() {
        checkoutSteps.finalizar();
    }

    @Entonces("debe mostrarse el mensaje {string}")
    public void validarMensajeFinal(String mensaje) {
        checkoutSteps.validarMensaje(mensaje);
    }
}
