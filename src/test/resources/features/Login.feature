Feature: Login en Acme Bank

  Scenario: Escenario 1 - Login exitoso
    Given Se navega a la pagina de Login
    When Se completa el formulario con el username "admin" y el password "12345"
    Then Se verifica que el mensaje es "Bienvenido, admin"

  Scenario: Escenario 2 - Credenciales invalidas
    Given Se navega a la pagina de Login
    When Se completa el formulario con el username "usuario_invalido" y el password "clave_incorrecta"
    Then Se verifica que el mensaje es "Credenciales inválidas"

  Scenario: Escenario 3 - Campos vacios
    Given Se navega a la pagina de Login
    When Se completa el formulario con el username "" y el password ""
    Then Se verifica que el mensaje es "Todos los campos son obligatorioss"

  Scenario: Escenario 4 - Cerrar sesion
    Given Se navega a la pagina de Login
    Then Se cierra la sesion del navegador