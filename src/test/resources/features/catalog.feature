@catalogo
Feature: Catalogo de productos

  Background:
    Given el usuario inicia sesion con credenciales correctas

  @smoke @ver-productos
  Scenario: Ver lista de productos
    Given que el usuario esta logueado en la aplicacion
    When navega al catalogo de productos
    Then deberia ver la lista de productos disponibles

  @smoke @buscar-producto
  Scenario: Buscar producto por nombre
    Given que el usuario esta en el catalogo
    When busca el producto "Laptop"
    Then deberia ver productos que contengan "Laptop"

  @smoke @filtrar-categoria
  Scenario: Filtrar productos por categoria
    Given que el usuario esta en el catalogo
    When filtra productos por la categoria "Electrónica"
    Then deberia ver solo productos de la categoria "Electrónica"
