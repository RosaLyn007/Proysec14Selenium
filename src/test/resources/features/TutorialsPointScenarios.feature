Feature: Visitar Web de practica tutorialspoint


  @smoke
  Scenario: Navegar en una Nueva pestaña
    Given visitar en chrome la pagina web tutorialspoint "https://www.tutorialspoint.com/selenium/practice/browser-windows.php"
    When Seleccionar  "New Tab"
    Then Validar que se genere una nueva pestaña en el navegador
    And Regresar a la pagina original

  @smoke
  Scenario: Navegar en una Nueva ventana
    Given visitar en chrome la pagina web tutorialspoint "https://www.tutorialspoint.com/selenium/practice/browser-windows.php"
    When Seleccionar boton  "New Window"
    Then Validar que se genere una nueva ventana en el navegador
    And Regresar a la pagina original

  @Regression
  Scenario: Navegar a un iframe
    Given visitar en chrome la pagina web tutorialspoint "https://www.tutorialspoint.com/selenium/practice/browser-windows.php"
    When Seleccionar menu Nested Frames
    Then Validar el label "New Tab"

  @Regression
  Scenario: Cargar un archivo a la pagina web
    Given visitar en chrome la pagina web tutorialspoint "https://www.tutorialspoint.com/selenium/practice/upload-download.php"
    When  subir un archivo a la pagina
    Then el sistema muestra el nombre del archivo

  @Regression
  Scenario Outline: Ingresar a Date Picker
    Given visitar en chrome la pagina web tutorialspoint "https://www.tutorialspoint.com/selenium/practice/date-picker.php"
    When Seleccionar fechas y horas validas en los date Picker <FechaUno> y <FechaDos>

    Examples:

      | FechaUno           | FechaDos           |
      | "2026-08-31 12:00" | "2026-09-15 01:20" |




