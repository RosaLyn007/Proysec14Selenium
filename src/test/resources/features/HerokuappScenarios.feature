Feature: Visitar Web Herokuapp

  Background:
    Given visitar en chrome la pagina web Herokuapp "https://the-internet.herokuapp.com/"


  @smoke
  @Regression
  Scenario: A B testing
    When Seleccionar funcionalidad "A/B Testing"
    Then Validar que se cargue el titulo de la subpagina
    And Regresar al inicio

  @Regression
  Scenario: Add Remove Elements
    When Seleccionar funcionalidad "Add/Remove Elements"
    Then Validar que se puedan agregar y eliminar elementos

  @Regression
  Scenario: Basic Auth
    When  Seleccionar funcionalidad "Basic Auth"
    Then ingresar usuario "admin" y clave "admin"

  @Regression
  Scenario: Broken Images
    When  Seleccionar funcionalidad "Broken Images"
    Then Verificar todas las imagenes

  @Regression
  Scenario: Dom desafiante
    When  Seleccionar funcionalidad "Challenging DOM"
    Then Verificar botones dinamicos
    And Verificar acciones editar y eliminar

  @Regression
  Scenario: checkbox
    When  Seleccionar funcionalidad "Checkboxes"
    Then Marcar y desmarcar checks "1" y "2"

  @Regression
  Scenario: Context Menu
    When  Seleccionar funcionalidad "Context Menu"
    Then Validar alerta "You selected a context menu" al hacer click derecho en el recuadro

  @Regression
  Scenario: Disappearing Elements
    When  Seleccionar funcionalidad "Disappearing Elements"
    Then  Actualizar la pagina hasta que aparezca la opcion Gallery

  @Regression
  Scenario: Drag and Drop
    When  Seleccionar funcionalidad "Drag and Drop"
    Then  Mover la imagen a en la posicion de b, y luego pasar la b a su posicion inicial

  @Regression
  Scenario: Dropdown
    When  Seleccionar funcionalidad "Dropdown"
    Then  Seleccionar la opcion "1" y "2"

  @Regression
  Scenario: Dynamic Content - refrescar pagina
    When  Seleccionar funcionalidad "Dynamic Content"
    Then  Actualizar la pagina validar que el texto y las imagenes cambien

  @Regression
  Scenario: Dynamic Content - contenido parcial
    When  Seleccionar funcionalidad "Dynamic Content"
    Then  Hacer click en el link click here y validar el cambio parcial de contenido

  @Regression
  Scenario: Dynamic Controls - habilitar textbox
    When  Seleccionar funcionalidad "Dynamic Controls"
    Then  Habilitar el textbox, ingresar "123456789abcABC/"

  @Regression
  Scenario: Dynamic Controls - remover checkbox
    When  Seleccionar funcionalidad "Dynamic Controls"
    Then  Remover el checkbox y esperar el mensaje "It's gone!"
    And   Agregar el checkbox de nuevo y validar el mensaje "It's back!"

  @Regression
  Scenario: Dynamic Controls - remover checkbox
    When  Seleccionar funcionalidad "Dynamic Controls"
    Then  Remover el checkbox y esperar el mensaje "It's gone!"
    And   Agregar el checkbox de nuevo y validar el mensaje "It's back!"
