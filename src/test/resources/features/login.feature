Feature: Inicio de sesion en SauceDemo
  Como cliente de la tienda SauceDemo
  Quiero iniciar sesion con mis credenciales
  Para ver el listado de productos

  Background: Abrir la pagina de inicio de sesion
    Given estoy en la pagina de inicio de sesion

  Scenario: Inicio de sesion exitoso
    When ingreso el usuario "standard_user" y la contraseña "secret_sauce"
    And hago clic en el boton Login
    Then deberia ver el listado de productos con el titulo "Products"

  Scenario: Usuario vacio
    When dejo vacio el usuario e ingreso la contraseña "secret_sauce"
    And hago clic en el boton Login
    Then deberia ver el mensaje de error "Epic sadface: Username is required"
