# language: es
Característica: Configuracion y personalización de la aplicación NewPipe

  @Test @configuracion
  Escenario: Cambiar tema de la aplicacion en configuración
    Cuando el usuario accede a la sección de configuración de la aplicación
    Y el usuario cambia el tema de la aplicación a un tema diferente
    Entonces el sistema aplica el nuevo tema seleccionado y muestra los cambios en la interfaz de usuario
