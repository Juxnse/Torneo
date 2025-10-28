package ChampionsGUI.ui

import scala.swing.*
import scala.swing.event.*
import scala.util.Random
import ChampionsGUI.core.{Datos, LogicaTorneo, Validaciones}
import ChampionsGUI.util.FormatoTexto

class VentanaPrincipal extends MainFrame:
  title = "Simulador Champions League 2025"
  preferredSize = new Dimension(520, 440)

  val labelTitulo = new Label("🏆 CHAMPIONS LEAGUE 2025 🏆"):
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

  listenTo(botonAgregar, botonAsignar, botonSimular)

  reactions += {
  
    case ButtonClicked(`botonAgregar`) =>
      val nombreOriginal = campoJugador.text.trim
      if nombreOriginal.nonEmpty then
        val nombreFormateado = FormatoTexto.normalizarNombre(nombreOriginal)
        Datos.jugadores += nombreFormateado
        campoJugador.text = ""
        areaResultado.text =
          s"Jugadores registrados (${Datos.jugadores.size}):\n${Datos.jugadores.mkString("\n")}"
      else
        Dialog.showMessage(contents.head, "Por favor escribe un nombre.", "Error")

    
    case ButtonClicked(`botonAsignar`) =>
      if Validaciones.sinJugadores then
        Dialog.showMessage(contents.head, "Agrega al menos un jugador.", "Error")
      else if Validaciones.cantidadImpar then
        Dialog.showMessage(
          contents.head,
          "Debe haber una cantidad PAR de jugadores para emparejar los partidos.",
          "Error"
        )
      else
        Datos.asignaciones =
          Datos.jugadores.zip(Random.shuffle(Datos.equiposChampions)).toMap
        val lista =
          Datos.asignaciones.map((j, e) => s"$j → $e").mkString("\n")
        areaResultado.text = s"Equipos asignados:\n$lista"

    
    case ButtonClicked(`botonSimular`) =>
      if Validaciones.sinAsignaciones then
        Dialog.showMessage(contents.head, "Primero asigna los equipos.", "Error")
      else if Validaciones.cantidadImparAsignados then
        Dialog.showMessage(contents.head, "Debe haber una cantidad PAR de equipos.", "Error")
      else
        val cantEquipos = Datos.asignaciones.size
        val fase = Validaciones.detectarFase(cantEquipos)

        val texto = LogicaTorneo.simularTorneo(Datos.asignaciones)
        areaResultado.text = s"🏁 Iniciando $fase 🏁\n\n" + texto

        val ganador = texto.split("¡El campeón es ").lift(1)
          .map(_.replace("! 🏆", "").trim).getOrElse("Desconocido")

        Dialog.showMessage(contents.head, s"🏆 CAMPEÓN: $ganador 🏆", "Resultado final")
  }
