#language: es
@CheckoutT2
Característica: Finalización de compra de dos productos en SauceDemo
  Como cliente de la tienda virtual
  Quiero comprar dos productos y verificar los importes
  Para asegurar que el proceso de compra se complete correctamente

  Esquema del escenario: Compra exitosa de mochila y luz de bicicleta
    Dado que el comprador abre la tienda SauceDemo
    Y inicia sesión con el usuario "standard_user" y contraseña "secret_sauce"
    Cuando agrega una mochila y una luz de bicicleta al carrito
    Entonces el indicador del carrito debe mostrar 2 productos
    Cuando revisa los productos agregados al carrito
    Entonces el carrito debe contener "Sauce Labs Backpack" y "Sauce Labs Bike Light"
    Cuando inicia el proceso de checkout
    Y registra el nombre "<nombre>", apellido "<apellido>" y código postal "<codigoPostal>"
    Y continúa hacia el resumen de la compra
    Entonces el resumen debe mostrar "Sauce Labs Backpack" y "Sauce Labs Bike Light" con sus precios correctos
    Y el subtotal de productos debe ser 39.98 dólares
    Y el total de la compra debe ser la suma del subtotal y los impuestos
    Cuando finaliza la compra
    Entonces debe mostrarse el mensaje "Thank you for your order!"

    Ejemplos:
      | nombre | apellido | codigoPostal |
      | Juan   | Pérez    | 15001        |
