
package pe.edu.cibertec.t2web.steps;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import net.serenitybdd.annotations.Step;

import pe.edu.cibertec.t2web.pages.CartPage;
import pe.edu.cibertec.t2web.pages.CheckoutCompletePage;
import pe.edu.cibertec.t2web.pages.CheckoutStepOnePage;
import pe.edu.cibertec.t2web.pages.CheckoutStepTwoPage;
import pe.edu.cibertec.t2web.pages.InventoryPage;
import pe.edu.cibertec.t2web.pages.LoginPage;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.containsInAnyOrder;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.is;

public class CheckoutSteps {

    LoginPage loginPage;
    InventoryPage inventoryPage;
    CartPage cartPage;
    CheckoutStepOnePage checkoutStepOnePage;
    CheckoutStepTwoPage checkoutStepTwoPage;
    CheckoutCompletePage checkoutCompletePage;

    @Step("Abrir la tienda SauceDemo")
    public void abrirTienda() {
        loginPage.openUrl("https://www.saucedemo.com/");
    }

    @Step("Iniciar sesión con usuario {0}")
    public void iniciarSesion(String usuario, String clave) {
        loginPage.ingresarCredenciales(usuario, clave);
    }

    @Step("Agregar mochila y luz de bicicleta al carrito")
    public void agregarProductos() {
        inventoryPage.agregarMochilaYLuz();
    }

    @Step("Comprobar indicador del carrito: {0} productos")
    public void validarCantidadCarrito(int cantidadEsperada) {
        assertThat(
                "Cantidad de artículos en el carrito",
                inventoryPage.cantidadProductos(),
                is(cantidadEsperada)
        );
    }

    @Step("Abrir el carrito de compras")
    public void revisarCarrito() {
        inventoryPage.abrirCarrito();
    }

    @Step("Verificar los dos productos del carrito")
    public void validarProductosCarrito(
            String primerProducto,
            String segundoProducto) {

        List<String> nombres = cartPage.nombresProductos();

        assertThat(
                "Artículos presentes en el carrito",
                nombres,
                containsInAnyOrder(primerProducto, segundoProducto)
        );
    }

    @Step("Acceder al checkout")
    public void iniciarCheckout() {
        cartPage.irAlCheckout();
    }

    @Step("Completar datos de envío: {0}, {1}, {2}")
    public void completarDatos(
            String nombre,
            String apellido,
            String codigoPostal) {

        checkoutStepOnePage.completarDatos(
                nombre,
                apellido,
                codigoPostal
        );
    }

    @Step("Continuar hacia el resumen del pedido")
    public void continuarResumen() {
        checkoutStepOnePage.continuar();
    }

    @Step("Comprobar artículos y precios en el resumen")
    public void validarProductosResumen(
            String mochila,
            String luzBicicleta) {

        Map<String, BigDecimal> productos =
                checkoutStepTwoPage.detalleProductos();

        assertThat(
                "Cantidad de productos del resumen",
                productos.size(),
                is(2)
        );

        assertThat(
                "Precio de " + mochila,
                productos.get(mochila),
                equalTo(new BigDecimal("29.99"))
        );

        assertThat(
                "Precio de " + luzBicicleta,
                productos.get(luzBicicleta),
                equalTo(new BigDecimal("9.99"))
        );
    }

    @Step("Validar subtotal esperado: {0} USD")
    public void validarSubtotal(String monto) {

        BigDecimal esperado = new BigDecimal(monto);
        BigDecimal subtotal = checkoutStepTwoPage.subtotal();

        BigDecimal sumaProductos =
                checkoutStepTwoPage.detalleProductos()
                        .values()
                        .stream()
                        .reduce(BigDecimal.ZERO, BigDecimal::add);

        System.out.println("===== VALIDACION DE SUBTOTAL =====");
        System.out.println("Subtotal esperado: $" + esperado);
        System.out.println("Subtotal obtenido: $" + subtotal);
        System.out.println("Suma de productos: $" + sumaProductos);
        System.out.println("==================================");

        assertThat(
                "El subtotal debe ser $" + esperado
                        + ", pero se obtuvo $" + subtotal,
                subtotal.compareTo(esperado),
                is(0)
        );

        assertThat(
                "El subtotal debe coincidir con la suma de productos",
                subtotal.compareTo(sumaProductos),
                is(0)
        );
    }

    @Step("Comprobar que el total incluye los impuestos")
    public void validarTotal() {

        BigDecimal subtotal = checkoutStepTwoPage.subtotal();
        BigDecimal impuestos = checkoutStepTwoPage.impuestos();
        BigDecimal total = checkoutStepTwoPage.total();

        assertThat(
                "Total = subtotal + impuestos",
                total.compareTo(subtotal.add(impuestos)),
                is(0)
        );
    }

    @Step("Confirmar la compra")
    public void finalizar() {
        checkoutStepTwoPage.finalizarCompra();
    }

    @Step("Verificar el mensaje final de compra")
    public void validarMensaje(String mensajeEsperado) {

        assertThat(
                "Mensaje de confirmación de la compra",
                checkoutCompletePage.obtenerMensajeFinal(),
                equalTo(mensajeEsperado)
        );
    }
}
