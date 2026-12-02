Feature: Proceso de compra en SauceDemo
  Scenario: Completar la compra de dos productos y verificar la confirmación del pedido
    Given el cliente inicia sesión con el usuario "standard_user" y contraseña "secret_sauce"
    When agrega el producto "Sauce Labs Fleece Jacket" al carrito
    And agrega el producto "Sauce Labs Bolt T-Shirt" al carrito
    And procede al checkout ingresando nombre "Rosa", apellido "Quispe" y código postal "15082"
    And verifica que el resumen del pedido muestra un total de productos de "$65.98"
    And completa el pedido
    Then debería ver el mensaje de confirmación "Thank you for your order!"
