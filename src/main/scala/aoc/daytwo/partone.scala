package aoc.daytwo

import aoc.common.Utils

object partone {
  private val WAYPOINTS = "roygbv"

  def main(args: Array[String]): Unit = {
    val program = Utils.readResource("inputs/daytwo.txt").prepended('r').toList
    val pairedInstructions = program.sliding(2).toSeq
    val distanceMoved = pairedInstructions.map{ pair =>
      val start = pair.head
      val end = pair.last
      WAYPOINTS.indexOf(end) - WAYPOINTS.indexOf(start) match
        case x if x < 0 =>
          WAYPOINTS.length - WAYPOINTS.indexOf(start) + WAYPOINTS.indexOf(end)
        case 0 =>
          6
        case x if x > 0 =>
          WAYPOINTS.indexOf(end) - WAYPOINTS.indexOf(start)
    }
    println(distanceMoved)
    println(distanceMoved.sum)
  }
}
