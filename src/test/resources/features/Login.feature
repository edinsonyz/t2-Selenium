Feature: Login en Acme Bank

  Scenario: Escenario 1 - Login exitoso
    Given Se navega a la pagina de Login
    When Se completa el formulario con el username "admin" y el password "12345"
    And Se hace clic en Login
    Then Se verifica que el mensaje es "Bienvenido, admin"