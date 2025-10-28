error id: file:///C:/Users/juans/OneDrive/Documentos/UdeM/Octavo%20Semestre/Paradigmas/scala/Torneo/Main.scala:`<none>`.
file:///C:/Users/juans/OneDrive/Documentos/UdeM/Octavo%20Semestre/Paradigmas/scala/Torneo/Main.scala
empty definition using pc, found symbol in pc: `<none>`.
empty definition using semanticdb
empty definition using fallback
non-local guesses:
	 -Partidos.equipos.
	 -Partidos.equipos#
	 -Partidos.equipos().
	 -Utilidades.equipos.
	 -Utilidades.equipos#
	 -Utilidades.equipos().
	 -equipos.
	 -equipos#
	 -equipos().
	 -scala/Predef.equipos.
	 -scala/Predef.equipos#
	 -scala/Predef.equipos().
offset: 478
uri: file:///C:/Users/juans/OneDrive/Documentos/UdeM/Octavo%20Semestre/Paradigmas/scala/Torneo/Main.scala
text:
```scala
package Torneo

object Main:

  import Partidos._
  import Utilidades._

  @main def ejecutarTorneo(): Unit =
    val equipos = Map(
      "Juan" -> "Real Madrid",
      "Sofía" -> "Barcelona",
      "Andrés" -> "Atlético de Madrid",
      "Valentina" -> "Sevilla"
    )

    mostrarEquipos(equipos)

    println("\n🏆 Semifinales:")
    val ganador1 = jugarPartido(equipos("Juan"), equipos("Sofía"))
    val ganador2 = jugarPartido(equipos("Andrés"), equipos@@("Valentina"))

    println(s"\n⚔️ Final del torneo: $ganador1 vs $ganador2")
    val campeon = jugarPartido(ganador1, ganador2)

    println(s"\n🏅 ¡El campeón de la Liga Española es: $campeon! 🎉")

```


#### Short summary: 

empty definition using pc, found symbol in pc: `<none>`.