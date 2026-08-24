# language: es
Característica: Reproducciones

  @Test @regression @reproduction
  Escenario: Busqueda y reproduccion de un video de la app
    Cuando realiza una búsqueda de "newpipe"
    Entonces el usuario abre el primer video de la pagina principal
    Y rota la pantalla a horizontal y vuelve a vertical


  @Test @regression @background
  Escenario: Reproduccion de video en segundo plano
    Cuando el usuario abre el primer video de la pagina principal
    Entonces pude reproducir el video en modo ventana
    Y salir de la aplicación con el video reproduciéndose en segundo plano


  @Test @speed
  Escenario: Cambiar la velocidad de reproducción de un video
    Cuando el usuario abre el primer video de la pagina principal
    Entonces puede cambiar la velocidad de reproducción del video
