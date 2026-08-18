# language: es
Característica: Reproducciones

  @Test @regression @reproduction
  Escenario: Busqueda y reproduccion de un video de la app
    Cuando realiza una búsqueda de "newpipe"
    Entonces puede reproducir el video encontrado
    Y rota la pantalla a horizontal y vuelve a vertical

  @Test @speed
  Escenario: Cambiar la velocidad de reproducción de un video
    Cuando el usuario abre el primer video de la pagina principal
    Entonces puede cambiar la velocidad de reproducción del video
