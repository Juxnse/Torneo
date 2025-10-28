error id: file:///C:/Users/juans/OneDrive/Documentos/UdeM/Octavo%20Semestre/Paradigmas/scala/ChampionsGUI/VentanaPrincipal.scala:
file:///C:/Users/juans/OneDrive/Documentos/UdeM/Octavo%20Semestre/Paradigmas/scala/ChampionsGUI/VentanaPrincipal.scala
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:
	 -botonAsignar.
	 -botonAsignar#
	 -botonAsignar().
	 -scala/Predef.botonAsignar.
	 -scala/Predef.botonAsignar#
	 -scala/Predef.botonAsignar().
offset: 1736
uri: file:///C:/Users/juans/OneDrive/Documentos/UdeM/Octavo%20Semestre/Paradigmas/scala/ChampionsGUI/VentanaPrincipal.scala
text:
```scala
package ChampionsGUI

import scala.swing.*
import scala.swing.event.*
import scala.util.Random

class VentanaPrincipal extends MainFrame:
  title = "Simulador Champions League 2025"
  preferredSize = new Dimension(500, 430)

  val labelTitulo = new Label("🏆 Champions League 2025 🏆"):
    font = new Font("Arial", java.awt.Font.BOLD, 22)
    horizontalAlignment = Alignment.Center

  val campoJugador = new TextField:
    columns = 15

  val botonAgregar = new Button("Agregar jugador")
  val botonAsignar = new Button("Asignar equipos aleatoriamente")
  val botonSimular = new Button("Simular torneo")

  val areaResultado = new TextArea:
    editable = false
    font = new Font("Consolas", java.awt.Font.PLAIN, 14)
    text = "Esperando jugadores..."

  contents = new BoxPanel(Orientation.Vertical):
    contents += labelTitulo
    contents += Swing.VStrut(20)
    contents += new FlowPanel(new Label("Jugador:"), campoJugador, botonAgregar)
    contents += Swing.VStrut(10)
    contents += botonAsignar
    contents += Swing.VStrut(10)
    contents += botonSimular
    contents += Swing.VStrut(20)
    contents += new ScrollPane(areaResultado)
    border = Swing.EmptyBorder(15, 15, 15, 15)

  // Escuchar eventos
  listenTo(botonAgregar, botonAsignar, botonSimular)

  reactions += {
    case ButtonClicked(`botonAgregar`) =>
      val nombre = campoJugador.text.trim
      if nombre.nonEmpty then
        Datos.jugadores += nombre
        areaResultado.text = s"Jugadores registrados:\n${Datos.jugadores.mkString("\n")}"
        campoJugador.text = ""
      else
        Dialog.showMessage(contents.head, "Por favor escribe un nombre.", "Error")

    case ButtonClicked(`boton@@Asignar`) =>
      if Datos.jugadores.isEmpty then
        Dialog.showMessage(contents.head, "Agrega al menos un jugador.", "Error")
      else
        Datos.asignaciones = Datos.jugadores.zip(Random.shuffle(Datos.equiposChampions)).toMap
        val lista = Datos.asignaciones.map((j, e) => s"$j → $e").mkString("\n")
        areaResultado.text = s"Equipos asignados:\n$lista"

    case ButtonClicked(`botonSimular`) =>
      if Datos.asignaciones.isEmpty then
        Dialog.showMessage(contents.head, "Primero asigna los equipos.", "Error")
      else
        val texto = LogicaTorneo.simularTorneo(Datos.asignaciones.values.toList)
        areaResultado.text = texto

```


#### Short summary: 

empty definition using pc, found symbol in pc: 