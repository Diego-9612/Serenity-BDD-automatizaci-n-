# language: en
@Regresion @GestionUsuarios
Feature: Gestion de Usuarios en la API de GoRest
  Como Ingeniero de Automatizacion de QA
  Quiero gestionar usuarios mediante la API publica de GoRest
  Para validar la integridad y consistencia de los datos del sistema

  # Background se ejecuta antes de CADA escenario.
  Background:
    Given que "El QA" tiene credenciales validas para acceder a la API de GoRest

  # --- ESCENARIO 1: CREACIÓN EXITOSA (HAPPY PATH) ---

  @CrearUsuario @HappyPath @U1
  Scenario: U1 - Crear un nuevo usuario con datos validos exitosamente
    When el actor intenta crear un nuevo usuario con datos aleatorios
    Then el actor deberia ver que el codigo de respuesta es 201
    And la respuesta deberia cumplir con el esquema de exito de usuarios
    And la respuesta deberia contener el ID generado y el email registrado