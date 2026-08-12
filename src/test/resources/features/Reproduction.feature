# language: es
Característica: Reproducciones

  @regression @reproduction
  Escenario: Busqueda y reproduccion de un video de la app
    Dado que el usuario se encuentra en la página principal de la aplicación NewPipe
    Cuando realiza una búsqueda de {string}
    Entonces puede reproducir el video encontrado
    Y puede colocar el video en pantalla completa


  @regression @background
  Escenario: Reproduccion de video con audio en segundo plano y saliendo de la app
    Dado que el usuario se encuentra en la página principal de la aplicación NewPipe
    Cuando el usuario abre el primer video de la pagina principal
    Entonces puede reproducir el video encontrado
    Y puede colocar el video en segundo plano


  @speed
  Escenario: Cambiar la velocidad de reproducción de un video
    Dado que el usuario se encuentra en la página principal de la aplicación NewPipe
    Cuando el usuario abre el primer video de la pagina principal
    Entonces puede reproducir el video encontrado
    Y puede cambiar la velocidad de reproducción del video

