@checkout
  Feature: Proceso de compra

    Background:
      Given el usuario inicia sesion correctamente

    @smoke @compra-exitosa
    Scenario: Completar compra existosamente
      Given que el usuario tiene productos en el carrito
      When procede al checkout
      And ingresa los datos de envio
      And confirma la compra
      Then deberia ver el mensaje de compra existosa

    @smoke @carrito-vacio
    Scenario: Carrito vacio no permite checkout
      Given que el usuario tiene el carrito vacio
      When intenta proceder al checkout
      Then deberia ver mensaje de carrito vacio

    @smoke @direccion-requerida
    Scenario: No completar compra sin direccion
      Given que el usuario tiene productos en el carrito
      When procede al checkout
      And no ingresa direccion de envio
      Then deberia ver mensaje de direccion requerida
