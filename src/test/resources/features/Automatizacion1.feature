Feature: Visitar Web

  Background:
    Given visitar en chrome la pagina web


  @smoke
  Scenario: Verificar la url
    When Obtengo la url
    Then verifico que la url a ingresar sea "https://www.saucedemo.com/"


  @smoke
  Scenario: Verificar la url fallida
    When Obtengo la url
    Then verifico que la url a ingresar sea "https://www.saucedemo.commm"

  @smoke
  Scenario: Verificar multiples urls
    Given visitar en chrome las paginas web
    When Obtengo las urls
    Then verifico que las urls a ingresar sean "https://the-internet.herokuapp.com/" y "https://github.com/"

