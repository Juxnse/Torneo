//> using scala "3.3.1"
//> using dep "org.scala-lang.modules::scala-swing:3.0.0"

package ChampionsGUI

import scala.swing.*
import ui.VentanaPrincipal

object ChampionsApp extends SimpleSwingApplication:
  def top: Frame = new VentanaPrincipal
