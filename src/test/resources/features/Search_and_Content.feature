# language: es
Característica: Busqueda y contenido de la aplicación NewPipe

  @regression @subscribe
  Escenario: Suscribirse a un canal
    Dado que el usuario se encuentra en la página principal de la aplicación NewPipe
    Cuando el usuario abre el primer video de la pagina principal
    Entonces el usuario puede ingresar al canal del video
    Y el usuario puede suscribirse al canal
    Entonces el sistema muestra el canal en la seccion de suscripciones del usuario

  @SearchChannel
  Escenario: Buscar un canal
    Dado que el usuario se encuentra en la página principal de la aplicación NewPipe
    Cuando realiza una búsqueda de {string}
    Entonces el usuario puede ingresar al canal encontrado

  @playlist
  Escenario: Agregar un video a lista de reproducción
    Dado que el usuario se encuentra en la página principal de la aplicación NewPipe
    Cuando el usuario abre el primer video de la pagina principal
    Entonces el usuario puede agregar el video a su lista de reproducción
    Y el sistema muestra el video en la sección de lista de reproducción del usuario


  @negative @Invalid
  Escenario: Busqueda con texto invalido
    Dado que el usuario se encuentra en la página principal de la aplicación NewPipe
    Cuando realiza una búsqueda con texto invalido
    Entonces el sistema muestra un mensaje de error indicando que no se encontraron resultados para la búsqueda realizada


  @negative @desubscribe
  Escenario: Cancelar suscripción a un canal
    Dado que el usuario se encuentra en la página principal de la aplicación NewPipe
    Cuando el usuario se dirige a la sección de suscripciones y selecciona un canal al que está suscrito
    Entonces el usuario puede cancelar la suscripción al canal
    Y el sistema elimina el canal de la sección de suscripciones del usuario


