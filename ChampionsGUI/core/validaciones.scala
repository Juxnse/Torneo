package ChampionsGUI.core

object Validaciones:

  def sinJugadores: Boolean = Datos.jugadores.isEmpty

  def cantidadImpar: Boolean = Datos.jugadores.size % 2 != 0

  def sinAsignaciones: Boolean = Datos.asignaciones.isEmpty

  def cantidadImparAsignados: Boolean = Datos.asignaciones.size % 2 != 0

  def detectarFase(cantEquipos: Int): String = cantEquipos match
    case 8 => "CUARTOS DE FINAL"
    case 4 => "SEMIFINALES"
    case 2 => "FINAL"
    case _ => "TORNEO"
