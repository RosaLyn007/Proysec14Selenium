Feature: Visitar Web Herokuapp

  Background:
    Given visitar en chrome la pagina web Herokuapp "https://the-internet.herokuapp.com/"


  @smoke
  Scenario: A B testing
    When Seleccionar funcionalidad "A/B Testing"
    Then Validar que se cargue el titulo de la subpagina
    And Regresar al inicio

  Scenario: Add Remove Elements
    When Seleccionar funcionalidad "Add/Remove Elements"
    Then Validar que se puedan agregar y eliminar elementos

  Scenario: Basic Auth
    When  Seleccionar funcionalidad "Basic Auth"
    Then ingresar usuario "admin" y clave "admin"

  Scenario: Broken Images
    When  Seleccionar funcionalidad "Broken Images"
    Then Verificar todas las imagenes

  Scenario: Dom desafiante
    When  Seleccionar funcionalidad "Challenging DOM"
    Then Verificar botones dinamicos
    And Verificar acciones editar y eliminar

  Scenario: checkbox
    When  Seleccionar funcionalidad "Checkboxes"
    Then Marcar y desmarcar checks "1" y "2"

  Scenario: Context Menu
    When  Seleccionar funcionalidad "Context Menu"
    Then Validar alerta "You selected a context menu" al hacer click derecho en el recuadro

  Scenario: Disappearing Elements
    When  Seleccionar funcionalidad "Disappearing Elements"
    Then  Actualizar la pagina hasta que aparezca la opcion Gallery

  Scenario: Drag and Drop
    When  Seleccionar funcionalidad "Drag and Drop"
    Then  Mover la imagen a en la posicion de b, y luego pasar la b a su posicion inicial

  Scenario: Dropdown
    When  Seleccionar funcionalidad "Dropdown"
    Then  Seleccionar la opcion "1" y "2"

  Scenario: Dynamic Content - refrescar pagina
    When  Seleccionar funcionalidad "Dynamic Content"
    Then  Actualizar la pagina validar que el texto y las imagenes cambien

  Scenario: Dynamic Content - contenido parcial
    When  Seleccionar funcionalidad "Dynamic Content"
    Then  Hacer click en el link click here y validar el cambio parcial de contenido

  Scenario: Dynamic Controls - habilitar textbox
    When  Seleccionar funcionalidad "Dynamic Controls"
    Then  Habilitar el textbox, ingresar "123456789abcABC/"

  Scenario: Dynamic Controls - remover checkbox
    When  Seleccionar funcionalidad "Dynamic Controls"
    Then  Remover el checkbox y esperar el mensaje "It's gone!"
    And   Agregar el checkbox de nuevo y validar el mensaje "It's back!"

  Scenario: Dynamic Controls - remover checkbox
    When  Seleccionar funcionalidad "Dynamic Controls"
    Then  Remover el checkbox y esperar el mensaje "It's gone!"
    And   Agregar el checkbox de nuevo y validar el mensaje "It's back!"
