package ChampionsGUI.util

object FormatoTexto:

  def normalizarNombre(nombre: String): String =
    val limpio = nombre.trim.toLowerCase
    val palabras = limpio.split("\\s+").map(_.capitalize).mkString(" ")
    palabras.toUpperCase()
