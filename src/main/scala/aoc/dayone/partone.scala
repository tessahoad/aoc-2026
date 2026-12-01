package aoc.dayone

import aoc.common.Utils

object partone {

  def main(args: Array[String]): Unit =
    val ids = Utils.readResourceLines("inputs/dayone.txt")
    val idBuckets = ids.groupBy(identity).view.mapValues(_.size).toMap
    val sortedIdBuckets = idBuckets.toSeq.sortBy((id, count) => count)
    val mostCommonIds = sortedIdBuckets.takeRight(3).map((id, count) => Integer.parseInt(id))
    val solution = mostCommonIds.product
    println(solution)
}
