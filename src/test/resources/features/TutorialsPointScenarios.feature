Feature: Visitar Web de practica tutorialspoint

  Background:
    Given visitar en chrome la pagina web tutorialspoint "https://www.tutorialspoint.com/selenium/practice/browser-windows.php"

  @smoke
  Scenario: Navegar en una Nueva pestaña
    When Seleccionar  "New Tab"
    Then Validar que se genere una nueva pestaña en el navegador
    And Regresar a la pagina original

  @smoke
  Scenario: Navegar en una Nueva ventana
    When Seleccionar boton  "New Window"
    Then Validar que se genere una nueva ventana en el navegador
    And Regresar a la pagina original

  @Regression
  Scenario: Navegar a un iframe
    When Seleccionar menu Nested Frames
    Then Validar el label "New Tab"

  @Regression
  Scenario: Cargar un archivo a la pagina web
    When  Ir a la url "https://www.tutorialspoint.com/selenium/practice/upload-download.php"
    And subir un archivo a la pagina
    Then el sistema muestra el nombre del archivo



