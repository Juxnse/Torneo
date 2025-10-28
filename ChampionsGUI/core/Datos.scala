package ChampionsGUI.core

import scala.collection.mutable

object Datos:
  val equiposChampions = List(
    "Real Madrid", "Barcelona", "Manchester City", "Bayern Múnich",
    "PSG", "Liverpool", "Arsenal", "Inter de Milán"
  )

  val jugadores: mutable.Buffer[String] = mutable.Buffer()
  var asignaciones: Map[String, String] = Map()
