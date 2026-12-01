package aoc.common

object Utils:

  def readResourceLines(name: String): List[String] =
    val source = scala.io.Source.fromResource(name)
    val lines = source.getLines().toList
    source.close()
    lines

  def readResource(name: String): String =
    val source = scala.io.Source.fromResource(name)
    val lines = source.getLines().mkString
    source.close()
    lines
