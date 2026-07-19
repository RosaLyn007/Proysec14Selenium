Feature: Visitar Web con Shadow DOM

  Background:
    Given visitar en chrome una tienda online que tenga ShadowDOM "https://shop.polymer-project.org/"

  @smoke
  Scenario: Consultar productos para mujer
    When Seleccionar la sección Ladies Outerwear
    Then Validar que se listen los productos para mujer
 