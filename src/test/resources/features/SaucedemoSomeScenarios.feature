Feature: Logueo

  Background:
    Given  visitar la pagina "https://www.saucedemo.com/"

  @smoke
  Scenario Outline: Login válido
    When  Ingresar usuario <usuario> y clave <clave> validos e ingresar
    Then  visualizar la pagina de inicio

    Examples:
      | usuario         | clave          |
      | "standard_user" | "secret_sauce" |
      | "visual_user"   | "secret_sauce" |

  @Regression
  Scenario Outline: Login invalido
    When  ingresar usuario <usuario> y clave <clave2> invalidos e intentar ingresar
    Then  visualizar mensaje de error

    Examples:
      | usuario           | clave2          |
      | "standard_user"   | "secret_sauce1" |
      | "locked_out_user" | "secret_sauce"  |

  @Regression
  Scenario: consultar un producto
    When  Ingresar usuario "standard_user" y clave "secret_sauce"
    Then  seleccionar un producto y ver el detalle

  @Regression
  Scenario: Seleccionar filtro z-a
    When Ingresar usuario "standard_user" y clave "secret_sauce"
    Then Ingresar filtro y validar la informacion.

  @Regression
  Scenario: Seleccionar filtro menor a mayor precio
    When Ingresar usuario "standard_user" y clave "secret_sauce"
    Then Ingresar filtro de precio y validar la informacion.

  @Regression
  @smoke
  Scenario: Validar redes sociales
    When Ingresar usuario "standard_user" y clave "secret_sauce"
    Then validar los iconos de redes sociales externas

  @Regression
  @smoke
  Scenario: Seleccion menu about
    When Ingresar usuario "standard_user" y clave "secret_sauce"
    Then Seleccionar menu about verificar link


  @smoke
  Scenario: Seleccion menu logaout
    When Ingresar usuario "standard_user" y clave "secret_sauce"
    Then Seleccionar menu logout verificar link

  @Regression
  Scenario: Ingresar Mayusculas y munisculas
    When Ingresar usuario en mayusculas y minusculas

  @Regression
  Scenario: Validar scroll
    When Ingresar usuario "standard_user" y clave "secret_sauce"
    Then hacer Scroll a la pagina inicial

  @Regression
  @smoke
  Scenario: Validar persistencia de sesión mediante cookies
    When Ingresar usuario "standard_user" y clave "secret_sauce"
    Then Validar la existencia de la cookie
    And Eliminar la cookie de sesión en ejecicion

  @Regression
  @smoke
  Scenario: Inyectar cookie para bypass de autenticación
    When inyecto una cookie de sesión válida de SauceDemo
    Then validar que la cookie este creada

