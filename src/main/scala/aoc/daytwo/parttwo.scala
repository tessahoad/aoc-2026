package aoc.daytwo

import aoc.common.Utils

import scala.annotation.tailrec

object parttwo:
  private val WAYPOINTS = "roygbv"

  def distanceMoved(start: Char, end: Char): Int =
        WAYPOINTS.indexOf(end) - WAYPOINTS.indexOf(start) match
          case x if x < 0 =>
            WAYPOINTS.length - WAYPOINTS.indexOf(start) + WAYPOINTS.indexOf(end)
          case 0 =>
            6
          case x if x > 0 =>
            WAYPOINTS.indexOf(end) - WAYPOINTS.indexOf(start)


  def totalDistanceMoved(program: Seq[Char]): Int =
    val pairedInstructions = program.sliding(2).toSeq
    pairedInstructions.map { pair =>
      val start = pair.head
      val end = pair.last
      distanceMoved(start, end)
    }.sum


  @tailrec
  def waypointSort(head: Seq[Char], tail: Seq[Char]): Seq[Char] =
    if tail.isEmpty then
      return head

    val nextFurthestStep = tail.maxBy(candidate => distanceMoved(head.last, candidate))
    val newTail = tail.diff(Seq(nextFurthestStep))
    waypointSort(head.appended(nextFurthestStep), newTail)


  def main(args: Array[String]): Unit =
    val program = Utils.readResource("inputs/daytwo.txt").prepended('r').toList
    val programHead = Seq(program.head)
    val programTail = program.tail
    val furthestDistanceProgram = waypointSort(programHead, programTail)

    println(furthestDistanceProgram)
    println(totalDistanceMoved(furthestDistanceProgram))


