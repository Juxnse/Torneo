package ChampionsGUI.core

import scala.util.Random

object LogicaTorneo:

  def simularTorneo(asignaciones: Map[String, String]): String =
    var ronda = asignaciones.toList               // lista de (jugador, equipo)
    val texto = new StringBuilder("⚽ Iniciando torneo...\n")

    while ronda.size > 1 do
      texto ++= s"\n🔸 Ronda con ${ronda.size} equipos:\n"

      val ganadores = ronda.grouped(2).flatMap {
        case List((jug1, eq1), (jug2, eq2)) =>
          val g1 = Random.between(0, 5)
          val g2 = Random.between(0, 5)
          val ganador =
            if g1 > g2 then (jug1, eq1)
            else if g2 > g1 then (jug2, eq2)
            else Random.shuffle(List((jug1, eq1), (jug2, eq2))).head

          texto ++= s"${jug1} (${eq1}) $g1 - $g2 ${jug2} (${eq2}) → ${ganador._1} (${ganador._2})\n"
          Some(ganador)

        case _ => None
      }.toList

      ronda = ganadores

    val campeon = ronda.head
    texto ++= s"\n🏆 ¡El campeón es ${campeon._1} (${campeon._2})! 🏆"
    texto.toString
